package net.unicon.lti;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Starts the whole application against an in-memory database, with Liquibase creating the schema
 * and Hibernate validating it. No other test loads the application context, so without this a
 * schema mismatch or a wiring failure would only show up on the first deployment.
 */
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:context;MODE=MySQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.driverClassName=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password="})
class ApplicationContextTest {

    @Test
    void contextStartsAndTheSchemaValidates() {
        // starting the context is the test
    }

}
