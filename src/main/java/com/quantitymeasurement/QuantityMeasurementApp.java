package com.quantitymeasurement;

import java.util.Objects;

/**
 * The QuantityMeasurementApp class provides APIs for length and weight comparisons,
 * unit conversions, and arithmetic operations across different categories.
 */
public class QuantityMeasurementApp {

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

        public QuantityLength convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double baseValue = this.unit.convertToBaseUnit(this.value);
            double convertedValue = targetUnit.convertFromBaseUnit(baseValue);
            return new QuantityLength(convertedValue, targetUnit);
        }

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

        public QuantityLength add(QuantityLength that) {
            return add(that, this.unit);
        }

        public double getValue() { return value; }
        public LengthUnit getUnit() { return unit; }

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

    /**
     * UC9: Value object representing a weight measurement.
     */
    public static class QuantityWeight {
        private final double value;
        private final WeightUnit unit;

        public QuantityWeight(double value, WeightUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Value must be a finite number");
            }
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        public QuantityWeight convertTo(WeightUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double baseValue = this.unit.convertToBaseUnit(this.value);
            double convertedValue = targetUnit.convertFromBaseUnit(baseValue);
            return new QuantityWeight(convertedValue, targetUnit);
        }

        public QuantityWeight add(QuantityWeight that, WeightUnit targetUnit) {
            if (that == null || targetUnit == null) {
                throw new IllegalArgumentException("Operand and target unit cannot be null");
            }
            double v1Base = this.unit.convertToBaseUnit(this.value);
            double v2Base = that.unit.convertToBaseUnit(that.value);
            double sumInBase = v1Base + v2Base;
            double sumInTarget = targetUnit.convertFromBaseUnit(sumInBase);
            return new QuantityWeight(sumInTarget, targetUnit);
        }

        public QuantityWeight add(QuantityWeight that) {
            return add(that, this.unit);
        }

        public double getValue() { return value; }
        public WeightUnit getUnit() { return unit; }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            QuantityWeight that = (QuantityWeight) obj;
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

    // Static API methods

    public static QuantityLength add(QuantityLength l1, QuantityLength l2, LengthUnit targetUnit) {
        if (l1 == null) throw new IllegalArgumentException("First operand cannot be null");
        return l1.add(l2, targetUnit);
    }

    public static QuantityWeight add(QuantityWeight w1, QuantityWeight w2, WeightUnit targetUnit) {
        if (w1 == null) throw new IllegalArgumentException("First operand cannot be null");
        return w1.add(w2, targetUnit);
    }

    public static double convert(double value, LengthUnit source, LengthUnit target) {
        return new QuantityLength(value, source).convertTo(target).getValue();
    }

    public static double convert(double value, WeightUnit source, WeightUnit target) {
        return new QuantityWeight(value, source).convertTo(target).getValue();
    }

    public static void main(String[] args) {
        System.out.println("--- UC9: Multi-Category Quantity Measurement App ---");
        
        QuantityWeight kg1 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        System.out.println("1.0 KG to GRAM: " + kg1.convertTo(WeightUnit.GRAM));
        
        QuantityWeight lb1 = new QuantityWeight(1.0, WeightUnit.POUND);
        System.out.println("1.0 POUND to GRAM: " + lb1.convertTo(WeightUnit.GRAM));

        QuantityWeight sum = kg1.add(new QuantityWeight(1000.0, WeightUnit.GRAM));
        System.out.println("1 KG + 1000 G in KG: " + sum);
        
        System.out.println("1 KG equals 2.20462 LBS: " + 
            new QuantityWeight(1.0, WeightUnit.KILOGRAM).equals(new QuantityWeight(2.2046226, WeightUnit.POUND)));
            
        System.out.println("Weight vs Length equality (1 KG == 1 FT): " + 
            new QuantityWeight(1.0, WeightUnit.KILOGRAM).equals(new QuantityLength(1.0, LengthUnit.FEET)));
    }
}
