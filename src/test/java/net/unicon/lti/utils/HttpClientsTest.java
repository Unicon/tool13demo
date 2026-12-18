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
package net.unicon.lti.utils;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class HttpClientsTest {

    @Test
    public void testRestTemplatesBufferTheirRequests() {
        RestTemplate first = HttpClients.restTemplate();
        RestTemplate second = HttpClients.restTemplate();

        assertInstanceOf(BufferingClientHttpRequestFactory.class, first.getRequestFactory());
        assertInstanceOf(BufferingClientHttpRequestFactory.class, HttpClients.requestFactory());
        // each caller gets its own RestTemplate, so one can add converters without affecting others
        assertNotSame(first, second);
    }

    @Test
    public void testTimeouts() {
        for (HttpClient client : List.of(HttpClients.REDIRECTING_CLIENT, HttpClients.NON_REDIRECTING_CLIENT)) {
            assertEquals(Optional.of(Duration.ofSeconds(10)), client.connectTimeout());
            assertEquals(Duration.ofSeconds(30),
                ReflectionTestUtils.getField(HttpClients.jdkRequestFactory(client), "readTimeout"));
        }
    }

    @Test
    public void testOnlyGetRequestsFollowRedirects() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/moved", exchange -> {
            exchange.getResponseHeaders().add("Location", "/target");
            exchange.sendResponseHeaders(302, -1);
            exchange.close();
        });
        server.createContext("/target", exchange -> {
            byte[] body = exchange.getRequestMethod().getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        try {
            RestTemplate restTemplate = HttpClients.restTemplate();
            String moved = "http://localhost:" + server.getAddress().getPort() + "/moved";

            ResponseEntity<String> get = restTemplate.exchange(moved, HttpMethod.GET, null, String.class);
            assertEquals(HttpStatus.OK, get.getStatusCode());
            assertEquals("GET", get.getBody());

            ResponseEntity<String> post = restTemplate.exchange(moved, HttpMethod.POST, new HttpEntity<>("score"), String.class);
            assertEquals(HttpStatus.FOUND, post.getStatusCode());
            assertEquals("/target", post.getHeaders().getFirst(HttpHeaders.LOCATION));
        } finally {
            server.stop(0);
        }
    }

    @Test
    public void testCannotBeInstantiated() throws Exception {
        Constructor<HttpClients> constructor = HttpClients.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        InvocationTargetException exception = assertThrows(InvocationTargetException.class, constructor::newInstance);
        assertInstanceOf(IllegalStateException.class, exception.getCause());
    }

}
