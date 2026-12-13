package org.sid.neural.model;

import org.sid.neural.activation.ActivationFunction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Layer {
    private final List<Neuron> neurons = new ArrayList<>();

    protected Layer(int neuronCount, ActivationFunction activation) {
        if (neuronCount <= 0) {
            throw new IllegalArgumentException("Une couche doit contenir au moins un neurone.");
        }
        for (int i = 0; i < neuronCount; i++) {
            neurons.add(new Neuron(i, activation));
        }
    }

    public abstract String getType();
    public List<Neuron> getNeurons() { return Collections.unmodifiableList(neurons); }
    public int size() { return neurons.size(); }
}
