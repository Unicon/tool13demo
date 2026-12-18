/**
 * Copyright 2026 Unicon (R)
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.unicon.lti.utils.lti;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PlatformJwksTest {

    private static final String KID = "platform-key";

    private final AtomicInteger requests = new AtomicInteger();
    private final AtomicReference<byte[]> servedJwks = new AtomicReference<>();
    private final PlatformJwks platformJwks = new PlatformJwks();

    private HttpServer server;
    private KeyPair keys;
    private String jwksUrl;

    @BeforeEach
    public void setUp() throws Exception {
        keys = newKeyPair();
        servedJwks.set(jwks(keys, KID));

        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/jwks", exchange -> {
            requests.incrementAndGet();
            byte[] jwks = servedJwks.get();
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, jwks.length);
            try (OutputStream body = exchange.getResponseBody()) {
                body.write(jwks);
            }
        });
        server.start();
        jwksUrl = "http://127.0.0.1:" + server.getAddress().getPort() + "/jwks";
    }

    @AfterEach
    public void tearDown() {
        server.stop(0);
    }

    @Test
    public void testReturnsThePlatformKeyAndCachesTheKeySet() throws Exception {
        assertEquals(keys.getPublic(), platformJwks.publicKey(jwksUrl, KID));
        assertEquals(keys.getPublic(), platformJwks.publicKey(jwksUrl, KID));
        assertEquals(keys.getPublic(), platformJwks.publicKey(jwksUrl, KID));

        assertEquals(1, requests.get());
    }

    @Test
    public void testPicksUpARotatedKey() throws Exception {
        assertEquals(keys.getPublic(), platformJwks.publicKey(jwksUrl, KID));

        // the platform rotates: the old key is gone and a token arrives signed with the new one
        KeyPair rotated = newKeyPair();
        servedJwks.set(jwks(rotated, "rotated-key"));

        assertEquals(rotated.getPublic(), platformJwks.publicKey(jwksUrl, "rotated-key"));
        assertEquals(2, requests.get());
    }

    @Test
    public void testUnknownKeyIdReturnsNull() throws Exception {
        assertNull(platformJwks.publicKey(jwksUrl, "rotated-away"));
    }

    @Test
    public void testMissingKeyIdReturnsNullWithoutFetching() throws Exception {
        assertNull(platformJwks.publicKey(jwksUrl, null));
        assertEquals(0, requests.get());
    }

    @Test
    public void testInvalidEndpoint() {
        assertThrows(IllegalArgumentException.class, () -> platformJwks.publicKey("not a url", KID));
    }

    @Test
    public void testUnreachableEndpoint() throws Exception {
        int closedPort;
        try (ServerSocket socket = new ServerSocket(0)) {
            closedPort = socket.getLocalPort();
        }

        assertThrows(JOSEException.class, () -> platformJwks.publicKey("http://127.0.0.1:" + closedPort + "/jwks", KID));
    }

    private static KeyPair newKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        return generator.generateKeyPair();
    }

    private static byte[] jwks(KeyPair keyPair, String keyId) {
        return new JWKSet(new RSAKey.Builder((RSAPublicKey) keyPair.getPublic()).keyID(keyId).build())
            .toString().getBytes(StandardCharsets.UTF_8);
    }

}
