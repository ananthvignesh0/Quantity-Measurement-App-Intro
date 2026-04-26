package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.quantitymeasurement.QuantityMeasurementApp.QuantityLength;
import com.quantitymeasurement.QuantityMeasurementApp.LengthUnit;

public class QuantityMeasurementAppTest {

    private static final double EPSILON = 1e-6;

    // --- Conversion Tests (UC5) ---

    @Test
    public void testConversion_FeetToInches_ShouldReturnCorrectValue() {
        double result = QuantityMeasurementApp.convert(1.0, LengthUnit.FEET, LengthUnit.INCH);
        Assertions.assertEquals(12.0, result, EPSILON);
    }

    @Test
    public void testConversion_InchesToFeet_ShouldReturnCorrectValue() {
        double result = QuantityMeasurementApp.convert(24.0, LengthUnit.INCH, LengthUnit.FEET);
        Assertions.assertEquals(2.0, result, EPSILON);
    }

    @Test
    public void testConversion_YardsToInches_ShouldReturnCorrectValue() {
        double result = QuantityMeasurementApp.convert(1.0, LengthUnit.YARD, LengthUnit.INCH);
        Assertions.assertEquals(36.0, result, EPSILON);
    }

    @Test
    public void testConversion_InchesToYards_ShouldReturnCorrectValue() {
        double result = QuantityMeasurementApp.convert(72.0, LengthUnit.INCH, LengthUnit.YARD);
        Assertions.assertEquals(2.0, result, EPSILON);
    }

    @Test
    public void testConversion_CentimetersToInches_ShouldReturnCorrectValue() {
        double result = QuantityMeasurementApp.convert(1.0, LengthUnit.CENTIMETER, LengthUnit.INCH);
        Assertions.assertEquals(0.393701, result, EPSILON);
    }

    @Test
    public void testConversion_FeetToYard_ShouldReturnCorrectValue() {
        double result = QuantityMeasurementApp.convert(6.0, LengthUnit.FEET, LengthUnit.YARD);
        Assertions.assertEquals(2.0, result, EPSILON);
    }

    @Test
    public void testConversion_ZeroValue_ShouldReturnZero() {
        double result = QuantityMeasurementApp.convert(0.0, LengthUnit.FEET, LengthUnit.INCH);
        Assertions.assertEquals(0.0, result, EPSILON);
    }

    @Test
    public void testConversion_NegativeValue_ShouldReturnNegativeConvertedValue() {
        double result = QuantityMeasurementApp.convert(-1.0, LengthUnit.FEET, LengthUnit.INCH);
        Assertions.assertEquals(-12.0, result, EPSILON);
    }

    @Test
    public void testConversion_SameUnit_ShouldReturnSameValue() {
        double result = QuantityMeasurementApp.convert(5.0, LengthUnit.FEET, LengthUnit.FEET);
        Assertions.assertEquals(5.0, result, EPSILON);
    }

    @Test
    public void testConversion_RoundTrip_ShouldPreserveValue() {
        double initialValue = 10.0;
        double toInches = QuantityMeasurementApp.convert(initialValue, LengthUnit.FEET, LengthUnit.INCH);
        double backToFeet = QuantityMeasurementApp.convert(toInches, LengthUnit.INCH, LengthUnit.FEET);
        Assertions.assertEquals(initialValue, backToFeet, EPSILON);
    }

    // --- Validation & Exception Tests (UC5) ---

    @Test
    public void testQuantityLength_NaNValue_ShouldThrowException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new QuantityLength(Double.NaN, LengthUnit.FEET);
        });
    }

    @Test
    public void testQuantityLength_InfiniteValue_ShouldThrowException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new QuantityLength(Double.POSITIVE_INFINITY, LengthUnit.FEET);
        });
    }

    @Test
    public void testQuantityLength_NullUnit_ShouldThrowException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new QuantityLength(1.0, null);
        });
    }

    @Test
    public void testConvertTo_NullTargetUnit_ShouldThrowException() {
        QuantityLength length = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            length.convertTo(null);
        });
    }

    // --- Equality & Consistency Tests ---

    @Test
    public void testEquality_FeetToInch_EquivalentValue_ShouldReturnTrue() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        Assertions.assertTrue(feet.equals(inches));
    }

    @Test
    public void testEquality_CentimetersToInches_EquivalentValue_ShouldReturnTrue() {
        QuantityLength cm = new QuantityLength(1.0, LengthUnit.CENTIMETER);
        QuantityLength inches = new QuantityLength(0.393701, LengthUnit.INCH);
        Assertions.assertTrue(cm.equals(inches));
    }

    @Test
    public void testToString_ShouldReturnFormattedString() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertEquals("1.00 FEET", feet.toString());
    }
}
