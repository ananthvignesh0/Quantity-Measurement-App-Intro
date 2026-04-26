package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.quantitymeasurement.QuantityMeasurementApp.QuantityLength;
import com.quantitymeasurement.QuantityMeasurementApp.LengthUnit;

public class QuantityMeasurementAppTest {

    // --- Feet & Inch Tests (UC1, UC2, UC3) ---
    @Test
    public void testEquality_FeetToFeet_SameValue_ShouldReturnTrue() {
        QuantityLength feet1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength feet2 = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertTrue(feet1.equals(feet2));
    }

    @Test
    public void testEquality_InchToInch_SameValue_ShouldReturnTrue() {
        QuantityLength inch1 = new QuantityLength(1.0, LengthUnit.INCH);
        QuantityLength inch2 = new QuantityLength(1.0, LengthUnit.INCH);
        Assertions.assertTrue(inch1.equals(inch2));
    }

    @Test
    public void testEquality_FeetToInch_EquivalentValue_ShouldReturnTrue() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        Assertions.assertTrue(feet.equals(inches));
    }

    // --- Yard Tests (UC4) ---
    @Test
    public void testEquality_YardToYard_SameValue_ShouldReturnTrue() {
        QuantityLength yard1 = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength yard2 = new QuantityLength(1.0, LengthUnit.YARD);
        Assertions.assertTrue(yard1.equals(yard2));
    }

    @Test
    public void testEquality_YardToYard_DifferentValue_ShouldReturnFalse() {
        QuantityLength yard1 = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength yard2 = new QuantityLength(2.0, LengthUnit.YARD);
        Assertions.assertFalse(yard1.equals(yard2));
    }

    @Test
    public void testEquality_YardToFeet_EquivalentValue_ShouldReturnTrue() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        Assertions.assertTrue(yard.equals(feet));
    }

    @Test
    public void testEquality_FeetToYard_EquivalentValue_ShouldReturnTrue() {
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARD);
        Assertions.assertTrue(feet.equals(yard));
    }

    @Test
    public void testEquality_YardToInches_EquivalentValue_ShouldReturnTrue() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength inches = new QuantityLength(36.0, LengthUnit.INCH);
        Assertions.assertTrue(yard.equals(inches));
    }

    // --- Centimeter Tests (UC4) ---
    @Test
    public void testEquality_CentimeterToCentimeter_SameValue_ShouldReturnTrue() {
        QuantityLength cm1 = new QuantityLength(1.0, LengthUnit.CENTIMETER);
        QuantityLength cm2 = new QuantityLength(1.0, LengthUnit.CENTIMETER);
        Assertions.assertTrue(cm1.equals(cm2));
    }

    @Test
    public void testEquality_CentimetersToInches_EquivalentValue_ShouldReturnTrue() {
        QuantityLength cm = new QuantityLength(1.0, LengthUnit.CENTIMETER);
        QuantityLength inches = new QuantityLength(0.393701, LengthUnit.INCH);
        Assertions.assertTrue(cm.equals(inches));
    }

    @Test
    public void testEquality_CentimetersToFeet_NonEquivalentValue_ShouldReturnFalse() {
        QuantityLength cm = new QuantityLength(1.0, LengthUnit.CENTIMETER);
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertFalse(cm.equals(feet));
    }

    // --- Transitive & General Property Tests ---
    @Test
    public void testEquality_MultiUnit_TransitiveProperty() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(36.0, LengthUnit.INCH);
        
        Assertions.assertTrue(yard.equals(feet));
        Assertions.assertTrue(feet.equals(inches));
        Assertions.assertTrue(yard.equals(inches));
    }

    @Test
    public void testEquality_NullComparison_ShouldReturnFalse() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertFalse(feet.equals(null));
    }

    @Test
    public void testEquality_SameReference_ShouldReturnTrue() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARD);
        Assertions.assertTrue(yard.equals(yard));
    }
}
