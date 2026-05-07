package com.quantitymeasurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class QuantityMeasurementAppTest {

    private static final double EPSILON = 1e-4;

    // --- IMeasurable Interface Tests (UC10) ---

    @Test
    public void testIMeasurableInterface_LengthUnitImplementation() {
        IMeasurable feet = LengthUnit.FEET;
        Assertions.assertEquals(1.0, feet.getConversionFactor());
        Assertions.assertEquals("FEET", feet.getUnitName());
        Assertions.assertEquals(1.0, feet.convertToBaseUnit(1.0));
    }

    @Test
    public void testIMeasurableInterface_WeightUnitImplementation() {
        IMeasurable kg = WeightUnit.KILOGRAM;
        Assertions.assertEquals(1.0, kg.getConversionFactor());
        Assertions.assertEquals("KILOGRAM", kg.getUnitName());
        Assertions.assertEquals(1.0, kg.convertToBaseUnit(1.0));
    }

    // --- Length Tests (Regression using Generic Quantity) ---

    @Test
    public void testLengthEquality_FeetToInch() {
        Quantity<LengthUnit> feet = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> inches = new Quantity<>(12.0, LengthUnit.INCH);
        Assertions.assertTrue(feet.equals(inches));
    }

    @Test
    public void testLengthConversion_FeetToYard() {
        Quantity<LengthUnit> feet = new Quantity<>(3.0, LengthUnit.FEET);
        Quantity<LengthUnit> yard = feet.convertTo(LengthUnit.YARD);
        Assertions.assertEquals(1.0, yard.getValue(), EPSILON);
    }

    // --- Weight Unit Enum Tests (Regression) ---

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

    // --- Generic Quantity Weight Tests (UC9 Regression) ---

    @Test
    public void testEquality_KilogramToKilogram_SameValue() {
        Quantity<WeightUnit> kg1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> kg2 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Assertions.assertTrue(kg1.equals(kg2));
    }

    @Test
    public void testEquality_KilogramToGram_EquivalentValue() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> g = new Quantity<>(1000.0, WeightUnit.GRAM);
        Assertions.assertTrue(kg.equals(g));
    }

    @Test
    public void testEquality_KilogramToPound_EquivalentValue() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> lb = new Quantity<>(2.2046226, WeightUnit.POUND);
        Assertions.assertTrue(kg.equals(lb));
    }

    @Test
    public void testCrossCategoryPrevention_LengthVsWeight() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<LengthUnit> feet = new Quantity<>(1.0, LengthUnit.FEET);
        // Using equals(Object) to test runtime check
        Assertions.assertFalse(kg.equals(feet));
    }

    @Test
    public void testEquality_NullComparison() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Assertions.assertFalse(kg.equals(null));
    }

    @Test
    public void testConversion_KilogramToGram() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> g = kg.convertTo(WeightUnit.GRAM);
        Assertions.assertEquals(1000.0, g.getValue(), EPSILON);
        Assertions.assertEquals(WeightUnit.GRAM, g.getUnit());
    }

    @Test
    public void testAddition_SameUnit_Weight() {
        Quantity<WeightUnit> kg1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> kg2 = new Quantity<>(2.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> result = kg1.add(kg2);
        Assertions.assertEquals(3.0, result.getValue(), EPSILON);
        Assertions.assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    @Test
    public void testAddition_CrossUnit_Weight_ResultInFirstUnit() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> g = new Quantity<>(1000.0, WeightUnit.GRAM);
        Quantity<WeightUnit> result = kg.add(g);
        Assertions.assertEquals(2.0, result.getValue(), EPSILON);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Weight() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> g = new Quantity<>(1000.0, WeightUnit.GRAM);
        Quantity<WeightUnit> result = kg.add(g, WeightUnit.GRAM);
        Assertions.assertEquals(2000.0, result.getValue(), EPSILON);
    }

    @Test
    public void testConstructorValidation_NullUnit() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Quantity<>(1.0, null);
        });
    }

    @Test
    public void testConstructorValidation_InvalidValue() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Quantity<>(Double.NaN, WeightUnit.KILOGRAM);
        });
    }

    @Test
    public void testTransitiveEquality_Weight() {
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> g = new Quantity<>(1000.0, WeightUnit.GRAM);
        Quantity<WeightUnit> lb = new Quantity<>(2.2046226, WeightUnit.POUND);
        
        Assertions.assertTrue(kg.equals(g));
        Assertions.assertTrue(g.equals(lb));
        Assertions.assertTrue(kg.equals(lb));
    }

    @Test
    public void testHashCode_Consistency() {
        Quantity<LengthUnit> feet = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> inch = new Quantity<>(12.0, LengthUnit.INCH);
        Assertions.assertEquals(feet.hashCode(), inch.hashCode());
    }

    @Test
    public void testScalability_NewCategorySimulation() {
        // Simple mock of a Volume category to verify UC10 logic worked before UC11
        enum VolumeUnitMock implements IMeasurable {
            LITER(1.0), GALLON(3.78541);
            private final double factor;
            VolumeUnitMock(double factor) { this.factor = factor; }
            @Override public double getConversionFactor() { return factor; }
            @Override public double convertToBaseUnit(double v) { return v * factor; }
            @Override public double convertFromBaseUnit(double bv) { return bv / factor; }
            @Override public String getUnitName() { return name(); }
        }

        Quantity<VolumeUnitMock> liter = new Quantity<>(3.78541, VolumeUnitMock.LITER);
        Quantity<VolumeUnitMock> gallon = new Quantity<>(1.0, VolumeUnitMock.GALLON);
        Assertions.assertTrue(liter.equals(gallon));
    }

    // --- Volume Unit Enum Tests (UC11) ---

    @Test
    public void testVolumeUnitEnum_LitreConstant() {
        Assertions.assertEquals(1.0, VolumeUnit.LITRE.getConversionFactor());
        Assertions.assertEquals("LITRE", VolumeUnit.LITRE.getUnitName());
    }

    @Test
    public void testVolumeUnitEnum_MillilitreConstant() {
        Assertions.assertEquals(0.001, VolumeUnit.MILLILITRE.getConversionFactor(), EPSILON);
    }

    @Test
    public void testVolumeUnitEnum_GallonConstant() {
        Assertions.assertEquals(3.78541, VolumeUnit.GALLON.getConversionFactor(), EPSILON);
    }

    // --- Volume Equality Tests ---

    @Test
    public void testEquality_LitreToLitre_SameValue() {
        Assertions.assertTrue(new Quantity<>(1.0, VolumeUnit.LITRE).equals(new Quantity<>(1.0, VolumeUnit.LITRE)));
    }

    @Test
    public void testEquality_LitreToLitre_DifferentValue() {
        Assertions.assertFalse(new Quantity<>(1.0, VolumeUnit.LITRE).equals(new Quantity<>(2.0, VolumeUnit.LITRE)));
    }

    @Test
    public void testEquality_LitreToMillilitre_EquivalentValue() {
        Assertions.assertTrue(new Quantity<>(1.0, VolumeUnit.LITRE).equals(new Quantity<>(1000.0, VolumeUnit.MILLILITRE)));
    }

    @Test
    public void testEquality_MillilitreToLitre_EquivalentValue() {
        Assertions.assertTrue(new Quantity<>(1000.0, VolumeUnit.MILLILITRE).equals(new Quantity<>(1.0, VolumeUnit.LITRE)));
    }

    @Test
    public void testEquality_LitreToGallon_EquivalentValue() {
        Assertions.assertTrue(new Quantity<>(1.0, VolumeUnit.LITRE).equals(new Quantity<>(1.0 / 3.78541, VolumeUnit.GALLON)));
    }

    @Test
    public void testEquality_GallonToLitre_EquivalentValue() {
        Assertions.assertTrue(new Quantity<>(1.0, VolumeUnit.GALLON).equals(new Quantity<>(3.78541, VolumeUnit.LITRE)));
    }

    @Test
    public void testEquality_VolumeVsLength_Incompatible() {
        Assertions.assertFalse(new Quantity<>(1.0, VolumeUnit.LITRE).equals(new Quantity<>(1.0, LengthUnit.FEET)));
    }

    @Test
    public void testEquality_VolumeVsWeight_Incompatible() {
        Assertions.assertFalse(new Quantity<>(1.0, VolumeUnit.LITRE).equals(new Quantity<>(1.0, WeightUnit.KILOGRAM)));
    }

    // --- Volume Conversion Tests ---

    @Test
    public void testConversion_LitreToMillilitre() {
        Quantity<VolumeUnit> result = new Quantity<>(1.0, VolumeUnit.LITRE).convertTo(VolumeUnit.MILLILITRE);
        Assertions.assertEquals(1000.0, result.getValue(), EPSILON);
        Assertions.assertEquals(VolumeUnit.MILLILITRE, result.getUnit());
    }

    @Test
    public void testConversion_MillilitreToLitre() {
        Quantity<VolumeUnit> result = new Quantity<>(1000.0, VolumeUnit.MILLILITRE).convertTo(VolumeUnit.LITRE);
        Assertions.assertEquals(1.0, result.getValue(), EPSILON);
    }

    @Test
    public void testConversion_GallonToLitre() {
        Quantity<VolumeUnit> result = new Quantity<>(1.0, VolumeUnit.GALLON).convertTo(VolumeUnit.LITRE);
        Assertions.assertEquals(3.785, result.getValue(), 0.001); // 3.785 due to rounding in generic convertTo
    }

    // --- Volume Addition Tests ---

    @Test
    public void testAddition_SameUnit_LitrePlusLitre() {
        Quantity<VolumeUnit> result = new Quantity<>(1.0, VolumeUnit.LITRE).add(new Quantity<>(2.0, VolumeUnit.LITRE));
        Assertions.assertEquals(3.0, result.getValue(), EPSILON);
    }

    @Test
    public void testAddition_CrossUnit_LitrePlusMillilitre() {
        Quantity<VolumeUnit> result = new Quantity<>(1.0, VolumeUnit.LITRE).add(new Quantity<>(1000.0, VolumeUnit.MILLILITRE));
        Assertions.assertEquals(2.0, result.getValue(), EPSILON);
        Assertions.assertEquals(VolumeUnit.LITRE, result.getUnit());
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Litre() {
        Quantity<VolumeUnit> result = new Quantity<>(1.0, VolumeUnit.LITRE).add(new Quantity<>(1000.0, VolumeUnit.MILLILITRE), VolumeUnit.LITRE);
        Assertions.assertEquals(2.0, result.getValue(), EPSILON);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Gallon() {
        Quantity<VolumeUnit> result = new Quantity<>(3.78541, VolumeUnit.LITRE).add(new Quantity<>(3.78541, VolumeUnit.LITRE), VolumeUnit.GALLON);
        Assertions.assertEquals(2.0, result.getValue(), 0.001);
    // --- UC12: Subtraction Tests ---

    @Test
    public void testSubtraction_SameUnit_FeetMinusFeet() {
        Quantity<LengthUnit> result = new Quantity<>(10.0, LengthUnit.FEET).subtract(new Quantity<>(5.0, LengthUnit.FEET));
        Assertions.assertEquals(5.0, result.getValue(), EPSILON);
    }

    @Test
    public void testSubtraction_SameUnit_LitreMinusLitre() {
        Quantity<VolumeUnit> result = new Quantity<>(10.0, VolumeUnit.LITRE).subtract(new Quantity<>(3.0, VolumeUnit.LITRE));
        Assertions.assertEquals(7.0, result.getValue(), EPSILON);
    }

    @Test
    public void testSubtraction_CrossUnit_FeetMinusInches() {
        Quantity<LengthUnit> result = new Quantity<>(10.0, LengthUnit.FEET).subtract(new Quantity<>(6.0, LengthUnit.INCH));
        Assertions.assertEquals(9.5, result.getValue(), EPSILON);
    }

    @Test
    public void testSubtraction_ExplicitTargetUnit_Inches() {
        Quantity<LengthUnit> result = new Quantity<>(10.0, LengthUnit.FEET).subtract(new Quantity<>(6.0, LengthUnit.INCH), LengthUnit.INCH);
        Assertions.assertEquals(114.0, result.getValue(), EPSILON);
    }

    @Test
    public void testSubtraction_ResultingInNegative() {
        Quantity<LengthUnit> result = new Quantity<>(5.0, LengthUnit.FEET).subtract(new Quantity<>(10.0, LengthUnit.FEET));
        Assertions.assertEquals(-5.0, result.getValue(), EPSILON);
    }

    @Test
    public void testSubtraction_ResultingInZero() {
        Quantity<LengthUnit> result = new Quantity<>(10.0, LengthUnit.FEET).subtract(new Quantity<>(120.0, LengthUnit.INCH));
        Assertions.assertEquals(0.0, result.getValue(), EPSILON);
    }

    @Test
    public void testSubtraction_NullOperand() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Quantity<>(10.0, LengthUnit.FEET).subtract(null);
        });
    }

    @Test
    public void testSubtraction_CrossCategory() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            // Using raw type cast to force compilation of invalid type for runtime check
            new Quantity<>(10.0, LengthUnit.FEET).subtract((Quantity) new Quantity<>(5.0, WeightUnit.KILOGRAM));
        });
    }

    // --- UC12: Division Tests ---

    @Test
    public void testDivision_SameUnit_FeetDividedByFeet() {
        double result = new Quantity<>(10.0, LengthUnit.FEET).divide(new Quantity<>(2.0, LengthUnit.FEET));
        Assertions.assertEquals(5.0, result, EPSILON);
    }

    @Test
    public void testDivision_CrossUnit_FeetDividedByInches() {
        double result = new Quantity<>(24.0, LengthUnit.INCH).divide(new Quantity<>(2.0, LengthUnit.FEET));
        Assertions.assertEquals(1.0, result, EPSILON);
    }

    @Test
    public void testDivision_RatioLessThanOne() {
        double result = new Quantity<>(5.0, LengthUnit.FEET).divide(new Quantity<>(10.0, LengthUnit.FEET));
        Assertions.assertEquals(0.5, result, EPSILON);
    }

    @Test
    public void testDivision_ByZero() {
        Assertions.assertThrows(ArithmeticException.class, () -> {
            new Quantity<>(10.0, LengthUnit.FEET).divide(new Quantity<>(0.0, LengthUnit.FEET));
        });
    }

    @Test
    public void testDivision_CrossCategory() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Quantity<>(10.0, LengthUnit.FEET).divide((Quantity) new Quantity<>(5.0, WeightUnit.KILOGRAM));
        });
    }

    @Test
    public void testDivision_NullOperand() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Quantity<>(10.0, LengthUnit.FEET).divide(null);
        });
    // --- UC13: Refactoring Tests ---

    @Test
    public void testValidation_NullOperand_ConsistentAcrossOperations() {
        Quantity<LengthUnit> q = new Quantity<>(10.0, LengthUnit.FEET);
        Assertions.assertThrows(IllegalArgumentException.class, () -> q.add(null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> q.subtract(null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> q.divide(null));
    }

    @Test
    public void testValidation_CrossCategory_ConsistentAcrossOperations() {
        Quantity<LengthUnit> length = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<WeightUnit> weight = new Quantity<>(5.0, WeightUnit.KILOGRAM);
        // Using raw type cast to force compilation of invalid type for runtime check
        Assertions.assertThrows(IllegalArgumentException.class, () -> length.add((Quantity) weight));
        Assertions.assertThrows(IllegalArgumentException.class, () -> length.subtract((Quantity) weight));
        Assertions.assertThrows(IllegalArgumentException.class, () -> length.divide((Quantity) weight));
    }

    @Test
    public void testValidation_FiniteValue_ConsistentAcrossOperations() {
        Quantity<LengthUnit> qValid = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> qNaN = new Quantity<>(Double.NaN, LengthUnit.FEET);
        Quantity<LengthUnit> qInf = new Quantity<>(Double.POSITIVE_INFINITY, LengthUnit.FEET);

        Assertions.assertThrows(IllegalArgumentException.class, () -> qValid.add(qNaN));
        Assertions.assertThrows(IllegalArgumentException.class, () -> qValid.subtract(qNaN));
        Assertions.assertThrows(IllegalArgumentException.class, () -> qValid.divide(qNaN));

        Assertions.assertThrows(IllegalArgumentException.class, () -> qValid.add(qInf));
        Assertions.assertThrows(IllegalArgumentException.class, () -> qValid.subtract(qInf));
        Assertions.assertThrows(IllegalArgumentException.class, () -> qValid.divide(qInf));
    }

    @Test
    public void testValidation_NullTargetUnit_AddSubtractReject() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, LengthUnit.FEET);
        Assertions.assertThrows(IllegalArgumentException.class, () -> q1.add(q2, null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> q1.subtract(q2, null));
    }
}
