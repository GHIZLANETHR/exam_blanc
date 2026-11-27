package org.ghizlane;

import org.ghizlane.activation.Identity;
import org.ghizlane.decorator.*;
import org.ghizlane.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DecoratorTest {

    @Test
    void testLoggingLayer() {

        Layer layer = new LoggingLayer(
                new InputLayer(3));

        double[] result =
                layer.forward(new double[]{1, 2, 3});

        assertArrayEquals(
                new double[]{1, 2, 3},
                result,
                0.0001
        );
    }

    @Test
    void testMultipleDecorators() {

        NeuralNetwork network = new NeuralNetwork();

        network.addLayer(new InputLayer(3));

        TimingLayer decoratedLayer = new TimingLayer(
                new LoggingLayer(
                        new HiddenLayer(5, new Identity())
                )
        );

        network.addLayer(decoratedLayer);

        network.addLayer(
                new OutputLayer(2, new Identity()));

        network.fit();

        double[] result =
                network.predict(new double[]{1, 2, 3});

        assertArrayEquals(
                new double[]{7.5, 7.5},
                result,
                0.0001
        );

        assertTrue(decoratedLayer.getLastDuration() >= 0);
    }
}