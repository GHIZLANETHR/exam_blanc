package org.ghizlane.state;

import org.ghizlane.model.NeuralNetwork;

public class TrainingState implements NetworkState {

    @Override
    public String getName() {
        return "Training";
    }

    @Override
    public void train(NeuralNetwork network) {

        System.out.println("Entrainement en cours...");

        // Simulation de la phase d'entrainement

        network.setState(new TrainedState());

        System.out.println("Entrainement termine");
    }
}