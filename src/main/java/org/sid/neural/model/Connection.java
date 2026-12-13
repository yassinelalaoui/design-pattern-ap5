package org.sid.neural.model;

import java.util.Objects;

public final class Connection {
    private final Neuron source;
    private final Neuron destination;
    private final double weight;

    public Connection(Neuron source, Neuron destination, double weight) {
        if (Double.isNaN(weight) || weight < 0.0 || weight > 1.0) {
            throw new IllegalArgumentException("Le poids doit être compris entre 0 et 1.");
        }
        this.source = Objects.requireNonNull(source, "source");
        this.destination = Objects.requireNonNull(destination, "destination");
        this.weight = weight;
        destination.addIncoming(this);
    }

    public Neuron getSource() { return source; }
    public Neuron getDestination() { return destination; }
    public double getWeight() { return weight; }
}
