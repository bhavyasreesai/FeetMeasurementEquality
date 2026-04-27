package FeetMeasurementEquality;
enum LengthUnit {
    FEET {
        @Override
        public double toBaseUnit(double value) {
            return value; // base unit is feet
        }
        @Override
        public double fromBaseUnit(double value) {
            return value; // already feet
        }
    },
    INCHES {
        @Override
        public double toBaseUnit(double value) {
            return value / 12.0; // convert inches → feet
        }
        @Override
        public double fromBaseUnit(double value) {
            return value * 12.0; // convert feet → inches
        }
    },
    YARDS {
        @Override
        public double toBaseUnit(double value) {
            return value * 3.0; // yards → feet
        }
        @Override
        public double fromBaseUnit(double value) {
            return value / 3.0; // feet → yards
        }
    },
    CENTIMETERS {
        @Override
        public double toBaseUnit(double value) {
            return value * 0.0328084; // cm → feet
        }
        @Override
        public double fromBaseUnit(double value) {
            return value / 0.0328084; // feet → cm
        }
    };
    public abstract double toBaseUnit(double value);
    public abstract double fromBaseUnit(double value);
}
class Quantity {
    private final double value;
    private final LengthUnit unit;
    public Quantity(double value, LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }
    public Quantity convertTo(LengthUnit targetUnit) {
        double baseValue = unit.toBaseUnit(value); // normalize to feet
        double targetValue = targetUnit.fromBaseUnit(baseValue);
        return new Quantity(targetValue, targetUnit);
    }
    public boolean equals(Quantity other) {
        double thisBase = unit.toBaseUnit(value);
        double otherBase = other.unit.toBaseUnit(other.value);
        return Math.abs(thisBase - otherBase) < 1e-6;
    }
    public Quantity add(Quantity other, LengthUnit targetUnit) {
        double sumBase = unit.toBaseUnit(value) + other.unit.toBaseUnit(other.value);
        double targetValue = targetUnit.fromBaseUnit(sumBase);
        return new Quantity(targetValue, targetUnit);
    }
    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Input: Quantity(1.0, FEET).convertTo(INCHES) → Output: "
                + new Quantity(1.0, LengthUnit.FEET).convertTo(LengthUnit.INCHES));

        System.out.println("Input: Quantity(1.0, FEET).add(Quantity(12.0, INCHES), FEET) → Output: "
                + new Quantity(1.0, LengthUnit.FEET).add(new Quantity(12.0, LengthUnit.INCHES), LengthUnit.FEET));

        System.out.println("Input: Quantity(36.0, INCHES).equals(Quantity(1.0, YARDS)) → Output: "
                + new Quantity(36.0, LengthUnit.INCHES).equals(new Quantity(1.0, LengthUnit.YARDS)));

        System.out.println("Input: Quantity(2.54, CENTIMETERS).convertTo(INCHES) → Output: "
                + new Quantity(2.54, LengthUnit.CENTIMETERS).convertTo(LengthUnit.INCHES));

        System.out.println("Input: LengthUnit.FEET.convertToBaseUnit(12.0) → Output: "
                + LengthUnit.FEET.toBaseUnit(12.0));

        System.out.println("Input: LengthUnit.INCHES.convertToBaseUnit(12.0) → Output: "
                + LengthUnit.INCHES.toBaseUnit(12.0));
    }
}
