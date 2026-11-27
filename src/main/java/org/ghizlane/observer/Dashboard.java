package org.ghizlane.observer;

import java.util.ArrayList;
import java.util.List;

public class Dashboard implements NetworkObserver {
    private final String name;
    private final List<String> history =
            new ArrayList<>();
    public Dashboard(String name) {
        this.name = name;
    }
    @Override
    public void update(String state) {
        history.add(state);
        System.out.println(
                name + " : Nouvel etat = " + state);
    }
    public List<String> getHistory() {
        return List.copyOf(history);
    }
    public int getNotificationCount() {
        return history.size();
    }
}