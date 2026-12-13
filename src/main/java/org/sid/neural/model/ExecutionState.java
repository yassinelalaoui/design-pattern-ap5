package org.sid.neural.model;

import org.sid.neural.state.NetworkStatus;

public final class ExecutionState implements NetworkState {
    @Override public NetworkStatus status() { return NetworkStatus.EXECUTION; }
    @Override public void fit(NeuralNetwork network) { throw new IllegalStateException("Le réseau est déjà en exécution."); }
    @Override public void train(NeuralNetwork network) {
        network.changeState(new TrainingState());
        network.finishTraining();
    }
    @Override public double[] predict(NeuralNetwork network, double[] input) {
        throw new IllegalStateException("La prédiction est réservée à l’état Trained.");
    }
}
