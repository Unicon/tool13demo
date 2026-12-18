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

import jakarta.validation.constraints.NotBlank;

/**
 * The fields an admin can set when creating or updating a platform deployment, so a request body can't set the
 * key id or the linked contexts. The issuer, client id and OIDC endpoint are required, as they are in the database.
 */
public record PlatformDeploymentRequest(@NotBlank String iss, @NotBlank String clientId, @NotBlank String oidcEndpoint, String jwksEndpoint,
                                        String oAuth2TokenUrl, String oAuth2TokenAud, String deploymentId) {

    public PlatformDeployment toEntity() {
        PlatformDeployment platformDeployment = new PlatformDeployment();
        applyTo(platformDeployment);
        platformDeployment.setoAuth2TokenAud(oAuth2TokenAud);
        return platformDeployment;
    }

    /**
     * Copies the fields an update changes; the token audience is only set when the deployment is created.
     */
    public void applyTo(PlatformDeployment platformDeployment) {
        platformDeployment.setIss(iss);
        platformDeployment.setClientId(clientId);
        platformDeployment.setOidcEndpoint(oidcEndpoint);
        platformDeployment.setJwksEndpoint(jwksEndpoint);
        platformDeployment.setoAuth2TokenUrl(oAuth2TokenUrl);
        platformDeployment.setDeploymentId(deploymentId);
    }

}
