package org.ghizlane;

import org.ghizlane.activation.*;
import org.ghizlane.adapter.*;
import org.ghizlane.builder.*;
import org.ghizlane.decorator.*;
import org.ghizlane.model.*;
import org.ghizlane.observer.*;
import org.ghizlane.security.SecurityContext;
import org.ghizlane.service.NeuralNetworkService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Profile("demo")
public class Demo implements CommandLineRunner {

    private final NeuralNetworkService service;

    public Demo(NeuralNetworkService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        // =============================
        // Question a : Strategy
        // =============================

        System.out.println("\n=== STRATEGY ===");

        Neuron neuron = new Neuron(2, new Identity());

        System.out.println(
                "Identity : " + neuron.calculate());

        neuron.setActivationFunction(new Sigmoid());

        System.out.println(
                "Sigmoid : " + neuron.calculate());

        // =============================
        // Question b : Adapter
        // =============================

        System.out.println("\n=== ADAPTER ===");

        ActivationFunction adapter =
                new ActivationAdapter(
                        new LegacyActivation());

        neuron.setActivationFunction(adapter);

        System.out.println(
                "Adapter : " + neuron.calculate());

        // =============================
        // Question c : State
        // =============================

        System.out.println("\n=== STATE ===");

        NeuralNetwork network =
                new NeuralNetworkBuilder()
                        .inputLayer(3)
                        .hiddenLayer(5, new Sigmoid())
                        .outputLayer(2, new Sigmoid())
                        .build();

        System.out.println(
                "Etat initial : " + network.getState());

        try {

            network.predict(new double[]{1, 2, 3});

        } catch (IllegalStateException e) {

            System.out.println(e.getMessage());
        }

        // =============================
        // Question d : Observer
        // =============================

        System.out.println("\n=== OBSERVER ===");

        Dashboard dashboard =
                new Dashboard("Dashboard");

        network.subscribe(dashboard);

        network.train();

        System.out.println(
                "Etat final : " + network.getState());

        System.out.println(
                "Prediction : " + Arrays.toString(
                        network.predict(
                                new double[]{1, 2, 3})
                )
        );

        // =============================
        // Question e : Decorator
        // =============================

        System.out.println("\n=== DECORATOR ===");

        Layer layer = new TimingLayer(
                new LoggingLayer(new InputLayer(3)));

        layer.forward(new double[]{1, 2, 3});

        // =============================
        // Questions f et g : AOP
        // =============================

        System.out.println("\n=== AOP ET SECURITY ===");

        try {

            SecurityContext.authenticate("ADMIN");

            service.createNetwork();
            service.train();

            SecurityContext.authenticate("USER");

            double[] result =
                    service.predict(new double[]{1, 2, 3});

            System.out.println(
                    "Prediction USER : "
                            + Arrays.toString(result));

            try {
                service.train();
            } catch (SecurityException e) {
                System.out.println(e.getMessage());
            }

        } finally {

            SecurityContext.logout();
        }

        System.out.println("\n=== FIN DE LA DEMO ===");
    }
}