package org.ghizlane;

import org.ghizlane.activation.ActivationFunction;
import org.ghizlane.adapter.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdapterTest {

    @Test
    void testAdapter() {

        LegacyActivation oldFunction =
                new LegacyActivation();

        ActivationFunction adapter =
                new ActivationAdapter(oldFunction);

        double result = adapter.activate(2);

        assertEquals(Math.tanh(2), result, 0.0001);

        System.out.println("Adapter Test : " + result);
    }
}