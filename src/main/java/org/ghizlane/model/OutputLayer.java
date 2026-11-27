package org.ghizlane.model;

import org.ghizlane.activation.ActivationFunction;

public class OutputLayer extends Layer {

    public OutputLayer(int size,
                       ActivationFunction function) {

        super(size, function);
    }
}