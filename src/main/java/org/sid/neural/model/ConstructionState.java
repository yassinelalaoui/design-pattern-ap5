package org.sid.neural.model;

import org.sid.neural.state.NetworkStatus;

public final class ConstructionState implements NetworkState {
    @Override public NetworkStatus status() { return NetworkStatus.CONSTRUCTION; }

    @Override
    public void fit(NeuralNetwork network) {
        network.changeState(new ExecutionState());
    }

    @Override
    public void train(NeuralNetwork network) {
        network.changeState(new TrainingState());
        network.finishTraining();
    }

    @Override
    public double[] predict(NeuralNetwork network, double[] input) {
        throw new IllegalStateException("Le réseau doit être entraîné avant predict().");
    }
}
