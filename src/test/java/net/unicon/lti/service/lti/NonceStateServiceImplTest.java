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
package net.unicon.lti.service.lti;

import net.unicon.lti.model.lti.dto.NonceState;
import net.unicon.lti.repository.NonceStateRepository;
import net.unicon.lti.service.lti.impl.NonceStateServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class NonceStateServiceImplTest {

    @Mock
    private NonceStateRepository nonceStateRepository;

    private NonceStateServiceImpl service;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new NonceStateServiceImpl(nonceStateRepository);
    }

    @Test
    public void deleteOldNoncesDeletesNoncesOlderThanAnHour() {
        long before = System.currentTimeMillis();
        service.deleteOldNonces();
        long after = System.currentTimeMillis();
        ArgumentCaptor<Date> captor = ArgumentCaptor.forClass(Date.class);
        verify(nonceStateRepository).deleteByCreatedAtBefore(captor.capture());
        long hour = 60L * 60 * 1000;
        assertTrue(captor.getValue().getTime() >= before - hour && captor.getValue().getTime() <= after - hour);
    }

    @Test
    public void getNonceLooksUpTheNonce() {
        NonceState nonceState = new NonceState("nonce-1", "hash", "state", "_parent");
        when(nonceStateRepository.findByNonce("nonce-1")).thenReturn(nonceState);
        assertSame(nonceState, service.getNonce("nonce-1"));
    }

    @Test
    public void deleteNonceDeletesTheNonce() {
        service.deleteNonce("nonce-1");
        verify(nonceStateRepository).deleteByNonce("nonce-1");
    }
}
