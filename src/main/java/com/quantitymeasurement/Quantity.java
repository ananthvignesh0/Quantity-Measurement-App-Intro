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
     * Adds another quantity to this one, returning the result in the original unit.
     */
    public Quantity<U> add(Quantity<U> other) {
        return add(other, this.unit);
    }

    /**
     * Adds another quantity to this one, returning the result in the specified target unit.
     */
    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        if (other == null || targetUnit == null) {
            throw new IllegalArgumentException("Operand and target unit cannot be null");
        }
        double v1Base = this.unit.convertToBaseUnit(this.value);
        double v2Base = other.unit.convertToBaseUnit(other.value);
        double sumInBase = v1Base + v2Base;
        double sumInTarget = targetUnit.convertFromBaseUnit(sumInBase);
        return new Quantity<>(sumInTarget, targetUnit);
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
        if (other == null || targetUnit == null) {
            throw new IllegalArgumentException("Operand and target unit cannot be null");
        }
        if (this.unit.getClass() != other.unit.getClass()) {
            throw new IllegalArgumentException("Cross-category operations are not allowed");
        }
        double v1Base = this.unit.convertToBaseUnit(this.value);
        double v2Base = other.unit.convertToBaseUnit(other.value);
        double diffInBase = v1Base - v2Base;
        double diffInTarget = targetUnit.convertFromBaseUnit(diffInBase);
        return new Quantity<>(diffInTarget, targetUnit);
    }

    /**
     * Divides this quantity by another, returning a dimensionless scalar ratio.
     */
    public double divide(Quantity<U> other) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (this.unit.getClass() != other.unit.getClass()) {
            throw new IllegalArgumentException("Cross-category operations are not allowed");
        }
        double v2Base = other.unit.convertToBaseUnit(other.value);
        if (Math.abs(v2Base) < 1e-10) {
            throw new ArithmeticException("Division by zero");
        }
        double v1Base = this.unit.convertToBaseUnit(this.value);
        return v1Base / v2Base;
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
