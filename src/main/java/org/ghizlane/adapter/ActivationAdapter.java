package org.ghizlane.adapter;
import org.ghizlane.activation.ActivationFunction;
public class ActivationAdapter implements ActivationFunction {
    private final LegacyActivation legacy;
    public ActivationAdapter(LegacyActivation legacy) {
        this.legacy = legacy;
    }
    @Override
    public double activate(double x) {
        return legacy.compute(x);
    }
}