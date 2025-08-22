package ru.javaops.bootjava.service;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;
import ru.javaops.bootjava.app.config.AppConfig;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.core.NestedExceptionUtils.getRootCause;

@SpringBootTest
@Transactional
@ActiveProfiles("test")

public class AbstractServiceTest {
     //  Check root cause in JUnit: https://github.com/junit-team/junit4/pull/778
    protected <T extends Throwable> void validateRootCause(Class<T> rootExceptionClass, Runnable runnable) {
        assertThrows(rootExceptionClass, () -> {
            try {
                runnable.run();
            } catch (Exception e) {
                throw getRootCause(e);
            }
        });
    }
}


