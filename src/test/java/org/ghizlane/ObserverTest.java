package org.ghizlane;

import org.ghizlane.model.NeuralNetwork;
import org.ghizlane.observer.Dashboard;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {

    @Test
    void testNotifications() {

        NeuralNetwork network = new NeuralNetwork();

        Dashboard dashboard1 =
                new Dashboard("Dashboard 1");

        Dashboard dashboard2 =
                new Dashboard("Dashboard 2");

        network.subscribe(dashboard1);
        network.subscribe(dashboard2);

        network.train();

        assertEquals(
                List.of("Training", "Trained"),
                dashboard1.getHistory()
        );

        assertEquals(
                2, dashboard2.getNotificationCount());
    }

    @Test
    void testUnsubscribe() {

        NeuralNetwork network = new NeuralNetwork();

        Dashboard dashboard =
                new Dashboard("Dashboard");

        network.subscribe(dashboard);
        network.unsubscribe(dashboard);

        network.train();

        assertEquals(
                0, dashboard.getNotificationCount());
    }
}