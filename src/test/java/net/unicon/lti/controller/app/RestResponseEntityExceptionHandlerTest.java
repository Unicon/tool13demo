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
package net.unicon.lti.controller.app;

import io.jsonwebtoken.ExpiredJwtException;
import net.unicon.lti.exceptions.DataServiceException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.web.context.request.ServletWebRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RestResponseEntityExceptionHandlerTest {

    private final RestResponseEntityExceptionHandler handler = new RestResponseEntityExceptionHandler();

    private final ServletWebRequest webRequest = new ServletWebRequest(new MockHttpServletRequest(), new MockHttpServletResponse());

    @Test
    public void testDataServiceExceptionIsAConflict() {
        ResponseEntity<Object> response = handler.handleDataServiceException(new DataServiceException("db problem"), webRequest);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("db problem", response.getBody());
    }

    @Test
    public void testExpiredJwtExceptionIsUnauthorized() {
        ResponseEntity<Object> response = handler.handleExpiredJwtException(new ExpiredJwtException(null, null, "token expired"), webRequest);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("token expired", response.getBody());
    }
}
