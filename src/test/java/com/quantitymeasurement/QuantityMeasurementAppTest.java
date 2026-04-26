package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.quantitymeasurement.QuantityMeasurementApp.QuantityLength;

public class QuantityMeasurementAppTest {

    private static final double EPSILON = 1e-4;

    // --- LengthUnit Enum Tests (UC8) ---

    @Test
    public void testLengthUnitEnum_FeetConstant() {
        Assertions.assertEquals(1.0, LengthUnit.FEET.getConversionFactor());
    }

    @Test
    public void testLengthUnitEnum_InchesConstant() {
        Assertions.assertEquals(1.0 / 12.0, LengthUnit.INCH.getConversionFactor(), EPSILON);
    }

    @Test
    public void testLengthUnitEnum_YardsConstant() {
        Assertions.assertEquals(3.0, LengthUnit.YARD.getConversionFactor());
    }

    @Test
    public void testConvertToBaseUnit_FeetToFeet_ShouldReturnSameValue() {
        Assertions.assertEquals(5.0, LengthUnit.FEET.convertToBaseUnit(5.0), EPSILON);
    }

    @Test
    public void testConvertToBaseUnit_InchesToFeet_ShouldReturnFeet() {
        Assertions.assertEquals(1.0, LengthUnit.INCH.convertToBaseUnit(12.0), EPSILON);
    }

    @Test
    public void testConvertToBaseUnit_YardsToFeet_ShouldReturnFeet() {
        Assertions.assertEquals(3.0, LengthUnit.YARD.convertToBaseUnit(1.0), EPSILON);
    }

    @Test
    public void testConvertFromBaseUnit_FeetToInches_ShouldReturnInches() {
        Assertions.assertEquals(12.0, LengthUnit.INCH.convertFromBaseUnit(1.0), EPSILON);
    }

    @Test
    public void testConvertFromBaseUnit_FeetToYards_ShouldReturnYards() {
        Assertions.assertEquals(1.0, LengthUnit.YARD.convertFromBaseUnit(3.0), EPSILON);
    }

    // --- Refactored QuantityLength Tests (UC8) ---

    @Test
    public void testQuantityLengthRefactored_Equality() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        Assertions.assertTrue(feet.equals(inches));
    }

    @Test
    public void testQuantityLengthRefactored_ConvertTo() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = feet.convertTo(LengthUnit.INCH);
        Assertions.assertEquals(12.0, inches.getValue(), EPSILON);
        Assertions.assertEquals(LengthUnit.INCH, inches.getUnit());
    }

    @Test
    public void testQuantityLengthRefactored_Add() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength result = feet.add(inches, LengthUnit.FEET);
        Assertions.assertEquals(2.0, result.getValue(), EPSILON);
    }

    @Test
    public void testQuantityLengthRefactored_AddWithTargetUnit() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength result = feet.add(inches, LengthUnit.YARD);
        Assertions.assertEquals(0.666666, result.getValue(), EPSILON);
    }

    // --- Backward Compatibility (UC1-UC7) ---

    @Test
    public void testBackwardCompatibility_UC1EqualityTests() {
        QuantityLength feet1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength feet2 = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertTrue(feet1.equals(feet2));
    }

    @Test
    public void testBackwardCompatibility_UC5ConversionTests() {
        double result = QuantityMeasurementApp.convert(1.0, LengthUnit.FEET, LengthUnit.INCH);
        Assertions.assertEquals(12.0, result, EPSILON);
    }

    @Test
    public void testBackwardCompatibility_UC6AdditionTests() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength result = feet.add(inches);
        Assertions.assertEquals(2.0, result.getValue(), EPSILON);
        Assertions.assertEquals(LengthUnit.FEET, result.getUnit());
    }

    @Test
    public void testQuantityLengthRefactored_NullUnit_ShouldThrowException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new QuantityLength(1.0, null);
        });
    }

    @Test
    public void testQuantityLengthRefactored_InvalidValue_ShouldThrowException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new QuantityLength(Double.NaN, LengthUnit.FEET);
        });
    }
}
