package org.sid.neural;

import org.sid.neural.activation.ActivationFactory;
import org.sid.neural.model.NeuralNetwork;
import org.sid.neural.model.NeuralNetworkBuilder;
import org.sid.neural.observer.Dashboard;
import org.sid.neural.security.SecurityContext;

import java.util.Arrays;

public final class NeuralNetworkApplication {
    private NeuralNetworkApplication() { }

    public static void main(String[] args) {
        String mode = args.length > 0 ? args[0] : "train";
        boolean useFitPath = "fit".equalsIgnoreCase(mode);
        boolean unauthenticated = "unauthenticated".equalsIgnoreCase(mode);
        if (!unauthenticated) {
            SecurityContext.authenticateDemoUser("demo", "glsid", "USER");
        }
        try {
            ActivationFactory activations = new ActivationFactory();
            NeuralNetwork network = new NeuralNetworkBuilder()
                    .inputLayer(3, activations.create(ActivationFactory.Type.IDENTITY))
                    .hiddenLayer(5, activations.create(ActivationFactory.Type.SIGMOID))
                    .outputLayer(2, activations.create(ActivationFactory.Type.SIGMOID))
                    .connectionWeight(0.5)
                    .build();
            network.addObserver(new Dashboard());

            System.out.println("État initial : " + network.getStatus());
            if (useFitPath) {
                network.fit();
                System.out.println("État après fit() : " + network.getStatus());
                showPrediction(network);
            } else {
                showPrediction(network);
            }

            if (unauthenticated) {
                try {
                    network.train();
                } catch (SecurityException exception) {
                    System.out.println("Entraînement refusé : " + exception.getMessage());
                }
                System.out.println("État après la tentative : " + network.getStatus());
            } else {
                network.train();
                System.out.println("État après train() : " + network.getStatus());
                showPrediction(network);
            }
        } finally {
            SecurityContext.clear();
        }
    }

    private static void showPrediction(NeuralNetwork network) {
        try {
            double[] output = network.predict(new double[]{0.2, 0.4, 0.6});
            System.out.println("Prédiction : " + Arrays.toString(output));
        } catch (IllegalStateException exception) {
            System.out.println("Prédiction refusée : " + exception.getMessage());
        } catch (SecurityException exception) {
            System.out.println("Prédiction refusée : " + exception.getMessage());
        }
    }
}
