package com.quantitymeasurement;

/**
 * Interface for all measurement units to standardize conversion behavior.
 */
public interface IMeasurable {
    /**
     * Returns the conversion factor relative to the base unit.
     */
    double getConversionFactor();

    /**
     * Converts value to the base unit of this category.
     */
    double convertToBaseUnit(double value);

    /**
     * Converts from the base unit to this unit.
     */
    double convertFromBaseUnit(double baseValue);

    /**
     * Returns the readable unit name.
     */
    String getUnitName();
}
