package org.ghizlane.decorator;

import org.ghizlane.model.Layer;
import org.ghizlane.model.Neuron;
import java.util.List;

public abstract class LayerDecorator extends Layer {
    protected final Layer layer;
    public LayerDecorator(Layer layer) {
        this.layer = layer;
    }
    @Override
    public double[] forward(double[] input) {
        return layer.forward(input);
    }
    @Override
    public List<Neuron> getNeurons() {
        return layer.getNeurons();
    }
    @Override
    public void connectFrom(Layer previousLayer) {
        layer.connectFrom(previousLayer);
    }
}