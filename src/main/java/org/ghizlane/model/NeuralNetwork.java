package org.ghizlane.model;

import org.ghizlane.state.*;
import java.util.ArrayList;
import java.util.List;
import org.ghizlane.observer.NetworkObserver;

public class NeuralNetwork {
    private final List<Layer> layers = new ArrayList<>();
    private NetworkState state = new ConstructionState();
    private final List<NetworkObserver> observers =
            new ArrayList<>();
    public void addLayer(Layer layer) {
        if (!(state instanceof ConstructionState)) {
            throw new IllegalStateException(
                    "Construction terminee");
        }
        if (!layers.isEmpty()) {
            layer.connectFrom(layers.getLast());
        }
        layers.add(layer);
    }
    public void setState(NetworkState state) {

        this.state = state;

        notifyObservers();
    }
    public String getState() {
        return state.getName();
    }
    public void fit() {
        state.fit(this);
    }
    public void train() {
        state.train(this);
    }

    public double[] predict(double[] input) {
        return state.predict(this, input);
    }

    public double[] forward(double[] input) {

        if (!(state instanceof TrainedState)) {
            throw new IllegalStateException(
                    "Le reseau n'est pas entraine");
        }

        if (layers.isEmpty()) {
            throw new IllegalStateException(
                    "Le reseau est vide");
        }

        double[] output = input;

        for (Layer layer : layers) {
            output = layer.forward(output);
        }

        return output;
    }
    public void subscribe(NetworkObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(NetworkObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {

        for (NetworkObserver observer :
                List.copyOf(observers)) {

            observer.update(state.getName());
        }
    }

    public List<Layer> getLayers() {
        return List.copyOf(layers);
    }
}