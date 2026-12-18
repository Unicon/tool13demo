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
package net.unicon.lti.utils.lti;

import org.apache.commons.lang3.StringUtils;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

/**
 * The demo's content is launched as {target link uri}?link={tool link id}; launches from other
 * placements, such as course navigation, carry no link.
 */
public final class LtiLinkUtils {

    public static final String LINK_PARAMETER = "link";

    private LtiLinkUtils() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * @return the target link URI that launches the given tool link, the reverse of {@link #linkParameter}
     */
    public static String targetLinkUri(String localUrl, String toolLinkId) {
        return localUrl + "/lti3?" + LINK_PARAMETER + "=" + URLEncoder.encode(toolLinkId, StandardCharsets.UTF_8);
    }

    /**
     * @return the tool link id named by the launch's target link URI, or empty if it names none
     */
    public static Optional<String> linkParameter(String targetLinkUri) {
        if (StringUtils.isBlank(targetLinkUri)) {
            return Optional.empty();
        }

        try {
            String link = UriComponentsBuilder.fromUriString(targetLinkUri).build().getQueryParams().getFirst(LINK_PARAMETER);

            return StringUtils.isBlank(link) ? Optional.empty() : Optional.of(URLDecoder.decode(link, StandardCharsets.UTF_8));
        } catch (IllegalArgumentException e) {
            // not a URI we can read a link from
            return Optional.empty();
        }
    }

}
