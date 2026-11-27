package org.ghizlane.decorator;

import org.ghizlane.model.Layer;

public class TimingLayer extends LayerDecorator {
    private long lastDuration;

    public TimingLayer(Layer layer) {
        super(layer);
    }
    @Override
    public double[] forward(double[] input) {
        long start = System.nanoTime();
        double[] output = super.forward(input);
        lastDuration = System.nanoTime() - start;
        System.out.println(
                "Temps d'execution : "
                        + lastDuration + " ns");

        return output;
    }

    public long getLastDuration() {
        return lastDuration;
    }
}