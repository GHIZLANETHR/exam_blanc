package org.ghizlane;

import org.ghizlane.activation.*;
import org.ghizlane.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {
    @Test
    void testNeuron() {
        Neuron n1 = new Neuron(0, new Identity());
        Neuron n2 = new Neuron(0, new Identity());
        n1.setOutput(2);
        n2.setOutput(3);
        Neuron destination = new Neuron(0.1, new Identity());
        destination.addConnection(new Connection(n1, destination, 0.5));
        destination.addConnection(new Connection(n2, destination, 0.4));
        assertEquals(2.3, destination.calculate(), 0.0001);
        // Changement dynamique de la strategie
        destination.setActivationFunction(new Sigmoid());
        assertEquals(
                1 / (1 + Math.exp(-2.3)),
                destination.calculate(),
                0.0001
        );
    }

    @Test
    void testInvalidWeight() {

        Neuron n1 = new Neuron(0, new Identity());
        Neuron n2 = new Neuron(0, new Identity());

        assertThrows(
                IllegalArgumentException.class,
                () -> new Connection(n1, n2, 1.5)
        );
    }

    @Test
    void testLayers() {

        InputLayer input = new InputLayer(3);

        HiddenLayer hidden =
                new HiddenLayer(5, new Identity());

        OutputLayer output =
                new OutputLayer(2, new Identity());

        hidden.connectFrom(input);
        output.connectFrom(hidden);

        double[] values =
                input.forward(new double[]{1, 2, 3});

        values = hidden.forward(values);
        values = output.forward(values);

        assertEquals(5, hidden.getNeurons().size());

        assertArrayEquals(
                new double[]{7.5, 7.5},
                values,
                0.0001
        );
    }
}