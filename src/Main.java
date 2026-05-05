package FeetMeasurementEquality;
import java.util.Objects;
import java.util.function.DoubleBinaryOperator;

// ======= UNIT INTERFACE =======
interface IMeasurable {
    double convertToBaseUnit(double value);
    double convertFromBaseUnit(double baseValue);
}

// ======= UNITS =======
enum LengthUnit implements IMeasurable {
    FEET(12.0),
    INCHES(1.0);

    private final double factorToInch;

    LengthUnit(double factorToInch) {
        this.factorToInch = factorToInch;
    }

    public double convertToBaseUnit(double value) {
        return value * factorToInch;
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factorToInch;
    }
}

enum WeightUnit implements IMeasurable {
    KILOGRAM(1000.0),
    GRAM(1.0);

    private final double factorToGram;

    WeightUnit(double factorToGram) {
        this.factorToGram = factorToGram;
    }

    public double convertToBaseUnit(double value) {
        return value * factorToGram;
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factorToGram;
    }
}

enum VolumeUnit implements IMeasurable {
    LITRE(1000.0),
    MILLILITRE(1.0);

    private final double factorToML;

    VolumeUnit(double factorToML) {
        this.factorToML = factorToML;
    }

    public double convertToBaseUnit(double value) {
        return value * factorToML;
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factorToML;
    }
}

// ======= ARITHMETIC OPERATION ENUM (UC13 CORE) =======
enum ArithmeticOperation {
    ADD((a, b) -> a + b),
    SUBTRACT((a, b) -> a - b),
    DIVIDE((a, b) -> {
        if (b == 0) throw new ArithmeticException("Division by zero");
        return a / b;
    });

    private final DoubleBinaryOperator operator;

    ArithmeticOperation(DoubleBinaryOperator operator) {
        this.operator = operator;
    }

    public double compute(double a, double b) {
        return operator.applyAsDouble(a, b);
    }
}

// ======= QUANTITY CLASS (UC13 REFACTORED) =======
class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        this.value = value;
        this.unit = unit;
    }

    // ===== CENTRALIZED VALIDATION (DRY) =====
    private void validate(Quantity<U> other) {
        Objects.requireNonNull(other, "Quantity cannot be null");
        Objects.requireNonNull(this.unit, "Unit cannot be null");
        Objects.requireNonNull(other.unit, "Other unit cannot be null");

        if (Double.isNaN(this.value) || Double.isInfinite(this.value))
            throw new IllegalArgumentException("Invalid value");

        if (Double.isNaN(other.value) || Double.isInfinite(other.value))
            throw new IllegalArgumentException("Invalid value");

        if (!this.unit.getClass().equals(other.unit.getClass()))
            throw new IllegalArgumentException("Cross category not allowed");
    }

    // ===== CENTRALIZED ARITHMETIC HELPER =====
    private double performBaseArithmetic(Quantity<U> other, ArithmeticOperation op) {
        validate(other);

        double thisBase = this.unit.convertToBaseUnit(this.value);
        double otherBase = other.unit.convertToBaseUnit(other.value);

        if (op == ArithmeticOperation.DIVIDE && otherBase == 0) {
            throw new ArithmeticException("Division by zero");
        }

        return op.compute(thisBase, otherBase);
    }

    // ===== ADD =====
    public Quantity<U> add(Quantity<U> other) {
        return add(other, this.unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        double resultBase = performBaseArithmetic(other, ArithmeticOperation.ADD);
        double converted = targetUnit.convertFromBaseUnit(resultBase);
        return new Quantity<>(round(converted), targetUnit);
    }

    // ===== SUBTRACT =====
    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, this.unit);
    }

    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        double resultBase = performBaseArithmetic(other, ArithmeticOperation.SUBTRACT);
        double converted = targetUnit.convertFromBaseUnit(resultBase);
        return new Quantity<>(round(converted), targetUnit);
    }

    // ===== DIVIDE (DIMENSIONLESS) =====
    public double divide(Quantity<U> other) {
        return performBaseArithmetic(other, ArithmeticOperation.DIVIDE);
    }

    // ===== ROUNDING =====
    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}

// ======= DEMO APP =======
 class QuantityMeasurementApp {

    public static void main(String[] args) {

        Quantity<LengthUnit> q1 = new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(6, LengthUnit.INCHES);

        System.out.println("Subtraction: " + q1.subtract(q2));
        System.out.println("Addition: " + q1.add(q2));
        System.out.println("Division: " + q1.divide(q2));

        Quantity<WeightUnit> w1 = new Quantity<>(10, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(5000, WeightUnit.GRAM);

        System.out.println("Weight Subtraction: " + w1.subtract(w2));
        System.out.println("Weight Division: " + w1.divide(w2));

        Quantity<VolumeUnit> v1 = new Quantity<>(5, VolumeUnit.LITRE);
        Quantity<VolumeUnit> v2 = new Quantity<>(500, VolumeUnit.MILLILITRE);

        System.out.println("Volume Subtraction: " + v1.subtract(v2));
    }
}