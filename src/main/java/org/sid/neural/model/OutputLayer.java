package org.sid.neural.model;

import org.sid.neural.activation.ActivationFunction;

public final class OutputLayer extends Layer {
    public OutputLayer(int size, ActivationFunction activation) { super(size, activation); }
    @Override public String getType() { return "Output"; }
}
