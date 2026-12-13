package org.sid.neural.model;

import org.sid.neural.activation.ActivationFunction;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class NeuralNetworkBuilder {
    private final List<Layer> layers = new ArrayList<>();
    private double connectionWeight = 0.5;

    public NeuralNetworkBuilder inputLayer(int size, ActivationFunction activation) {
        ensureEmpty();
        layers.add(new InputLayer(size, activation));
        return this;
    }

    public NeuralNetworkBuilder hiddenLayer(int size, ActivationFunction activation) {
        ensureCanAddLayer();
        layers.add(new HiddenLayer(size, activation));
        return this;
    }

    public NeuralNetworkBuilder outputLayer(int size, ActivationFunction activation) {
        ensureCanAddLayer();
        if (!layers.isEmpty() && layers.get(layers.size() - 1) instanceof OutputLayer) {
            throw new IllegalStateException("La couche de sortie est déjà définie.");
        }
        layers.add(new OutputLayer(size, activation));
        return this;
    }

    public NeuralNetworkBuilder connectionWeight(double weight) {
        if (Double.isNaN(weight) || weight < 0.0 || weight > 1.0) {
            throw new IllegalArgumentException("Le poids doit être compris entre 0 et 1.");
        }
        connectionWeight = weight;
        return this;
    }

    public NeuralNetwork build() {
        if (layers.size() < 2 || !(layers.get(0) instanceof InputLayer)
                || !(layers.get(layers.size() - 1) instanceof OutputLayer)) {
            throw new IllegalStateException("Le réseau exige au minimum des couches d’entrée et de sortie.");
        }
        for (int i = 1; i < layers.size(); i++) {
            Layer previous = layers.get(i - 1);
            Layer current = layers.get(i);
            for (Neuron source : previous.getNeurons()) {
                for (Neuron destination : current.getNeurons()) {
                    new Connection(source, destination, connectionWeight);
                }
            }
        }
        return new NeuralNetwork(layers);
    }

    private void ensureEmpty() {
        if (!layers.isEmpty()) {
            throw new IllegalStateException("La couche d’entrée doit être ajoutée en premier.");
        }
    }

    private void ensureCanAddLayer() {
        if (layers.isEmpty() || layers.get(layers.size() - 1) instanceof OutputLayer) {
            throw new IllegalStateException("Ajoutez d’abord une couche d’entrée; la sortie doit rester la dernière.");
        }
    }
}
