package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.quantitymeasurement.QuantityMeasurementApp.QuantityLength;
import com.quantitymeasurement.QuantityMeasurementApp.QuantityWeight;

public class QuantityMeasurementAppTest {

    private static final double EPSILON = 1e-4;

    // --- Length Tests (Regression) ---

    @Test
    public void testLengthEquality_FeetToInch() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);
        Assertions.assertTrue(feet.equals(inches));
    }

    // --- Weight Unit Enum Tests (UC9) ---

    @Test
    public void testWeightUnitEnum_KilogramConstant() {
        Assertions.assertEquals(1.0, WeightUnit.KILOGRAM.getConversionFactor());
    }

    @Test
    public void testWeightUnitEnum_GramConstant() {
        Assertions.assertEquals(0.001, WeightUnit.GRAM.getConversionFactor(), EPSILON);
    }

    @Test
    public void testWeightUnitEnum_PoundConstant() {
        Assertions.assertEquals(0.453592, WeightUnit.POUND.getConversionFactor(), EPSILON);
    }

    @Test
    public void testConvertToBaseUnit_Weight_GramToKg() {
        Assertions.assertEquals(1.0, WeightUnit.GRAM.convertToBaseUnit(1000.0), EPSILON);
    }

    @Test
    public void testConvertFromBaseUnit_Weight_KgToLb() {
        Assertions.assertEquals(2.20462, WeightUnit.POUND.convertFromBaseUnit(1.0), EPSILON);
    }

    // --- QuantityWeight Tests (UC9) ---

    @Test
    public void testEquality_KilogramToKilogram_SameValue() {
        QuantityWeight kg1 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight kg2 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        Assertions.assertTrue(kg1.equals(kg2));
    }

    @Test
    public void testEquality_KilogramToGram_EquivalentValue() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight g = new QuantityWeight(1000.0, WeightUnit.GRAM);
        Assertions.assertTrue(kg.equals(g));
    }

    @Test
    public void testEquality_KilogramToPound_EquivalentValue() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight lb = new QuantityWeight(2.2046226, WeightUnit.POUND);
        Assertions.assertTrue(kg.equals(lb));
    }

    @Test
    public void testEquality_WeightVsLength_Incompatible_ShouldReturnFalse() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        Assertions.assertFalse(kg.equals(feet));
    }

    @Test
    public void testEquality_NullComparison_Weight() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        Assertions.assertFalse(kg.equals(null));
    }

    @Test
    public void testConversion_KilogramToGram() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight g = kg.convertTo(WeightUnit.GRAM);
        Assertions.assertEquals(1000.0, g.getValue(), EPSILON);
        Assertions.assertEquals(WeightUnit.GRAM, g.getUnit());
    }

    @Test
    public void testConversion_PoundToKilogram() {
        QuantityWeight lb = new QuantityWeight(2.20462, WeightUnit.POUND);
        QuantityWeight kg = lb.convertTo(WeightUnit.KILOGRAM);
        Assertions.assertEquals(1.0, kg.getValue(), EPSILON);
    }

    @Test
    public void testAddition_SameUnit_Weight() {
        QuantityWeight kg1 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight kg2 = new QuantityWeight(2.0, WeightUnit.KILOGRAM);
        QuantityWeight result = kg1.add(kg2);
        Assertions.assertEquals(3.0, result.getValue(), EPSILON);
        Assertions.assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    @Test
    public void testAddition_CrossUnit_Weight_ResultInFirstUnit() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight g = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight result = kg.add(g);
        Assertions.assertEquals(2.0, result.getValue(), EPSILON);
        Assertions.assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Weight() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight g = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight result = kg.add(g, WeightUnit.GRAM);
        Assertions.assertEquals(2000.0, result.getValue(), EPSILON);
        Assertions.assertEquals(WeightUnit.GRAM, result.getUnit());
    }

    @Test
    public void testWeight_NullUnit_ShouldThrowException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new QuantityWeight(1.0, null);
        });
    }

    @Test
    public void testWeight_InvalidValue_ShouldThrowException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new QuantityWeight(Double.NaN, WeightUnit.KILOGRAM);
        });
    }

    @Test
    public void testEquality_TransitiveProperty_Weight() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight g = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight lb = new QuantityWeight(2.2046226, WeightUnit.POUND);
        
        Assertions.assertTrue(kg.equals(g));
        Assertions.assertTrue(g.equals(lb));
        Assertions.assertTrue(kg.equals(lb));
    }
}
