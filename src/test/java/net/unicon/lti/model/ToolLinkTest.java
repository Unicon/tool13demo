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

public class ToolLinkTest {

    @Test
    public void testConstructorAndAccessors() {
        ToolLink toolLink = new ToolLink("id", "Title", "Desc", true, 10f);

        assertEquals("id", toolLink.getToolLinkId());
        assertEquals("Title", toolLink.getTitle());
        assertEquals("Desc", toolLink.getDescription());
        assertEquals(true, toolLink.getIsAssignment());
        assertEquals(10f, toolLink.getMaxGrade());

        toolLink.setTitle("T2");
        toolLink.setDescription("D2");
        toolLink.setIsAssignment(false);
        toolLink.setMaxGrade(5f);

        assertEquals("T2", toolLink.getTitle());
        assertEquals("D2", toolLink.getDescription());
        assertEquals(false, toolLink.getIsAssignment());
        assertEquals(5f, toolLink.getMaxGrade());
        assertNull(new ToolLink().getToolLinkId());
    }

    @Test
    public void testEqualsComparesToolLinkIdByValue() {
        ToolLink toolLink = new ToolLink("id", "Title", "Desc", true, 10f);

        assertEquals(toolLink, toolLink);
        assertEquals(toolLink, new ToolLink("id", "Other", null, null, null));
        assertEquals(toolLink, new ToolLink(new String("id"), "Title", "Desc", true, 10f));
        assertNotEquals(toolLink, new ToolLink("other-id", "Title", "Desc", true, 10f));
        assertNotEquals(toolLink, null);
        assertNotEquals(toolLink, "id");
    }

    @Test
    public void testHashCode() {
        // equal links (same id, any title) have the same hash code
        assertEquals(new ToolLink("id", "Title", "Desc", true, 10f).hashCode(), new ToolLink(new String("id"), "Other", null, null, null).hashCode());
        assertEquals("id".hashCode(), new ToolLink("id", "Title", "Desc", true, 10f).hashCode());
        assertEquals(0, new ToolLink(null, null, null, null, null).hashCode());
    }
}
