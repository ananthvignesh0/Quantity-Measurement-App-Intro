package com.quantitymeasurement;

public class QuantityMeasurementApp {

    // Step 1 – Create a LengthUnit Enum
    public enum LengthUnit {
        FEET(12.0), INCH(1.0); // Base unit is INCH for easier conversion

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double convertToBase(double value) {
            return value * conversionFactor;
        }
    }

    // Step 2 – Create Quantity Length Class
    public static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            // Step 5 – Equals Method Implementation
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            
            QuantityLength that = (QuantityLength) obj;
            
            // Compare by converting both to base unit (Inches)
            double value1 = this.unit.convertToBase(this.value);
            double value2 = that.unit.convertToBase(that.value);
            
            return Double.compare(value1, value2) == 0;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(unit.convertToBase(value));
        }
    }

    public static void main(String[] args) {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCH);

        System.out.println("Input: Quantity(1.0, FEET) and Quantity(12.0, INCH)");
        System.out.println("Output: Equal (" + feet.equals(inches) + ")");
        
        QuantityLength inch1 = new QuantityLength(1.0, LengthUnit.INCH);
        QuantityLength inch2 = new QuantityLength(1.0, LengthUnit.INCH);
        System.out.println("Input: Quantity(1.0, INCH) and Quantity(1.0, INCH)");
        System.out.println("Output: Equal (" + inch1.equals(inch2) + ")");
    }
}
