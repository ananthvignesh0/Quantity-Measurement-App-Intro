package com.quantitymeasurement;

/**
 * The QuantityMeasurementApp class provides APIs for length and weight comparisons,
 * unit conversions, and arithmetic operations across different categories using a generic architecture.
 */
public class QuantityMeasurementApp {

    /**
     * Demonstrates equality between two quantities of the same category.
     */
    public static <U extends IMeasurable> boolean demonstrateEquality(Quantity<U> q1, Quantity<U> q2) {
        boolean isEqual = q1.equals(q2);
        System.out.println(String.format("Comparing %s and %s: %b", q1, q2, isEqual));
        return isEqual;
    }

    /**
     * Demonstrates conversion of a quantity to a target unit.
     */
    public static <U extends IMeasurable> Quantity<U> demonstrateConversion(Quantity<U> quantity, U targetUnit) {
        Quantity<U> converted = quantity.convertTo(targetUnit);
        System.out.println(String.format("Converted %s to %s: %s", quantity, targetUnit.getUnitName(), converted));
        return converted;
    }

    /**
     * Demonstrates addition of two quantities in a target unit.
     */
    public static <U extends IMeasurable> Quantity<U> demonstrateAddition(Quantity<U> q1, Quantity<U> q2, U targetUnit) {
        Quantity<U> sum = q1.add(q2, targetUnit);
        System.out.println(String.format("Added %s + %s in %s: %s", q1, q2, targetUnit.getUnitName(), sum));
        return sum;
    }

    /**
     * Demonstrates subtraction of two quantities in a target unit.
     */
    public static <U extends IMeasurable> Quantity<U> demonstrateSubtraction(Quantity<U> q1, Quantity<U> q2, U targetUnit) {
        Quantity<U> diff = q1.subtract(q2, targetUnit);
        System.out.println(String.format("Subtracted %s - %s in %s: %s", q1, q2, targetUnit.getUnitName(), diff));
        return diff;
    }

    /**
     * Demonstrates division of two quantities.
     */
    public static <U extends IMeasurable> double demonstrateDivision(Quantity<U> q1, Quantity<U> q2) {
        double ratio = q1.divide(q2);
        System.out.println(String.format("Divided %s / %s: %.3f", q1, q2, ratio));
        return ratio;
    }

    public static void main(String[] args) {
        System.out.println("--- UC10: Generic Quantity Measurement App (Multi-Category Support) ---");
        
        // Length Demonstrations
        System.out.println("\n[Length Operations]");
        Quantity<LengthUnit> feet1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> inch12 = new Quantity<>(12.0, LengthUnit.INCH);
        demonstrateEquality(feet1, inch12);
        demonstrateConversion(feet1, LengthUnit.INCH);
        demonstrateAddition(feet1, inch12, LengthUnit.FEET);

        // Weight Demonstrations
        System.out.println("\n[Weight Operations]");
        Quantity<WeightUnit> kg1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> gram1000 = new Quantity<>(1000.0, WeightUnit.GRAM);
        demonstrateEquality(kg1, gram1000);
        demonstrateConversion(kg1, WeightUnit.GRAM);
        
        Quantity<WeightUnit> pound1 = new Quantity<>(1.0, WeightUnit.POUND);
        demonstrateConversion(pound1, WeightUnit.GRAM);
        demonstrateAddition(kg1, gram1000, WeightUnit.KILOGRAM);

        // Volume Demonstrations
        System.out.println("\n[Volume Operations]");
        Quantity<VolumeUnit> litre1 = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> ml1000 = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
        demonstrateEquality(litre1, ml1000);
        demonstrateConversion(litre1, VolumeUnit.MILLILITRE);
        
        Quantity<VolumeUnit> gallon1 = new Quantity<>(1.0, VolumeUnit.GALLON);
        demonstrateConversion(gallon1, VolumeUnit.LITRE);
        demonstrateAddition(litre1, gallon1, VolumeUnit.LITRE);

        // Cross-Category Prevention
        System.out.println("\n[Cross-Category Prevention]");
        Quantity<LengthUnit> len = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<WeightUnit> wgt = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        
        // Note: Compiler prevents demonstrateEquality(len, wgt) due to type mismatch
        // But the generic equals(Object) handles it at runtime if needed
        System.out.println("Runtime check: 1 FT equals 1 KG? " + len.equals(wgt));

        // Subtraction Demonstrations
        System.out.println("\n[Subtraction Operations]");
        Quantity<LengthUnit> feet10 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> inch6 = new Quantity<>(6.0, LengthUnit.INCH);
        demonstrateSubtraction(feet10, inch6, LengthUnit.FEET);
        
        Quantity<VolumeUnit> litre5 = new Quantity<>(5.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> ml500 = new Quantity<>(500.0, VolumeUnit.MILLILITRE);
        demonstrateSubtraction(litre5, ml500, VolumeUnit.LITRE);

        // Division Demonstrations
        System.out.println("\n[Division Operations]");
        Quantity<WeightUnit> kg10 = new Quantity<>(10.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> kg5 = new Quantity<>(5.0, WeightUnit.KILOGRAM);
        demonstrateDivision(kg10, kg5);
        
        Quantity<LengthUnit> inch24 = new Quantity<>(24.0, LengthUnit.INCH);
        Quantity<LengthUnit> feet2 = new Quantity<>(2.0, LengthUnit.FEET);
        demonstrateDivision(inch24, feet2);
    }
}
