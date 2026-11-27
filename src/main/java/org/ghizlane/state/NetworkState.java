package org.ghizlane.state;

import org.ghizlane.model.NeuralNetwork;
public interface NetworkState {

    String getName();

    default void fit(NeuralNetwork network) {
        throw new IllegalStateException(
                "Fit interdit dans cet etat");
    }

    default void train(NeuralNetwork network) {
        throw new IllegalStateException(
                "Training interdit dans cet etat");
    }

    default double[] predict(NeuralNetwork network,
                             double[] input) {

        throw new IllegalStateException(
                "Le reseau n'est pas entraine");
    }
}