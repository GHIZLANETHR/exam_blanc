package org.ghizlane.model;

import org.ghizlane.activation.ActivationFunction;
import java.util.ArrayList;
import java.util.List;
public abstract class Layer {
    protected final List<Neuron> neurons = new ArrayList<>();
    protected Layer() {
    }
    public Layer(int size, ActivationFunction function) {
        if (size <= 0) {
            throw new IllegalArgumentException("La couche doit contenir des neurones");
        }
        for (int i = 0; i < size; i++) {
            neurons.add(new Neuron(0, function));
        }
    }
    public List<Neuron> getNeurons() {
        return List.copyOf(neurons);
    }
    public void connectFrom(Layer previousLayer) {
        for (Neuron destination : getNeurons()) {
            for (Neuron source : previousLayer.getNeurons()) {
                destination.addConnection(
                        new Connection(source, destination, 0.5
                        )
                );
            }
        }
    }

    public double[] forward(double[] input) {

        List<Neuron> current = getNeurons();

        double[] output =
                new double[current.size()];

        for (int i = 0; i < current.size(); i++) {
            output[i] = current.get(i).calculate();
        }

        return output;
    }
}