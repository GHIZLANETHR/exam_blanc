package org.ghizlane.decorator;

import org.ghizlane.model.Layer;
import java.util.Arrays;

public class LoggingLayer extends LayerDecorator {

    public LoggingLayer(Layer layer) {
        super(layer);
    }

    @Override
    public double[] forward(double[] input) {

        System.out.println(
                "Input : " + Arrays.toString(input));

        double[] output = super.forward(input);

        System.out.println(
                "Output : " + Arrays.toString(output));

        return output;
    }
}