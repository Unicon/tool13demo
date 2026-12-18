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

import java.sql.Timestamp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BaseEntityTest {

    @Test
    public void testPreCreateSetsBothTimestampsToNow() {
        BaseEntity entity = new BaseEntity();
        long before = System.currentTimeMillis();

        entity.preCreate();

        long after = System.currentTimeMillis();
        assertNotNull(entity.getCreatedAt());
        assertSame(entity.getCreatedAt(), entity.getUpdatedAt());
        assertTrue(entity.getCreatedAt().getTime() >= before && entity.getCreatedAt().getTime() <= after);
    }

    @Test
    public void testPreUpdateOnlyChangesUpdatedAt() {
        BaseEntity entity = new BaseEntity();
        Timestamp created = new Timestamp(1000L);
        entity.setCreatedAt(created);
        entity.setUpdatedAt(new Timestamp(1000L));
        long before = System.currentTimeMillis();

        entity.preUpdate();

        assertSame(created, entity.getCreatedAt());
        assertTrue(entity.getUpdatedAt().getTime() >= before);
        assertFalse(entity.getUpdatedAt().equals(created));
    }

    @Test
    public void testAccessors() {
        BaseEntity entity = new BaseEntity();
        assertNull(entity.getVersion());
        Timestamp created = new Timestamp(1L);
        Timestamp updated = new Timestamp(2L);

        entity.setCreatedAt(created);
        entity.setUpdatedAt(updated);
        entity.setVersion(3);

        assertSame(created, entity.getCreatedAt());
        assertSame(updated, entity.getUpdatedAt());
        assertEquals(3, entity.getVersion());
    }
}
