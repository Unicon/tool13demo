package net.unicon.lti.utils.lti;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LtiLinkUtilsTest {

    @Test
    public void testReadsTheLinkParameter() {
        assertEquals(Optional.of("1234"), LtiLinkUtils.linkParameter("https://tool.example.com/lti3?link=1234"));
    }

    @Test
    public void testReadsTheLinkAmongOtherParameters() {
        assertEquals(Optional.of("1234"), LtiLinkUtils.linkParameter("https://tool.example.com/lti3?a=1&link=1234&b=2"));
    }

    @Test
    public void testDecodesTheLink() {
        assertEquals(Optional.of("a b/c"), LtiLinkUtils.linkParameter("https://tool.example.com/lti3?link=a%20b%2Fc"));
    }

    @Test
    public void testNoLinkParameter() {
        // the old substring parsing turned this into "://tool.example.com/lti3"
        assertEquals(Optional.empty(), LtiLinkUtils.linkParameter("https://tool.example.com/lti3"));
        assertEquals(Optional.empty(), LtiLinkUtils.linkParameter("https://tool.example.com/lti3?other=1"));
        assertEquals(Optional.empty(), LtiLinkUtils.linkParameter("https://tool.example.com/lti3?link="));
    }

    @Test
    public void testNoTargetLinkUri() {
        assertEquals(Optional.empty(), LtiLinkUtils.linkParameter(null));
        assertEquals(Optional.empty(), LtiLinkUtils.linkParameter(" "));
    }

    @Test
    public void testUnreadableUri() {
        assertEquals(Optional.empty(), LtiLinkUtils.linkParameter("https://tool.example.com/lti3?link=%zz"));
    }

    @Test
    public void testTargetLinkUriEncodesTheLink() {
        assertEquals("https://tool.example.com/lti3?link=1234", LtiLinkUtils.targetLinkUri("https://tool.example.com", "1234"));
        assertEquals("https://tool.example.com/lti3?link=a+b%2Fc%26d", LtiLinkUtils.targetLinkUri("https://tool.example.com", "a b/c&d"));
    }

    @Test
    public void testTargetLinkUriRoundTrips() {
        for (String id : new String[] {"1234", "a b/c&d", "100%", "ñ=?"}) {
            assertEquals(Optional.of(id), LtiLinkUtils.linkParameter(LtiLinkUtils.targetLinkUri("https://tool.example.com", id)));
        }
    }

    @Test
    public void testCannotBeInstantiated() throws Exception {
        Constructor<LtiLinkUtils> constructor = LtiLinkUtils.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        InvocationTargetException exception = assertThrows(InvocationTargetException.class, constructor::newInstance);
        assertInstanceOf(IllegalStateException.class, exception.getCause());
    }

}
