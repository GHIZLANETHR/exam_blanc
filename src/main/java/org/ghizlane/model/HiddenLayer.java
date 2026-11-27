package org.ghizlane.model;

import org.ghizlane.activation.ActivationFunction;

public class HiddenLayer extends Layer {

    public HiddenLayer(int size,
                       ActivationFunction function) {

        super(size, function);
    }
}