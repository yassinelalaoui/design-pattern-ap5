package org.sid.neural.activation;

public final class LegacyStepActivation implements LegacyActivation {
    @Override
    public double calculateOutput(double input) {
        return input >= 0.0 ? 1.0 : 0.0;
    }
}
