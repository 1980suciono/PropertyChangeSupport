package com.indolibs.architecture;

import java.util.ArrayList;
import java.util.List;

public class PropertyChangeSupport {
    private final List<PropertyChangeListener> listeners = new ArrayList<>();

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        listeners.add(listener);
    }

    public void removeListener(PropertyChangeListener listener) {
        listeners.remove(listener);
    }

    public void fireChange(String propertyName, Object oldValue, Object newValue) {
        for (PropertyChangeListener listener : listeners) {
            listener.onPropertyChanged(propertyName, oldValue, newValue);
        }
    }
}