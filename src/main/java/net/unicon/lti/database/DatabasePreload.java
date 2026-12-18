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
package net.unicon.lti.database;

import lombok.RequiredArgsConstructor;
import net.unicon.lti.model.LtiUserEntity;
import net.unicon.lti.model.PlatformDeployment;
import net.unicon.lti.model.ToolLink;
import net.unicon.lti.repository.LtiUserRepository;
import net.unicon.lti.repository.PlatformDeploymentRepository;
import net.unicon.lti.repository.ToolLinkRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.util.Set;

/**
 * Check if the database has initial data in it,
 * if it is empty on startup then we populate it with some initial data
 */
@Component
@Profile("!test")
// only load this when running the application (not for unit tests which have the 'testing' profile active)
@RequiredArgsConstructor
public class DatabasePreload {

    static final Logger log = LoggerFactory.getLogger(DatabasePreload.class);


    private final LtiUserRepository ltiUserRepository;
    private final PlatformDeploymentRepository platformDeploymentRepository;

    private final PlatformDeploymentResourceService platformDeploymentResources;

    private final LtiUserEntityResourceService ltiUserEntityResourceService;

    private final ToolLinkRepository toolLinkRepository;

    private final ToolLinkResourceService toolLinkResourceService;

    @PostConstruct
    public void init() throws IOException {

        if (platformDeploymentRepository.count() > 0) {
            // done, no preloading
            log.info("INIT - no preload");
        } else {
            buildDataFromFiles();
        }

        // Sample content is checked on its own, so databases created before it existed also get it.
        if (toolLinkRepository.count() == 0) {
            for (ToolLink toolLink : toolLinkResourceService.getResources(ToolLink.class)) {
                log.info("Storing sample content: " + toolLink.getToolLinkId());
                toolLinkRepository.save(toolLink);
            }
        }
    }

    public void buildDataFromFiles() throws IOException {
        Set<PlatformDeployment> deploymentPlatforms = platformDeploymentResources.getResources(PlatformDeployment.class);
        for (PlatformDeployment deploymentPlatform : deploymentPlatforms) {
            log.info("Storing: " + deploymentPlatform.getKeyId() + " : " + deploymentPlatform.getIss());
            // a seed row is always new: the version in the file would make Spring Data merge it
            // instead, and Hibernate 7 rejects merging a row that doesn't exist
            deploymentPlatform.setVersion(null);
            platformDeploymentRepository.save(deploymentPlatform);
        }

        Set<LtiUserEntity> users = ltiUserEntityResourceService.getResources(LtiUserEntity.class);
        for (LtiUserEntity user : users) {
            // the same for seed users, whose file also fixes the generated id
            user.setUserId(0);
            user.setVersion(null);
            ltiUserRepository.save(user);
        }
    }
}
