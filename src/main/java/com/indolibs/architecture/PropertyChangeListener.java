package com.indolibs.architecture;

public interface PropertyChangeListener {
    void onPropertyChanged(String propertyName, Object oldValue, Object newValue);
}