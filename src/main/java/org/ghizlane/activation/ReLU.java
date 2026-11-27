package org.ghizlane.activation;

public class ReLU implements ActivationFunction {

    @Override
    public double activate(double x) {
        return Math.max(0, x);
    }
}