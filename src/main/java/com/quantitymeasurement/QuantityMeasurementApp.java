package com.quantitymeasurement;

import java.util.Objects;

/**
 * The QuantityMeasurementApp class provides APIs for quantity comparisons,
 * unit conversions, and arithmetic operations between various length units.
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
         * UC6: Adds another QuantityLength to this one.
         * The result is returned in the unit of the first operand (this).
         */
        public QuantityLength add(QuantityLength that) {
            if (that == null) {
                throw new IllegalArgumentException("Operand cannot be null");
            }
            double v1 = this.unit.convertToBase(this.value);
            double v2 = that.unit.convertToBase(that.value);
            double sumInBase = v1 + v2;
            double sumInThisUnit = sumInBase / this.unit.getConversionFactor();
            return new QuantityLength(sumInThisUnit, this.unit);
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
            return String.format("%.2f %s", value, unit);
        }
    }

    public static QuantityLength add(QuantityLength l1, QuantityLength l2) {
        if (l1 == null) throw new IllegalArgumentException("First operand cannot be null");
        return l1.add(l2);
    }

    public static void demonstrateLengthAddition(QuantityLength l1, QuantityLength l2) {
        QuantityLength result = l1.add(l2);
        System.out.printf("Input: add(%s, %s) -> Output: %s\n", l1, l2, result);
    }

    public static void main(String[] args) {
        System.out.println("--- UC6: Addition of Two Length Units ---");
        demonstrateLengthAddition(new QuantityLength(1.0, LengthUnit.FEET), new QuantityLength(2.0, LengthUnit.FEET));
        demonstrateLengthAddition(new QuantityLength(1.0, LengthUnit.FEET), new QuantityLength(12.0, LengthUnit.INCH));
        demonstrateLengthAddition(new QuantityLength(12.0, LengthUnit.INCH), new QuantityLength(1.0, LengthUnit.FEET));
        demonstrateLengthAddition(new QuantityLength(1.0, LengthUnit.YARD), new QuantityLength(3.0, LengthUnit.FEET));
        demonstrateLengthAddition(new QuantityLength(2.54, LengthUnit.CENTIMETER), new QuantityLength(1.0, LengthUnit.INCH));
        demonstrateLengthAddition(new QuantityLength(5.0, LengthUnit.FEET), new QuantityLength(0.0, LengthUnit.INCH));
        demonstrateLengthAddition(new QuantityLength(5.0, LengthUnit.FEET), new QuantityLength(-2.0, LengthUnit.FEET));
    }
}
