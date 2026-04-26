package com.quantitymeasurement;

import java.util.Objects;

/**
 * The QuantityMeasurementApp class provides APIs for quantity comparisons
 * and unit conversions between various length units.
 */
public class QuantityMeasurementApp {

    /**
     * Enum defining length units and their conversion factors relative to INCH.
     */
    public enum LengthUnit {
        FEET(12.0),
        INCH(1.0),
        YARD(36.0),
        CENTIMETER(0.393701);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double convertToBase(double value) {
            return value * conversionFactor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    /**
     * Value object representing a length measurement.
     */
    public static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Value must be a finite number");
            }
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        /**
         * Instance method for converting to another unit.
         * Returns a new instance due to immutability.
         */
        public QuantityLength convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double convertedValue = (this.value * this.unit.getConversionFactor()) / targetUnit.getConversionFactor();
            return new QuantityLength(convertedValue, targetUnit);
        }

        public double getValue() {
            return value;
        }

        public LengthUnit getUnit() {
            return unit;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            QuantityLength that = (QuantityLength) obj;
            
            // Normalize and compare with precision handling
            double v1 = this.unit.convertToBase(this.value);
            double v2 = that.unit.convertToBase(that.value);
            
            // Using epsilon check or rounding for floating point equality
            return Math.abs(v1 - v2) < 1e-6;
        }

        @Override
        public int hashCode() {
            return Objects.hash(Math.round(unit.convertToBase(value) * 1000000.0) / 1000000.0);
        }

        @Override
        public String toString() {
            return String.format("%.2f %s", value, unit);
        }
    }

    /**
     * Static method for direct conversion between units.
     */
    public static double convert(double value, LengthUnit source, LengthUnit target) {
        return new QuantityLength(value, source).convertTo(target).getValue();
    }

    // Method Overloading for demonstration purposes

    public static void demonstrateLengthConversion(double value, LengthUnit from, LengthUnit to) {
        double result = convert(value, from, to);
        System.out.printf("Input: convert(%.1f, %s, %s) -> Output: %.4f\n", value, from, to, result);
    }

    public static void demonstrateLengthConversion(QuantityLength length, LengthUnit to) {
        QuantityLength result = length.convertTo(to);
        System.out.printf("Input: %s to %s -> Output: %s\n", length, to, result);
    }

    public static void demonstrateLengthEquality(QuantityLength l1, QuantityLength l2) {
        boolean isEqual = l1.equals(l2);
        System.out.printf("Comparing %s and %s: Equal (%b)\n", l1, l2, isEqual);
    }

    public static void demonstrateLengthComparison(double v1, LengthUnit u1, double v2, LengthUnit u2) {
        QuantityLength l1 = new QuantityLength(v1, u1);
        QuantityLength l2 = new QuantityLength(v2, u2);
        demonstrateLengthEquality(l1, l2);
    }

    public static void main(String[] args) {
        System.out.println("--- UC5: Unit-to-Unit Conversion ---");
        demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCH);
        demonstrateLengthConversion(3.0, LengthUnit.YARD, LengthUnit.FEET);
        demonstrateLengthConversion(36.0, LengthUnit.INCH, LengthUnit.YARD);
        demonstrateLengthConversion(1.0, LengthUnit.CENTIMETER, LengthUnit.INCH);
        demonstrateLengthConversion(0.0, LengthUnit.FEET, LengthUnit.INCH);

        System.out.println("\n--- Equality & Comparison ---");
        demonstrateLengthComparison(1.0, LengthUnit.FEET, 12.0, LengthUnit.INCH);
        demonstrateLengthComparison(1.0, LengthUnit.YARD, 3.0, LengthUnit.FEET);
        demonstrateLengthComparison(1.0, LengthUnit.CENTIMETER, 0.393701, LengthUnit.INCH);
        
        QuantityLength initial = new QuantityLength(2.0, LengthUnit.YARD);
        demonstrateLengthConversion(initial, LengthUnit.INCH);
    }
}
