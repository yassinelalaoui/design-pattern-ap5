package org.sid.neural.model;

import org.sid.neural.activation.ActivationFunction;

public final class InputLayer extends Layer {
    public InputLayer(int size, ActivationFunction activation) { super(size, activation); }
    @Override public String getType() { return "Input"; }

    public void setValues(double[] values) {
        if (values.length != size()) {
            throw new IllegalArgumentException("La taille de l’entrée ne correspond pas à la couche d’entrée.");
        }
        for (int i = 0; i < values.length; i++) {
            getNeurons().get(i).setInput(values[i]);
        }
    }
}
