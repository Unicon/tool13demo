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
import com.nimbusds.jose.jwk.AsymmetricJWK;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKMatcher;
import com.nimbusds.jose.jwk.JWKSelector;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.jwk.source.JWKSourceBuilder;
import com.nimbusds.jose.proc.SecurityContext;
import com.nimbusds.jose.util.DefaultResourceRetriever;
import net.unicon.lti.utils.HttpClients;
import org.springframework.stereotype.Component;

import java.net.MalformedURLException;
import java.net.URI;
import java.security.Key;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Platforms' public keys, fetched from their JWKS endpoints and cached, so validating a launch or a
 * service token doesn't download the key set every time. Nimbus's key source refreshes the cache on its
 * own schedule, and early when a token names a key it doesn't have yet, which is how a platform
 * rotating its keys gets picked up.
 */
@Component
public class PlatformJwks {

    // the largest key set accepted, well above any real platform's
    private static final int SIZE_LIMIT = 512 * 1024;

    private final Map<String, JWKSource<SecurityContext>> sources = new ConcurrentHashMap<>();

    /**
     * @return the platform's public key with this key ID, or null if it has none
     */
    public Key publicKey(String jwksEndpoint, String keyId) throws JOSEException, MalformedURLException {
        if (keyId == null) {
            return null;
        }

        JWKSource<SecurityContext> source = sources.computeIfAbsent(jwksEndpoint, PlatformJwks::createSource);

        List<JWK> keys = source.get(new JWKSelector(new JWKMatcher.Builder().keyID(keyId).build()), null);

        return keys.isEmpty() ? null : ((AsymmetricJWK) keys.get(0)).toPublicKey();
    }

    private static JWKSource<SecurityContext> createSource(String jwksEndpoint) {
        try {
            DefaultResourceRetriever retriever = new DefaultResourceRetriever(
                (int) HttpClients.CONNECT_TIMEOUT.toMillis(),
                (int) HttpClients.READ_TIMEOUT.toMillis(),
                SIZE_LIMIT
            );

            return JWKSourceBuilder.create(URI.create(jwksEndpoint).toURL(), retriever).build();
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new IllegalArgumentException("Not a valid JWKS endpoint: " + jwksEndpoint, e);
        }
    }

}
