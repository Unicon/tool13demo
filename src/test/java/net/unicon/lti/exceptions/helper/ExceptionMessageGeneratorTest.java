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
package net.unicon.lti.exceptions.helper;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExceptionMessageGeneratorTest {

    private final ExceptionMessageGenerator generator = new ExceptionMessageGenerator();

    @Test
    public void testWithoutException() {
        assertEquals("custom\n", generator.exceptionMessage("custom", null));
    }

    @Test
    public void testWithExceptionWithoutCause() {
        assertEquals("custom\nException : boom", generator.exceptionMessage("custom", new RuntimeException("boom")));
    }

    @Test
    public void testWithExceptionAndCause() {
        Exception e = new RuntimeException("boom", new IllegalStateException("root"));
        assertEquals("custom\nException : boom\nCause :root", generator.exceptionMessage("custom", e));
    }
}
