package org.ghizlane.service;

import org.ghizlane.activation.Sigmoid;
import org.ghizlane.model.*;
import org.springframework.stereotype.Service;

@Service
public class NeuralNetworkService {
    private NeuralNetwork network;
    public void createNetwork() {
        network = new NeuralNetwork();
        network.addLayer(new InputLayer(3));
        network.addLayer(new HiddenLayer(5, new Sigmoid()));
        network.addLayer(new OutputLayer(2, new Sigmoid()));
    }
    public void fit() {
        network.fit();
    }
    public void train() {
        network.train();
    }
    public double[] predict(double[] input) {
        return network.predict(input);
    }

    public String getState() {
        return network.getState();
    }
}