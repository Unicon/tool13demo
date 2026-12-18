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
package net.unicon.lti.model.lti.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NonceStateTest {

    @Test
    public void testConstructorAndAccessors() {
        NonceState nonceState = new NonceState("nonce", "hash", "state", "_parent");
        assertEquals("nonce", nonceState.getNonce());
        assertEquals("hash", nonceState.getStateHash());
        assertEquals("state", nonceState.getState());
        assertEquals("_parent", nonceState.getLtiStorageTarget());

        nonceState.setNonce("n2");
        nonceState.setStateHash("h2");
        nonceState.setState("s2");
        nonceState.setLtiStorageTarget(null);
        assertEquals("n2", nonceState.getNonce());
        assertEquals("h2", nonceState.getStateHash());
        assertEquals("s2", nonceState.getState());
        assertNull(nonceState.getLtiStorageTarget());
    }

    @Test
    public void testConstructorRejectsBlankValues() {
        assertThrows(AssertionError.class, () -> new NonceState("", "hash", "state", null));
        assertThrows(AssertionError.class, () -> new NonceState("nonce", " ", "state", null));
        assertThrows(AssertionError.class, () -> new NonceState("nonce", "hash", null, null));
    }

    @Test
    public void testEqualsAndHashCode() {
        NonceState nonceState = new NonceState("nonce", "hash", "state", "a");
        NonceState same = new NonceState("nonce", "hash", "state", "b");

        assertEquals(nonceState, nonceState);
        assertEquals(nonceState, same);
        assertEquals(nonceState.hashCode(), same.hashCode());
        assertEquals(31 * "nonce".hashCode(), nonceState.hashCode());
        assertNotEquals(nonceState, new NonceState("other", "hash", "state", "a"));
        assertNotEquals(nonceState, new NonceState("nonce", "other", "state", "a"));
        assertNotEquals(nonceState, new NonceState("nonce", "hash", "other", "a"));
        assertNotEquals(nonceState, null);
        assertNotEquals(nonceState, "nonce");
        assertEquals(0, new NonceState().hashCode());
    }
}
