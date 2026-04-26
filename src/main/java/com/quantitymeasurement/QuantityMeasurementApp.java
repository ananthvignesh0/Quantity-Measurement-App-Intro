package com.quantitymeasurement;

public class QuantityMeasurementApp {

    // Step 1 – Update LengthUnit Enum
    public enum LengthUnit {
        FEET(12.0), 
        INCH(1.0), 
        YARD(36.0),         // 1 yard = 3 feet = 36 inches
        CENTIMETER(0.393701); // 1 cm = 0.393701 inches

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double convertToBase(double value) {
            return value * conversionFactor;
        }
    }

    // Step 2 – Quantity Length Class (No changes needed due to generic design)
    public static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            
            QuantityLength that = (QuantityLength) obj;
            
            // Compare by converting both to base unit (Inches)
            double value1 = this.unit.convertToBase(this.value);
            double value2 = that.unit.convertToBase(that.value);
            
            // Using a small epsilon for floating point comparison if necessary, 
            // but Double.compare is requested.
            return Double.compare(value1, value2) == 0;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(unit.convertToBase(value));
        }
    }

    public static void main(String[] args) {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);
        System.out.println("Input: 1.0 yard and 3.0 feet");
        System.out.println("Output: Equal (" + yard.equals(feet) + ")");

        QuantityLength cm = new QuantityLength(1.0, LengthUnit.CENTIMETER);
        QuantityLength inches = new QuantityLength(0.393701, LengthUnit.INCH);
        System.out.println("Input: 1.0 cm and 0.393701 inch");
        System.out.println("Output: Equal (" + cm.equals(inches) + ")");
    }
}
