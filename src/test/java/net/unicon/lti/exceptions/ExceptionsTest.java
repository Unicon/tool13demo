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
package net.unicon.lti.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ExceptionsTest {

    @Test
    public void testExceptionsKeepTheirMessage() {
        assertMessage(new BadTokenException("bad token"), "bad token");
        assertMessage(new DataServiceException("data"), "data");
        assertMessage(new RegistrationException("registration"), "registration");
        assertMessage(new ConnectionException("connection"), "connection");
    }

    private void assertMessage(Exception exception, String message) {
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }
}
