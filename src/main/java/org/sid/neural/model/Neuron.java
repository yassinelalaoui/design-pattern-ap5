package org.sid.neural.model;

import org.sid.neural.activation.ActivationFunction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Neuron {
    private final int id;
    private final List<Connection> incoming = new ArrayList<>();
    private ActivationFunction activation;
    private double output;

    public Neuron(int id, ActivationFunction activation) {
        this.id = id;
        this.activation = Objects.requireNonNull(activation, "activation");
    }

    void addIncoming(Connection connection) {
        incoming.add(connection);
    }

    public double compute() {
        double sum = 0.0;
        for (Connection connection : incoming) {
            sum += connection.getSource().getOutput() * connection.getWeight();
        }
        output = activation.activate(sum);
        return output;
    }

    public void setInput(double value) { output = value; }
    public double getOutput() { return output; }
    public int getId() { return id; }
    public ActivationFunction getActivation() { return activation; }
    public void setActivation(ActivationFunction activation) {
        this.activation = Objects.requireNonNull(activation, "activation");
    }
    public List<Connection> getIncoming() { return Collections.unmodifiableList(incoming); }
}
