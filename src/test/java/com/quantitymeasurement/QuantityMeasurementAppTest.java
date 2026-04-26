package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.quantitymeasurement.QuantityMeasurementApp.QuantityLength;
import com.quantitymeasurement.QuantityMeasurementApp.LengthUnit;

public class QuantityMeasurementAppTest {

    private static final double EPSILON = 1e-4;

    // --- Addition with Explicit Target Unit (UC7) ---

    @Test
    public void testAddition_ExplicitTargetUnit_Feet_ShouldReturnSumInFeet() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength result = feet.add(inches, LengthUnit.FEET);
        Assertions.assertEquals(new QuantityLength(2.0, LengthUnit.FEET), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Inches_ShouldReturnSumInInches() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength result = feet.add(inches, LengthUnit.INCH);
        Assertions.assertEquals(new QuantityLength(24.0, LengthUnit.INCH), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Yards_ShouldReturnSumInYards() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength result = feet.add(inches, LengthUnit.YARD);
        // 2 feet = 2/3 yards = 0.666666... yards
        Assertions.assertEquals(0.666666, result.getValue(), EPSILON);
        Assertions.assertEquals(LengthUnit.YARD, result.getUnit());
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Centimeters_ShouldReturnSumInCentimeters() {
        QuantityLength inch1 = new QuantityLength(1.0, LengthUnit.INCH);
        QuantityLength inch2 = new QuantityLength(1.0, LengthUnit.INCH);
        QuantityLength result = inch1.add(inch2, LengthUnit.CENTIMETER);
        // 2 inches = 2 / 0.393701 = 5.079997... cm
        Assertions.assertEquals(5.079997, result.getValue(), EPSILON);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_SameAsFirstOperand_ShouldWork() {
        QuantityLength yard = new QuantityLength(2.0, LengthUnit.YARD);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        QuantityLength result = yard.add(feet, LengthUnit.YARD);
        Assertions.assertEquals(new QuantityLength(3.0, LengthUnit.YARD), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_SameAsSecondOperand_ShouldWork() {
        QuantityLength yard = new QuantityLength(2.0, LengthUnit.YARD);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        QuantityLength result = yard.add(feet, LengthUnit.FEET);
        Assertions.assertEquals(new QuantityLength(9.0, LengthUnit.FEET), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Commutativity() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        
        QuantityLength res1 = feet.add(inches, LengthUnit.YARD);
        QuantityLength res2 = inches.add(feet, LengthUnit.YARD);
        
        Assertions.assertEquals(res1, res2);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_WithZero() {
        QuantityLength feet = new QuantityLength(5.0, LengthUnit.FEET);
        QuantityLength zeroInches = new QuantityLength(0.0, LengthUnit.INCH);
        QuantityLength result = feet.add(zeroInches, LengthUnit.YARD);
        Assertions.assertEquals(1.666666, result.getValue(), EPSILON);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_NegativeValues() {
        QuantityLength feet1 = new QuantityLength(5.0, LengthUnit.FEET);
        QuantityLength feet2 = new QuantityLength(-2.0, LengthUnit.FEET);
        QuantityLength result = feet1.add(feet2, LengthUnit.INCH);
        Assertions.assertEquals(new QuantityLength(36.0, LengthUnit.INCH), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_NullTargetUnit_ShouldThrowException() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            feet.add(inches, null);
        });
    }

    // --- Backward Compatibility & Equality (UC1-UC6) ---

    @Test
    public void testAddition_ImplicitTargetUnit_ShouldUseFirstOperandUnit() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength result = feet.add(inches); 
        Assertions.assertEquals(new QuantityLength(2.0, LengthUnit.FEET), result);
    }

    @Test
    public void testEquality_FeetToInch_EquivalentValue() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        Assertions.assertTrue(feet.equals(inches));
    }
}
