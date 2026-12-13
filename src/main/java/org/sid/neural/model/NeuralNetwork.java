package org.sid.neural.model;

import org.sid.neural.observer.NetworkObserver;
import org.sid.neural.security.RequireRole;
import org.sid.neural.state.NetworkStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class NeuralNetwork {
    private final List<Layer> layers;
    private final List<NetworkObserver> observers = new ArrayList<>();
    private NetworkState state = new ConstructionState();

    NeuralNetwork(List<Layer> layers) {
        this.layers = Collections.unmodifiableList(new ArrayList<>(layers));
    }

    public NetworkStatus getStatus() { return state.status(); }

    public List<Layer> getLayers() { return layers; }

    public void addObserver(NetworkObserver observer) {
        observers.add(Objects.requireNonNull(observer, "observer"));
    }

    public void removeObserver(NetworkObserver observer) {
        observers.remove(observer);
    }

    @RequireRole("USER")
    public void fit() { state.fit(this); }

    @RequireRole("USER")
    public void train() { state.train(this); }

    @RequireRole("USER")
    public double[] predict(double[] input) { return state.predict(this, input); }

    public void changeState(NetworkState next) {
        NetworkStatus previousStatus = state.status();
        state = Objects.requireNonNull(next, "next");
        NetworkStatus currentStatus = state.status();
        if (previousStatus != currentStatus) {
            for (NetworkObserver observer : new ArrayList<>(observers)) {
                observer.onStateChanged(previousStatus, currentStatus);
            }
        }
    }

    public void finishTraining() {
        if (!(state instanceof TrainingState)) {
            throw new IllegalStateException("La transition finale exige l’état Training.");
        }
        changeState(new TrainedState());
    }

    double[] forward(double[] input) {
        if (layers.size() < 2 || !(layers.get(0) instanceof InputLayer)) {
            throw new IllegalStateException("La topologie du réseau est incomplète.");
        }
        ((InputLayer) layers.get(0)).setValues(input);
        for (int layerIndex = 1; layerIndex < layers.size(); layerIndex++) {
            for (Neuron neuron : layers.get(layerIndex).getNeurons()) {
                neuron.compute();
            }
        }
        Layer output = layers.get(layers.size() - 1);
        double[] result = new double[output.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = output.getNeurons().get(i).getOutput();
        }
        return result;
    }
}
