package org.sid.neural.activation;

public final class ActivationFactory {
    public enum Type { SIGMOID, IDENTITY, LEGACY_STEP }

    public ActivationFunction create(Type type) {
        switch (type) {
            case SIGMOID:
                return new SigmoidActivation();
            case IDENTITY:
                return new IdentityActivation();
            case LEGACY_STEP:
                return new ActivationAdapter(new LegacyStepActivation());
            default:
                throw new IllegalArgumentException("Fonction d’activation inconnue : " + type);
        }
    }
}
