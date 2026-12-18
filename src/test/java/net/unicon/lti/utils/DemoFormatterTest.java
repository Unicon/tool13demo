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

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DemoFormatterTest {

    private final DemoFormatter formatter = new DemoFormatter();

    @Test
    public void roleKeepsTheNameAfterTheHashOrLastSlash() {
        assertEquals("Instructor", formatter.role("http://purl.imsglobal.org/vocab/lis/v2/membership#Instructor"));
        assertEquals("Learner", formatter.role("http://purl.imsglobal.org/vocab/lis/v2/Learner"));
        assertEquals("Instructor", formatter.role("Instructor"));
    }

    @Test
    public void rolesDropsDuplicateNames() {
        assertEquals(List.of("Instructor"), formatter.roles(List.of(
                "http://purl.imsglobal.org/vocab/lis/v2/membership#Instructor",
                "http://purl.imsglobal.org/vocab/lis/v2/institution/person#Instructor")));
    }

    @Test
    public void abbreviateKeepsBothEnds() {
        assertEquals("abcd…wxyz", formatter.abbreviate("abcdefghijklmnopqrstuvwxyz", 4));
        assertEquals("short", formatter.abbreviate("short", 4));
    }

    @Test
    public void jwtPayloadDecodesTheClaims() {
        Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();
        String header = encoder.encodeToString("{\"alg\":\"RS256\"}".getBytes(StandardCharsets.UTF_8));
        String payload = encoder.encodeToString("{\"sub\":\"user-1\"}".getBytes(StandardCharsets.UTF_8));

        String decoded = formatter.jwtPayload(header + "." + payload + ".signature");

        assertTrue(decoded.contains("\"sub\" : \"user-1\""), decoded);
        assertTrue(formatter.jwtHeader(header + "." + payload + ".signature").contains("RS256"));
    }

    @Test
    public void jwtPayloadIsEmptyForAMalformedToken() {
        assertEquals("", formatter.jwtPayload("not-a-jwt"));
        assertEquals("", formatter.jwtPayload("a.%%%.c"));
    }
}
