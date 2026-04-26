package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class QuantityMeasurementAppTest {

    @Test
    public void testEquality_SameValue_ShouldReturnTrue() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(1.0);
        Assertions.assertTrue(feet1.equals(feet2));
    }

    @Test
    public void testEquality_DifferentValue_ShouldReturnFalse() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(2.0);
        Assertions.assertFalse(feet1.equals(feet2));
    }

    @Test
    public void testEquality_NullComparison_ShouldReturnFalse() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        Assertions.assertFalse(feet1.equals(null));
    }

    @Test
    public void testEquality_SameReference_ShouldReturnTrue() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        Assertions.assertTrue(feet1.equals(feet1));
    }

    @Test
    public void testEquality_NonNumericInput_ShouldReturnFalse() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        Object nonNumeric = new Object();
        Assertions.assertFalse(feet1.equals(nonNumeric));
    }
}
