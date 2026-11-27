package org.ghizlane;

import org.ghizlane.activation.Identity;
import org.ghizlane.model.*;
import org.ghizlane.state.TrainingState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StateTest {

    private NeuralNetwork createNetwork() {

        NeuralNetwork network = new NeuralNetwork();

        network.addLayer(new InputLayer(3));
        network.addLayer(
                new HiddenLayer(5, new Identity()));

        network.addLayer(
                new OutputLayer(2, new Identity()));

        return network;
    }

    @Test
    void testConstructionState() {

        NeuralNetwork network = createNetwork();

        assertEquals(
                "Construction", network.getState());

        assertThrows(
                IllegalStateException.class,
                () -> network.predict(
                        new double[]{1, 2, 3})
        );
    }

    @Test
    void testTrainingState() {

        NeuralNetwork network = createNetwork();

        network.setState(new TrainingState());

        assertThrows(
                IllegalStateException.class,
                () -> network.predict(
                        new double[]{1, 2, 3})
        );
    }

    @Test
    void testTrainAndPredict() {

        NeuralNetwork network = createNetwork();

        network.train();

        assertEquals("Trained", network.getState());

        assertArrayEquals(
                new double[]{7.5, 7.5},
                network.predict(new double[]{1, 2, 3}),
                0.0001
        );
    }

    @Test
    void testFit() {

        NeuralNetwork network = createNetwork();

        network.fit();

        assertEquals("Trained", network.getState());
    }
}