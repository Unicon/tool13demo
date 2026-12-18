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
package net.unicon.lti.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ApiOneUseTokenTest {

    @Test
    public void testConstructorAndAccessors() {
        ApiOneUseToken token = new ApiOneUseToken("abc");
        assertEquals("abc", token.getToken());

        token.setTokenId(7L);
        token.setToken("def");

        assertEquals(7L, token.getTokenId());
        assertEquals("def", token.getToken());
    }

    @Test
    public void testConstructorRejectsBlankToken() {
        assertThrows(AssertionError.class, () -> new ApiOneUseToken(" "));
        assertThrows(AssertionError.class, () -> new ApiOneUseToken(null));
    }

    @Test
    public void testEqualsAndHashCode() {
        ApiOneUseToken token = new ApiOneUseToken("abc");
        ApiOneUseToken same = new ApiOneUseToken("abc");
        same.setTokenId(99L);

        assertEquals(token, token);
        assertEquals(token, same);
        assertEquals(token.hashCode(), same.hashCode());
        assertEquals(31 * "abc".hashCode(), token.hashCode());
        assertNotEquals(token, new ApiOneUseToken("xyz"));
        assertNotEquals(token, null);
        assertNotEquals(token, "abc");
    }

    @Test
    public void testHashCodeWithNullToken() {
        ApiOneUseToken token = new ApiOneUseToken();
        assertNull(token.getToken());
        assertEquals(0, token.hashCode());
        assertEquals(token, new ApiOneUseToken());
    }
}
