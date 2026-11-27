package org.ghizlane;

import org.ghizlane.security.SecurityContext;
import org.ghizlane.service.NeuralNetworkService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SecurityTest {

    @Autowired
    private NeuralNetworkService service;

    @AfterEach
    void logout() {
        SecurityContext.logout();
    }

    @Test
    void testAdminAuthorized() {

        SecurityContext.authenticate("ADMIN");

        assertDoesNotThrow(() -> {

            service.createNetwork();
            service.train();

        });

        assertEquals("Trained", service.getState());
    }

    @Test
    void testUserForbidden() {

        SecurityContext.authenticate("USER");

        assertThrows(
                SecurityException.class,
                service::createNetwork
        );

        assertThrows(
                SecurityException.class,
                service::train
        );
    }

    @Test
    void testUserPrediction() {

        SecurityContext.authenticate("ADMIN");

        service.createNetwork();
        service.fit();

        SecurityContext.authenticate("USER");

        double[] result =
                service.predict(new double[]{1, 2, 3});

        assertEquals(2, result.length);

        for (double value : result) {
            assertTrue(value >= 0 && value <= 1);
        }
    }

    @Test
    void testUnauthenticatedUser() {

        SecurityContext.logout();

        assertThrows(
                SecurityException.class,
                service::createNetwork
        );
    }
}