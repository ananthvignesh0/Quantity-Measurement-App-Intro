package com.quantitymeasurement;

import java.util.Objects;

/**
 * The QuantityMeasurementApp class provides APIs for quantity comparisons,
 * unit conversions, and arithmetic operations.
 * Refactored in UC8 to use standalone LengthUnit enum.
 */
public class QuantityMeasurementApp {

    /**
     * Value object representing a length measurement.
     * Delegates conversion logic to the LengthUnit enum.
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
         * Converts this quantity to a target unit.
         * Delegates to LengthUnit for base unit conversions.
         */
        public QuantityLength convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double baseValue = this.unit.convertToBaseUnit(this.value);
            double convertedValue = targetUnit.convertFromBaseUnit(baseValue);
            return new QuantityLength(convertedValue, targetUnit);
        }

        /**
         * Adds another QuantityLength and returns result in specified target unit.
         */
        public QuantityLength add(QuantityLength that, LengthUnit targetUnit) {
            if (that == null || targetUnit == null) {
                throw new IllegalArgumentException("Operand and target unit cannot be null");
            }
            double v1Base = this.unit.convertToBaseUnit(this.value);
            double v2Base = that.unit.convertToBaseUnit(that.value);
            double sumInBase = v1Base + v2Base;
            double sumInTarget = targetUnit.convertFromBaseUnit(sumInBase);
            return new QuantityLength(sumInTarget, targetUnit);
        }

        /**
         * Adds another QuantityLength with implicit target unit (this unit).
         */
        public QuantityLength add(QuantityLength that) {
            return add(that, this.unit);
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
            
            double v1 = this.unit.convertToBaseUnit(this.value);
            double v2 = that.unit.convertToBaseUnit(that.value);
            
            return Math.abs(v1 - v2) < 1e-6;
        }

        @Override
        public int hashCode() {
            return Objects.hash(Math.round(unit.convertToBaseUnit(value) * 1000000.0) / 1000000.0);
        }

        @Override
        public String toString() {
            return String.format("%.3f %s", value, unit);
        }
    }

    public static QuantityLength add(QuantityLength l1, QuantityLength l2, LengthUnit targetUnit) {
        if (l1 == null) throw new IllegalArgumentException("First operand cannot be null");
        return l1.add(l2, targetUnit);
    }

    public static double convert(double value, LengthUnit source, LengthUnit target) {
        return new QuantityLength(value, source).convertTo(target).getValue();
    }

    public static void main(String[] args) {
        System.out.println("--- UC8: Refactored Quantity Measurement App ---");
        
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = feet.convertTo(LengthUnit.INCH);
        System.out.println("1.0 FEET converted to INCH: " + inches);

        QuantityLength l1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12.0, LengthUnit.INCH);
        System.out.println("1.0 FEET + 12.0 INCHES in FEET: " + l1.add(l2, LengthUnit.FEET));
        
        System.out.println("36.0 INCHES equals 1.0 YARDS: " + 
            new QuantityLength(36.0, LengthUnit.INCH).equals(new QuantityLength(1.0, LengthUnit.YARD)));
            
        System.out.println("1.0 CENTIMETER converted to INCH: " + 
            new QuantityLength(1.0, LengthUnit.CENTIMETER).convertTo(LengthUnit.INCH));
    }
}
