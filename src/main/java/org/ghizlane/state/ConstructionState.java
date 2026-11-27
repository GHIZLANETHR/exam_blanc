package org.ghizlane.state;

import org.ghizlane.model.NeuralNetwork;

public class ConstructionState implements NetworkState {

    @Override
    public String getName() {
        return "Construction";
    }

    @Override
    public void fit(NeuralNetwork network) {

        network.setState(new TrainedState());
    }

    @Override
    public void train(NeuralNetwork network) {

        network.setState(new TrainingState());

        network.train();
    }
}