/**
 * Copyright 2021 Unicon (R)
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
package net.unicon.lti.model.lti.dto;

import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import net.unicon.lti.utils.DemoAudience;

import static net.unicon.lti.utils.LtiStrings.*;


public class LoginInitiationDTO {

    private String iss;
    private String loginHint;
    private String targetLinkUri;
    private String ltiMessageHint;
    private String clientId;
    private String deploymentId; //we need this one because canvas sends it with the wrong name...
    private String ltiDeploymentId;
    private String ltiStorageTarget;
    private String demoAudience; // Not part of LTI: which demo experience to show (see DemoAudience)


    public LoginInitiationDTO() {//Empty on purpose
    }

    public LoginInitiationDTO(String iss, String loginHint, String targetLinkUri, String ltiMessageHint, String clientId, String deploymentId, String ltiDeploymentId, String ltiStorageTarget) {
        this.iss = iss;
        this.loginHint = loginHint;
        this.targetLinkUri = targetLinkUri;
        this.ltiMessageHint = ltiMessageHint;
        this.clientId = clientId;
        this.deploymentId = deploymentId;
        this.ltiDeploymentId = ltiDeploymentId;
        this.ltiStorageTarget =ltiStorageTarget;
    }

    public LoginInitiationDTO(HttpServletRequest req) {
        // Blank counts as missing: the rest of the login flow checks these optional parameters against null.
        this(StringUtils.trimToNull(req.getParameter(OIDC_ISS)),
                StringUtils.trimToNull(req.getParameter(OIDC_LOGIN_HINT)),
                StringUtils.trimToNull(req.getParameter(OIDC_TARGET_LINK_URI)),
                StringUtils.trimToNull(req.getParameter(OIDC_LTI_MESSAGE_HINT)),
                StringUtils.trimToNull(req.getParameter(OIDC_CLIENT_ID)),
                StringUtils.trimToNull(req.getParameter(OIDC_DEPLOYMENT_ID_CANVAS)),
                StringUtils.trimToNull(req.getParameter(OIDC_DEPLOYMENT_ID)),
                StringUtils.trimToNull(req.getParameter(OIDC_LTI_STORAGE_TARGET))
        );
        // Demo audience: an explicit choice (from the chooser page) wins over one baked into the target link.
        String requested = DemoAudience.normalize(req.getParameter(DemoAudience.PARAM));
        this.demoAudience = requested != null ? requested : DemoAudience.fromTargetLinkUri(this.targetLinkUri);
    }

    public String getDemoAudience() {
        return demoAudience;
    }

    public void setDemoAudience(String demoAudience) {
        this.demoAudience = DemoAudience.normalize(demoAudience);
    }

    public String getIss() {
        return iss;
    }

    public void setIss(String iss) {
        this.iss = iss;
    }

    public String getLoginHint() {
        return loginHint;
    }

    public void setLoginHint(String loginHint) {
        this.loginHint = loginHint;
    }

    public String getTargetLinkUri() {
        return targetLinkUri;
    }

    public void setTargetLinkUri(String targetLinkUri) {
        this.targetLinkUri = targetLinkUri;
    }

    public String getLtiMessageHint() {
        return ltiMessageHint;
    }

    public void setLtiMessageHint(String ltiMessageHint) {
        this.ltiMessageHint = ltiMessageHint;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getDeploymentId() {
        return deploymentId;
    }

    public void setDeploymentId(String deploymentId) {
        this.deploymentId = deploymentId;
    }

    public String getLtiDeploymentId() {
        return ltiDeploymentId;
    }

    public void setLtiDeploymentId(String ltiDeploymentId) {
        this.ltiDeploymentId = ltiDeploymentId;
    }

    public String getLtiStorageTarget() {
        return ltiStorageTarget;
    }

    public void setLtiStorageTarget(String ltiStorageTarget) {
        this.ltiStorageTarget = ltiStorageTarget;
    }
}
