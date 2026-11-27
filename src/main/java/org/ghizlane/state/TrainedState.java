package org.ghizlane.state;

import org.ghizlane.model.NeuralNetwork;

public class TrainedState implements NetworkState {

    @Override
    public String getName() {
        return "Trained";
    }

    @Override
    public double[] predict(NeuralNetwork network,
                            double[] input) {

        return network.forward(input);
    }
}