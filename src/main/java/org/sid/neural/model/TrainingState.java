package org.sid.neural.model;

import org.sid.neural.state.NetworkStatus;

public final class TrainingState implements NetworkState {
    @Override public NetworkStatus status() { return NetworkStatus.TRAINING; }
    @Override public void fit(NeuralNetwork network) { throw new IllegalStateException("Entraînement en cours."); }
    @Override public void train(NeuralNetwork network) { throw new IllegalStateException("Entraînement déjà en cours."); }
    @Override public double[] predict(NeuralNetwork network, double[] input) {
        throw new IllegalStateException("La prédiction est indisponible pendant l’entraînement.");
    }
}
