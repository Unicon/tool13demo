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

public class ConfigEntityTest {

    @Test
    public void testConstructorsAndAccessors() {
        ConfigEntity empty = new ConfigEntity();
        assertNull(empty.getName());
        assertNull(empty.getValue());

        ConfigEntity config = new ConfigEntity("name", "value");
        assertEquals("name", config.getName());
        assertEquals("value", config.getValue());

        config.setId(5L);
        config.setName("other");
        config.setValue("v2");
        assertEquals(5L, config.getId());
        assertEquals("other", config.getName());
        assertEquals("v2", config.getValue());
    }

    @Test
    public void testConstructorRejectsNullName() {
        assertThrows(AssertionError.class, () -> new ConfigEntity(null, "value"));
    }

    @Test
    public void testEqualsAndHashCode() {
        ConfigEntity config = new ConfigEntity("name", "value");
        config.setId(1L);
        ConfigEntity same = new ConfigEntity("name", "different value");
        same.setId(1L);
        ConfigEntity otherId = new ConfigEntity("name", "value");
        otherId.setId(2L);
        ConfigEntity otherName = new ConfigEntity("other", "value");
        otherName.setId(1L);

        assertEquals(config, config);
        assertEquals(config, same);
        assertEquals(config.hashCode(), same.hashCode());
        assertEquals(31 + "name".hashCode(), config.hashCode());
        assertNotEquals(config, otherId);
        assertNotEquals(config, otherName);
        assertNotEquals(config, null);
        assertNotEquals(config, "name");
    }
}
