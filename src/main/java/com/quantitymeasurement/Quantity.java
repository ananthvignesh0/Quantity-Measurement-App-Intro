package com.quantitymeasurement;

import java.util.Objects;

/**
 * UC10: Generic Quantity class that works with any unit implementing IMeasurable.
 *
 * @param <U> The type of unit (LengthUnit, WeightUnit, etc.)
 */
public class Quantity<U extends IMeasurable> {
    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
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
     * Converts this quantity to another unit of the same category.
     */
    public Quantity<U> convertTo(U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double baseValue = this.unit.convertToBaseUnit(this.value);
        double convertedValue = targetUnit.convertFromBaseUnit(baseValue);
        // Round to 3 decimal places for consistency
        convertedValue = Math.round(convertedValue * 1000.0) / 1000.0;
        return new Quantity<>(convertedValue, targetUnit);
    }

    /**
     * Internal enum to encapsulate arithmetic operations using Lambda expressions.
     */
    private enum ArithmeticOperation {
        ADD((a, b) -> a + b),
        SUBTRACT((a, b) -> a - b),
        DIVIDE((a, b) -> {
            if (Math.abs(b) < 1e-10) throw new ArithmeticException("Division by zero");
            return a / b;
        });

        private final java.util.function.DoubleBinaryOperator operator;

        ArithmeticOperation(java.util.function.DoubleBinaryOperator operator) {
            this.operator = operator;
        }

        public double compute(double a, double b) {
            return operator.applyAsDouble(a, b);
        }
    }

    /**
     * Centralized validation helper.
     */
    private void validateArithmeticOperands(Quantity<?> other, U targetUnit, boolean targetUnitRequired) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (targetUnitRequired && targetUnit == null) {
            throw new IllegalArgumentException("Operand and target unit cannot be null");
        }
        if (this.unit.getClass() != other.getUnit().getClass()) {
            throw new IllegalArgumentException("Cross-category operations are not allowed");
        }
        if (!Double.isFinite(this.value) || !Double.isFinite(other.getValue())) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
    }

    /**
     * Centralized core arithmetic helper method.
     */
    private double performBaseArithmetic(Quantity<U> other, ArithmeticOperation operation) {
        double v1Base = this.unit.convertToBaseUnit(this.value);
        double v2Base = other.unit.convertToBaseUnit(other.value);
        return operation.compute(v1Base, v2Base);
    }

    /**
     * Centralized helper for rounding to two decimal places.
     */
    private double roundToTwoDecimals(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }

    /**
     * Adds another quantity to this one, returning the result in the original unit.
     */
    public Quantity<U> add(Quantity<U> other) {
        return add(other, this.unit);
    }

    /**
     * Adds another quantity to this one, returning the result in the specified target unit.
     */
    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);
        double sumInBase = performBaseArithmetic(other, ArithmeticOperation.ADD);
        double sumInTarget = targetUnit.convertFromBaseUnit(sumInBase);
        return new Quantity<>(roundToTwoDecimals(sumInTarget), targetUnit);
    }

    /**
     * Subtracts another quantity from this one, returning the result in the original unit.
     */
    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, this.unit);
    }

    /**
     * Subtracts another quantity from this one, returning the result in the specified target unit.
     */
    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);
        double diffInBase = performBaseArithmetic(other, ArithmeticOperation.SUBTRACT);
        double diffInTarget = targetUnit.convertFromBaseUnit(diffInBase);
        return new Quantity<>(roundToTwoDecimals(diffInTarget), targetUnit);
    }

    /**
     * Divides this quantity by another, returning a dimensionless scalar ratio.
     */
    public double divide(Quantity<U> other) {
        validateArithmeticOperands(other, null, false);
        return performBaseArithmetic(other, ArithmeticOperation.DIVIDE);
    }

    public double getValue() {
        return value;
    }

    public U getUnit() {
        return unit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Quantity<?> that = (Quantity<?>) o;
        
        // Prevent cross-category comparison (e.g., Length vs Weight)
        if (this.unit.getClass() != that.unit.getClass()) {
            return false;
        }

        double v1 = this.unit.convertToBaseUnit(this.value);
        // We know that.unit is also IMeasurable because of Quantity<?> and type safety checks
        double v2 = ((IMeasurable) that.unit).convertToBaseUnit(that.value);
        
        return Math.abs(v1 - v2) < 1e-6;
    }

    @Override
    public int hashCode() {
        double baseValue = unit.convertToBaseUnit(value);
        return Objects.hash(unit.getClass(), Math.round(baseValue * 1000000.0) / 1000000.0);
    }

    @Override
    public String toString() {
        return String.format("Quantity(%.3f, %s)", value, unit.getUnitName());
    }
}
