package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.quantitymeasurement.QuantityMeasurementApp.QuantityLength;
import com.quantitymeasurement.QuantityMeasurementApp.LengthUnit;

public class QuantityMeasurementAppTest {

    private static final double EPSILON = 1e-6;

    // --- Addition Tests (UC6) ---

    @Test
    public void testAddition_SameUnit_FeetPlusFeet_ShouldReturnSumInFeet() {
        QuantityLength feet1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength feet2 = new QuantityLength(2.0, LengthUnit.FEET);
        QuantityLength result = feet1.add(feet2);
        Assertions.assertEquals(new QuantityLength(3.0, LengthUnit.FEET), result);
    }

    @Test
    public void testAddition_SameUnit_InchPlusInch_ShouldReturnSumInInches() {
        QuantityLength inch1 = new QuantityLength(6.0, LengthUnit.INCH);
        QuantityLength inch2 = new QuantityLength(6.0, LengthUnit.INCH);
        QuantityLength result = inch1.add(inch2);
        Assertions.assertEquals(new QuantityLength(12.0, LengthUnit.INCH), result);
    }

    @Test
    public void testAddition_CrossUnit_FeetPlusInches_ShouldReturnSumInFeet() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength result = feet.add(inches);
        Assertions.assertEquals(new QuantityLength(2.0, LengthUnit.FEET), result);
    }

    @Test
    public void testAddition_CrossUnit_InchPlusFeet_ShouldReturnSumInInches() {
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength result = inches.add(feet);
        Assertions.assertEquals(new QuantityLength(24.0, LengthUnit.INCH), result);
    }

    @Test
    public void testAddition_CrossUnit_YardPlusFeet_ShouldReturnSumInYards() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        QuantityLength result = yard.add(feet);
        Assertions.assertEquals(new QuantityLength(2.0, LengthUnit.YARD), result);
    }

    @Test
    public void testAddition_CrossUnit_CentimeterPlusInch_ShouldReturnSumInCentimeters() {
        QuantityLength cm = new QuantityLength(2.54, LengthUnit.CENTIMETER);
        QuantityLength inch = new QuantityLength(1.0, LengthUnit.INCH);
        QuantityLength result = cm.add(inch);
        // 2.54 cm + 1.0 inch = 2.54 cm + 2.5399986... cm = 5.0799986 cm
        Assertions.assertEquals(5.0799986, result.getValue(), EPSILON);
        Assertions.assertEquals(LengthUnit.CENTIMETER, result.getUnit());
    }

    @Test
    public void testAddition_Commutativity_ShouldMaintainMathematicalEquivalence() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        
        QuantityLength res1 = feet.add(inches); 
        QuantityLength res2 = inches.add(feet); 
        
        Assertions.assertTrue(res1.equals(res2));
    }

    @Test
    public void testAddition_WithZero_ShouldReturnOriginalValue() {
        QuantityLength feet = new QuantityLength(5.0, LengthUnit.FEET);
        QuantityLength zeroInches = new QuantityLength(0.0, LengthUnit.INCH);
        QuantityLength result = feet.add(zeroInches);
        Assertions.assertEquals(new QuantityLength(5.0, LengthUnit.FEET), result);
    }

    @Test
    public void testAddition_NegativeValues_ShouldCalculateCorrectly() {
        QuantityLength feet1 = new QuantityLength(5.0, LengthUnit.FEET);
        QuantityLength feet2 = new QuantityLength(-2.0, LengthUnit.FEET);
        QuantityLength result = feet1.add(feet2);
        Assertions.assertEquals(new QuantityLength(3.0, LengthUnit.FEET), result);
    }

    @Test
    public void testAddition_NullOperand_ShouldThrowException() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            feet.add(null);
        });
    }

    @Test
    public void testAddition_LargeValues_ShouldCalculateCorrectly() {
        QuantityLength large1 = new QuantityLength(1e6, LengthUnit.FEET);
        QuantityLength large2 = new QuantityLength(1e6, LengthUnit.FEET);
        QuantityLength result = large1.add(large2);
        Assertions.assertEquals(new QuantityLength(2e6, LengthUnit.FEET), result);
    }

    // --- Backward Compatibility Tests (UC1-UC5) ---
    @Test
    public void testConversion_FeetToInches() {
        double result = QuantityMeasurementApp.convert(1.0, LengthUnit.FEET, LengthUnit.INCH);
        Assertions.assertEquals(12.0, result, EPSILON);
    }

    @Test
    public void testEquality_FeetToInch_EquivalentValue() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        Assertions.assertTrue(feet.equals(inches));
    }
}
