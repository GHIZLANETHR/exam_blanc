package org.ghizlane.model;

import org.ghizlane.activation.Identity;

public class InputLayer extends Layer {

    public InputLayer(int size) {
        super(size, new Identity());
    }

    @Override
    public double[] forward(double[] input) {

        if (input.length != neurons.size()) {
            throw new IllegalArgumentException(
                    "Nombre d'entrees incorrect");
        }

        for (int i = 0; i < neurons.size(); i++) {
            neurons.get(i).setOutput(input[i]);
        }

        return input.clone();
    }
}