package org.ghizlane.factory;

import org.ghizlane.activation.ActivationFunction;
import org.ghizlane.model.*;

public class LayerFactory {
    public static Layer createLayer(
            String type,
            int size,
            ActivationFunction function) {

        return switch (type.toUpperCase()) {

            case "INPUT" ->
                    new InputLayer(size);

            case "HIDDEN" ->
                    new HiddenLayer(size, function);

            case "OUTPUT" ->
                    new OutputLayer(size, function);

            default ->
                    throw new IllegalArgumentException(
                            "Type de couche inconnu : "
                                    + type);
        };
    }
}