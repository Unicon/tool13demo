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
package net.unicon.lti.config;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.cors.CorsConfiguration;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CorsConfigurationSourceImplTest {

    @Test
    public void testDefaultConfiguration() {
        CorsConfigurationSourceImpl source = new CorsConfigurationSourceImpl();

        CorsConfiguration config = source.getCorsConfiguration(new MockHttpServletRequest());

        assertSame(config, source.getCorsConfiguration(new MockHttpServletRequest()));
        assertEquals(List.of("*"), config.getAllowedOrigins());
        assertEquals(List.of("Origin", "X-Requested-With", "Content-Type", "Accept", "Authorization"), config.getAllowedHeaders());
        assertTrue(config.getAllowedMethods().containsAll(List.of("GET", "HEAD", "POST", "PUT", "OPTIONS", "DELETE", "PATCH")));
        assertEquals(7, config.getAllowedMethods().size());
        assertEquals(1800L, config.getMaxAge());
    }
}
