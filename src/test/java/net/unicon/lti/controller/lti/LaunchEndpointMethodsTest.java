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
package net.unicon.lti.controller.lti;

import net.unicon.lti.repository.LtiContextRepository;
import net.unicon.lti.repository.LtiLinkRepository;
import net.unicon.lti.repository.PlatformDeploymentRepository;
import net.unicon.lti.service.app.APIJWTService;
import net.unicon.lti.service.lti.DeepLinkService;
import net.unicon.lti.service.lti.LTIDataService;
import net.unicon.lti.service.lti.LTIJWTService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.mock;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * The launch endpoints take only the GET and POST requests a platform sends; anything else is
 * turned away before it reaches the launch handling.
 */
class LaunchEndpointMethodsTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        LTIDataService ltiDataService = mock(LTIDataService.class);
        LTI3Controller lti3Controller = new LTI3Controller(mock(LTIJWTService.class), mock(APIJWTService.class),
                mock(LtiLinkRepository.class), ltiDataService, mock(DeepLinkService.class), mock(LtiContextRepository.class));
        OIDCController oidcController = new OIDCController(mock(PlatformDeploymentRepository.class), ltiDataService);

        mockMvc = MockMvcBuilders.standaloneSetup(lti3Controller, oidcController).build();
    }

    @Test
    void lti3RejectsPut() throws Exception {
        mockMvc.perform(put("/lti3"))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(header().string("Allow", "GET, POST"));
    }

    @Test
    void stateNonceCheckedRejectsDelete() throws Exception {
        mockMvc.perform(delete("/lti3/stateNonceChecked"))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(header().string("Allow", "GET, POST"));
    }

    @Test
    void loginInitiationsRejectsPutDeleteAndPatch() throws Exception {
        mockMvc.perform(put("/oidc/login_initiations")).andExpect(status().isMethodNotAllowed());
        mockMvc.perform(delete("/oidc/login_initiations")).andExpect(status().isMethodNotAllowed());
        mockMvc.perform(patch("/oidc/login_initiations"))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(header().string("Allow", "GET, POST"));
    }

}
