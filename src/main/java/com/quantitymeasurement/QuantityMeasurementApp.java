package com.quantitymeasurement;

import java.util.Objects;

/**
 * The QuantityMeasurementApp class provides APIs for quantity comparisons,
 * unit conversions, and flexible arithmetic operations with explicit target unit support.
 */
public class QuantityMeasurementApp {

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

        public QuantityLength convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double convertedValue = (this.value * this.unit.getConversionFactor()) / targetUnit.getConversionFactor();
            return new QuantityLength(convertedValue, targetUnit);
        }

        /**
         * UC7: Adds another QuantityLength and returns result in specified target unit.
         */
        public QuantityLength add(QuantityLength that, LengthUnit targetUnit) {
            if (that == null || targetUnit == null) {
                throw new IllegalArgumentException("Operand and target unit cannot be null");
            }
            return new QuantityLength(calculateSum(that, targetUnit), targetUnit);
        }

        /**
         * UC6: Adds another QuantityLength with implicit target unit (this unit).
         */
        public QuantityLength add(QuantityLength that) {
            return add(that, this.unit);
        }

        /**
         * Private utility method for addition conversion on base unit value.
         */
        private double calculateSum(QuantityLength that, LengthUnit targetUnit) {
            double v1 = this.unit.convertToBase(this.value);
            double v2 = that.unit.convertToBase(that.value);
            double sumInBase = v1 + v2;
            return sumInBase / targetUnit.getConversionFactor();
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
            double v1 = this.unit.convertToBase(this.value);
            double v2 = that.unit.convertToBase(that.value);
            return Math.abs(v1 - v2) < 1e-6;
        }

        @Override
        public int hashCode() {
            return Objects.hash(Math.round(unit.convertToBase(value) * 1000000.0) / 1000000.0);
        }

        @Override
        public String toString() {
            return String.format("%.3f %s", value, unit);
        }
    }

    // Static API methods for addition

    public static QuantityLength add(QuantityLength l1, QuantityLength l2, LengthUnit targetUnit) {
        if (l1 == null) throw new IllegalArgumentException("First operand cannot be null");
        return l1.add(l2, targetUnit);
    }

    public static void demonstrateLengthAddition(QuantityLength l1, QuantityLength l2, LengthUnit targetUnit) {
        QuantityLength result = l1.add(l2, targetUnit);
        System.out.printf("Input: add(%s, %s, %s) -> Output: %s\n", l1, l2, targetUnit, result);
    }

    public static void main(String[] args) {
        System.out.println("--- UC7: Addition with Target Unit Specification ---");
        
        QuantityLength feet1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inch12 = new QuantityLength(12.0, LengthUnit.INCH);

        demonstrateLengthAddition(feet1, inch12, LengthUnit.FEET);
        demonstrateLengthAddition(feet1, inch12, LengthUnit.INCH);
        demonstrateLengthAddition(feet1, inch12, LengthUnit.YARD);
        
        demonstrateLengthAddition(new QuantityLength(1.0, LengthUnit.YARD), new QuantityLength(3.0, LengthUnit.FEET), LengthUnit.YARD);
        demonstrateLengthAddition(new QuantityLength(36.0, LengthUnit.INCH), new QuantityLength(1.0, LengthUnit.YARD), LengthUnit.FEET);
        demonstrateLengthAddition(new QuantityLength(2.54, LengthUnit.CENTIMETER), new QuantityLength(1.0, LengthUnit.INCH), LengthUnit.CENTIMETER);
        demonstrateLengthAddition(new QuantityLength(5.0, LengthUnit.FEET), new QuantityLength(0.0, LengthUnit.INCH), LengthUnit.YARD);
        demonstrateLengthAddition(new QuantityLength(5.0, LengthUnit.FEET), new QuantityLength(-2.0, LengthUnit.FEET), LengthUnit.INCH);
    }
}
