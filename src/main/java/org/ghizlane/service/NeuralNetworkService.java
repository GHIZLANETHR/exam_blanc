package org.ghizlane.service;

import org.ghizlane.activation.Sigmoid;
import org.ghizlane.annotations.SecuredBy;
import org.ghizlane.model.*;
import org.springframework.stereotype.Service;

@Service
public class NeuralNetworkService {

    private NeuralNetwork network;

    @SecuredBy(roles = {"ADMIN"})
    public void createNetwork() {

        network = new NeuralNetwork();

        network.addLayer(new InputLayer(3));

        network.addLayer(
                new HiddenLayer(5, new Sigmoid()));

        network.addLayer(
                new OutputLayer(2, new Sigmoid()));
    }

    @SecuredBy(roles = {"ADMIN"})
    public void fit() {
        network.fit();
    }

    @SecuredBy(roles = {"ADMIN"})
    public void train() {
        network.train();
    }

    @SecuredBy(roles = {"ADMIN", "USER"})
    public double[] predict(double[] input) {
        return network.predict(input);
    }

    @SecuredBy(roles = {"ADMIN", "USER"})
    public String getState() {
        return network.getState();
    }
}