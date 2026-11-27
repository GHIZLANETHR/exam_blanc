package org.ghizlane;

import org.ghizlane.activation.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {

    @Test
    void testActivationFunctions() {

        ActivationFunction function = new Sigmoid();
        assertEquals(0.5, function.activate(0), 0.0001);

        function = new Identity();
        assertEquals(5.0, function.activate(5));

        function = new ReLU();
        assertEquals(0.0, function.activate(-3));
        assertEquals(3.0, function.activate(3));

        System.out.println("Strategy : OK");
    }
}