package de.bwaldvogel.log4j;

import static org.junit.Assert.assertFalse;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;

import org.apache.logging.log4j.core.Filter;
import org.apache.logging.log4j.core.Layout;
import org.apache.logging.log4j.core.config.Configuration;
import org.junit.Test;

public class SystemdJournalAppenderCompatibilityTest {

    @Test
    public void testCreateAppenderLayoutParameterIsRaw() throws Exception {
        // Log4j 3 removed Layout's type parameter. A Layout<?> signature in the
        // plugin factory makes Log4j 3 reflection throw MalformedParameterizedTypeException.
        Method createAppender = SystemdJournalAppender.class.getMethod("createAppender",
                String.class, String.class, String.class, String.class, String.class, String.class,
                String.class, String.class, String.class, String.class, String.class,
                Layout.class, Filter.class, Configuration.class);
        Parameter layoutParameter = createAppender.getParameters()[11];
        assertFalse("createAppender must use a raw Layout parameter",
                layoutParameter.getParameterizedType() instanceof ParameterizedType);
    }
}
