package org.sid.neural.model;

import org.sid.neural.state.NetworkStatus;

public interface NetworkState {
    NetworkStatus status();
    void fit(NeuralNetwork network);
    void train(NeuralNetwork network);
    double[] predict(NeuralNetwork network, double[] input);
}
