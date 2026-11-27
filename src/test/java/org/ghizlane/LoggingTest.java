package org.ghizlane;

import org.ghizlane.security.SecurityContext;
import org.ghizlane.service.NeuralNetworkService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class LoggingTest {

    @Autowired
    private NeuralNetworkService service;

    @Test
    void testLogging(CapturedOutput output) {
        SecurityContext.authenticate("ADMIN");
        service.createNetwork();

        assertTrue(
                output.getAll().contains(
                        "Debut : createNetwork"));

        assertTrue(
                output.getAll().contains(
                        "Fin : createNetwork"));

        assertTrue(
                output.getAll().contains("Duree :"));
    }
    @AfterEach
    void logout() {
        SecurityContext.logout();
    }
}