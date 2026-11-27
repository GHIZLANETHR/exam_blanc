package org.ghizlane.model;
public class Connection {
    private final Neuron source;
    private final Neuron destination;
    private double weight;
    public Connection(Neuron source, Neuron destination, double weight) {
        this.source = source;
        this.destination = destination;
        setWeight(weight);
    }
    public Neuron getSource() {
        return source;
    }
    public Neuron getDestination() {
        return destination;
    }
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        if (!Double.isFinite(weight) || weight < 0 || weight > 1) {
            throw new IllegalArgumentException("Le poids doit etre entre 0 et 1");
        }
        this.weight = weight;
    }
}