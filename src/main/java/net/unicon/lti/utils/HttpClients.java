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

import org.springframework.http.HttpMethod;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.net.http.HttpClient;
import java.time.Duration;

/**
 * The HTTP client every outgoing call to an LMS goes through. Shared JDK HttpClients reuse
 * connections between calls, and the timeouts keep a slow or unresponsive LMS from holding a
 * request thread indefinitely.
 */
public final class HttpClients {

    public static final Duration CONNECT_TIMEOUT = Duration.ofSeconds(10);
    public static final Duration READ_TIMEOUT = Duration.ofSeconds(30);

    // GET requests follow redirects, but never from https to http
    static final HttpClient REDIRECTING_CLIENT = newClient(HttpClient.Redirect.NORMAL);

    // every other method gets the redirect response back, as it did with the old
    // SimpleClientHttpRequestFactory: following it would resend the request elsewhere, or turn
    // a POST into a GET
    static final HttpClient NON_REDIRECTING_CLIENT = newClient(HttpClient.Redirect.NEVER);

    private HttpClients() {
        throw new IllegalStateException("Utility class");
    }

    public static ClientHttpRequestFactory requestFactory() {
        ClientHttpRequestFactory gets = jdkRequestFactory(REDIRECTING_CLIENT);
        ClientHttpRequestFactory others = jdkRequestFactory(NON_REDIRECTING_CLIENT);

        return new BufferingClientHttpRequestFactory(
            (uri, method) -> (HttpMethod.GET.equals(method) ? gets : others).createRequest(uri, method));
    }

    public static RestTemplate restTemplate() {
        return new RestTemplate(requestFactory());
    }

    static JdkClientHttpRequestFactory jdkRequestFactory(HttpClient httpClient) {
        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(READ_TIMEOUT);

        return requestFactory;
    }

    private static HttpClient newClient(HttpClient.Redirect redirect) {
        return HttpClient.newBuilder()
            .connectTimeout(CONNECT_TIMEOUT)
            .followRedirects(redirect)
            .version(HttpClient.Version.HTTP_1_1)
            .build();
    }

}
