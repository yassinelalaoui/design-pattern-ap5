package org.sid.neural.model;

import org.sid.neural.activation.ActivationFunction;

public final class HiddenLayer extends Layer {
    public HiddenLayer(int size, ActivationFunction activation) { super(size, activation); }
    @Override public String getType() { return "Hidden"; }
}
