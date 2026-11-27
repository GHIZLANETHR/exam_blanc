package org.ghizlane.service;

import org.ghizlane.activation.Sigmoid;
import org.ghizlane.annotations.SecuredBy;
import org.ghizlane.model.*;
import org.springframework.stereotype.Service;
import org.ghizlane.builder.NeuralNetworkBuilder;
@Service
public class NeuralNetworkService {

    private NeuralNetwork network;

    @SecuredBy(roles = {"ADMIN"})
    public void createNetwork() {

        network = new NeuralNetworkBuilder()
                .inputLayer(3)
                .hiddenLayer(5, new Sigmoid())
                .outputLayer(2, new Sigmoid())
                .build();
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