package org.ghizlane;

import org.ghizlane.activation.*;
import org.ghizlane.builder.NeuralNetworkBuilder;
import org.ghizlane.factory.LayerFactory;
import org.ghizlane.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BuilderFactoryTest {

    @Test
    void testFactory() {

        Layer input = LayerFactory.createLayer(
                "INPUT", 3, null);

        Layer hidden = LayerFactory.createLayer(
                "HIDDEN", 5, new Sigmoid());

        Layer output = LayerFactory.createLayer(
                "OUTPUT", 2, new Identity());

        assertInstanceOf(InputLayer.class, input);
        assertInstanceOf(HiddenLayer.class, hidden);
        assertInstanceOf(OutputLayer.class, output);

        assertEquals(3, input.getNeurons().size());
        assertEquals(5, hidden.getNeurons().size());
        assertEquals(2, output.getNeurons().size());
    }

    @Test
    void testBuilder() {

        NeuralNetwork network =
                new NeuralNetworkBuilder()
                        .inputLayer(3)
                        .hiddenLayer(5, new Identity())
                        .outputLayer(2, new Identity())
                        .build();

        network.fit();

        assertEquals(3, network.getLayers().size());

        assertArrayEquals(
                new double[]{7.5, 7.5},
                network.predict(new double[]{1, 2, 3}),
                0.0001
        );
    }

    @Test
    void testInvalidLayerType() {

        assertThrows(
                IllegalArgumentException.class,
                () -> LayerFactory.createLayer(
                        "UNKNOWN", 3, new Identity())
        );
    }

    @Test
    void testInvalidBuilder() {

        assertThrows(
                IllegalStateException.class,
                () -> new NeuralNetworkBuilder()
                        .inputLayer(3)
                        .build()
        );
    }
}