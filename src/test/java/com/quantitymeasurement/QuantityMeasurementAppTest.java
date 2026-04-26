package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class QuantityMeasurementAppTest {

    // Feet Tests
    @Test
    public void testFeetEquality_SameValue_ShouldReturnTrue() {
        Assertions.assertTrue(QuantityMeasurementApp.compareFeet(1.0, 1.0));
    }

    @Test
    public void testFeetEquality_DifferentValue_ShouldReturnFalse() {
        Assertions.assertFalse(QuantityMeasurementApp.compareFeet(1.0, 2.0));
    }

    @Test
    public void testFeetEquality_NullComparison_ShouldReturnFalse() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        Assertions.assertFalse(feet1.equals(null));
    }

    // Inches Tests
    @Test
    public void testInchesEquality_SameValue_ShouldReturnTrue() {
        Assertions.assertTrue(QuantityMeasurementApp.compareInches(1.0, 1.0));
    }

    @Test
    public void testInchesEquality_DifferentValue_ShouldReturnFalse() {
        Assertions.assertFalse(QuantityMeasurementApp.compareInches(1.0, 2.0));
    }

    @Test
    public void testInchesEquality_NullComparison_ShouldReturnFalse() {
        QuantityMeasurementApp.Inches inches1 = new QuantityMeasurementApp.Inches(1.0);
        Assertions.assertFalse(inches1.equals(null));
    }

    @Test
    public void testInchesEquality_SameReference_ShouldReturnTrue() {
        QuantityMeasurementApp.Inches inches1 = new QuantityMeasurementApp.Inches(1.0);
        Assertions.assertTrue(inches1.equals(inches1));
    }

    @Test
    public void testInchesEquality_NonNumericInput_ShouldReturnFalse() {
        QuantityMeasurementApp.Inches inches1 = new QuantityMeasurementApp.Inches(1.0);
        Object nonNumeric = new Object();
        Assertions.assertFalse(inches1.equals(nonNumeric));
    }
}
