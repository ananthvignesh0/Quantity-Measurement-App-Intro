package com.quantitymeasurement;

public class QuantityMeasurementApp {

    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            // Step 5 – Equals Method Implementation
            // Check if the object is the same reference
            if (this == obj) return true;
            
            // Check if the object is null or a different type
            if (obj == null || getClass() != obj.getClass()) return false;
            
            // Cast to Feet type safely
            Feet feet = (Feet) obj;
            
            // Compare double values using Double.compare() instead of == operator
            return Double.compare(feet.value, value) == 0;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }
    }

    public static void main(String[] args) {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);
        System.out.println("Input: 1.0 ft and 1.0 ft");
        if (feet1.equals(feet2)) {
            System.out.println("Output: Equal (true)");
        } else {
            System.out.println("Output: Not Equal (false)");
        }
    }
}
