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
package net.unicon.lti.config;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ApplicationConfigTest {

    @Mock
    private ConfigurableEnvironment env;

    private ApplicationConfig config;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        config = new ApplicationConfig(env);
    }

    @AfterEach
    public void tearDown() {
        config.shutdown();
    }

    @Test
    public void testInitPublishesTheInstanceAndLeavesTheProfilesAlone() {
        when(env.getActiveProfiles()).thenReturn(new String[]{"dev"});

        config.init();

        verify(env, never()).setActiveProfiles(any(String[].class));
        assertSame(config, ApplicationConfig.getInstance());
        assertSame(env, config.getEnvironment());
    }

    @Test
    public void testApplicationContextIsKeptUntilShutdown() {
        ApplicationContext context = mock(ApplicationContext.class);
        config.init();
        config.setApplicationContext(context);
        assertSame(context, ApplicationConfig.getContext());

        config.shutdown();

        assertNull(ApplicationConfig.getContext());
        assertNull(ApplicationConfig.getInstance());
    }
}
