package org.sid.neural.activation;

import java.util.Objects;

public final class ActivationAdapter implements ActivationFunction {
    private final LegacyActivation legacyActivation;

    public ActivationAdapter(LegacyActivation legacyActivation) {
        this.legacyActivation = Objects.requireNonNull(legacyActivation, "legacyActivation");
    }

    @Override
    public double activate(double value) {
        return legacyActivation.calculateOutput(value);
    }
}
