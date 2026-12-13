package org.sid.neural.model;

import org.sid.neural.state.NetworkStatus;

public final class TrainedState implements NetworkState {
    @Override public NetworkStatus status() { return NetworkStatus.TRAINED; }
    @Override public void fit(NeuralNetwork network) { throw new IllegalStateException("Le réseau est déjà entraîné."); }
    @Override public void train(NeuralNetwork network) {
        network.changeState(new TrainingState());
        network.finishTraining();
    }
    @Override public double[] predict(NeuralNetwork network, double[] input) {
        return network.forward(input);
    }
}
