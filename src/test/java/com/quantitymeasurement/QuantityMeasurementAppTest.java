package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.quantitymeasurement.QuantityMeasurementApp.QuantityLength;
import com.quantitymeasurement.QuantityMeasurementApp.LengthUnit;

public class QuantityMeasurementAppTest {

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

    @Test
    public void testEquality_InchToFeet_EquivalentValue_ShouldReturnTrue() {
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertTrue(inches.equals(feet));
    }

    @Test
    public void testEquality_FeetToFeet_DifferentValue_ShouldReturnFalse() {
        QuantityLength feet1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength feet2 = new QuantityLength(2.0, LengthUnit.FEET);
        Assertions.assertFalse(feet1.equals(feet2));
    }

    @Test
    public void testEquality_InchToInch_DifferentValue_ShouldReturnFalse() {
        QuantityLength inch1 = new QuantityLength(1.0, LengthUnit.INCH);
        QuantityLength inch2 = new QuantityLength(2.0, LengthUnit.INCH);
        Assertions.assertFalse(inch1.equals(inch2));
    }

    @Test
    public void testEquality_NullComparison_ShouldReturnFalse() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertFalse(feet.equals(null));
    }

    @Test
    public void testEquality_SameReference_ShouldReturnTrue() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertTrue(feet.equals(feet));
    }

    @Test
    public void testEquality_DifferentType_ShouldReturnFalse() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        Object other = new Object();
        Assertions.assertFalse(feet.equals(other));
    }
}
