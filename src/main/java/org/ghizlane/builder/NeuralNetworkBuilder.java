package org.ghizlane.builder;

import org.ghizlane.activation.ActivationFunction;
import org.ghizlane.factory.LayerFactory;
import org.ghizlane.model.NeuralNetwork;

public class NeuralNetworkBuilder {
    private final NeuralNetwork network =
            new NeuralNetwork();
    private boolean inputAdded;
    private boolean outputAdded;
    private boolean built;
    public NeuralNetworkBuilder inputLayer(int size) {

        if (inputAdded || built) {
            throw new IllegalStateException(
                    "Couche d'entree deja ajoutee");
        }
        network.addLayer(
                LayerFactory.createLayer(
                        "INPUT", size, null)
        );
        inputAdded = true;
        return this;
    }
    public NeuralNetworkBuilder hiddenLayer(
            int size,
            ActivationFunction function) {

        if (!inputAdded || outputAdded || built) {
            throw new IllegalStateException(
                    "Couche cachee interdite");
        }

        network.addLayer(
                LayerFactory.createLayer(
                        "HIDDEN", size, function)
        );

        return this;
    }

    public NeuralNetworkBuilder outputLayer(
            int size,
            ActivationFunction function) {

        if (!inputAdded || outputAdded || built) {
            throw new IllegalStateException(
                    "Couche de sortie interdite");
        }

        network.addLayer(
                LayerFactory.createLayer(
                        "OUTPUT", size, function)
        );

        outputAdded = true;

        return this;
    }

    public NeuralNetwork build() {

        if (!inputAdded || !outputAdded || built) {
            throw new IllegalStateException(
                    "Construction invalide");
        }

        built = true;

        return network;
    }
}