package com.example.ui;

import java.util.ArrayList;
import java.util.List;

public class Button {
    public List<ButtonListener> buttonListeners = new ArrayList<>();
    private String text;

    public Button(String text) {
        this.text = text;
    }

    public void subscribe(ButtonListener listener) {
        buttonListeners.add(listener);
    }

    public void unsubscribe(ButtonListener listener) {
        buttonListeners.remove(listener);
    }

    public void click() {
        System.out.println(
            String.format("Button \"%s\" pressed", text)
        );
        buttonListeners.stream()
            .forEach(ButtonListener::onClick);
    }

    public void setText(String text) { this.text = text; }
    public String getText() { return text; }
}
