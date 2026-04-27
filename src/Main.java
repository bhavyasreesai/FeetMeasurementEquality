package FeetMeasurementEquality;
enum Unit {
    YARDS, FEET, INCHES, CENTIMETERS
}
class Quantity {
    private final double value;
    private final Unit unit;
    public Quantity(double value, Unit unit) {
        this.value = value;
        this.unit = unit;
    }
    private double toInches() {
        switch (unit) {
            case YARDS: return value * 36.0;
            case FEET: return value * 12.0;
            case INCHES: return value;
            case CENTIMETERS: return value * 0.393701;
            default: throw new IllegalArgumentException("Unsupported unit: " + unit);
        }
    }
    public static Quantity add(Quantity q1, Quantity q2, Unit targetUnit) {
        double sumInches = q1.toInches() + q2.toInches();
        switch (targetUnit) {
            case YARDS: return new Quantity(sumInches / 36.0, Unit.YARDS);
            case FEET: return new Quantity(sumInches / 12.0, Unit.FEET);
            case INCHES: return new Quantity(sumInches, Unit.INCHES);
            case CENTIMETERS: return new Quantity(sumInches / 0.393701, Unit.CENTIMETERS);
            default: throw new IllegalArgumentException("Unsupported target unit: " + targetUnit);
        }
    }

    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES), FEET) → Output: "
                + Quantity.add(new Quantity(1.0, Unit.FEET), new Quantity(12.0, Unit.INCHES), Unit.FEET));

        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES), INCHES) → Output: "
                + Quantity.add(new Quantity(1.0, Unit.FEET), new Quantity(12.0, Unit.INCHES), Unit.INCHES));

        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES), YARDS) → Output: "
                + Quantity.add(new Quantity(1.0, Unit.FEET), new Quantity(12.0, Unit.INCHES), Unit.YARDS));

        System.out.println("Input: add(Quantity(1.0, YARDS), Quantity(3.0, FEET), YARDS) → Output: "
                + Quantity.add(new Quantity(1.0, Unit.YARDS), new Quantity(3.0, Unit.FEET), Unit.YARDS));

        System.out.println("Input: add(Quantity(36.0, INCHES), Quantity(1.0, YARDS), FEET) → Output: "
                + Quantity.add(new Quantity(36.0, Unit.INCHES), new Quantity(1.0, Unit.YARDS), Unit.FEET));

        System.out.println("Input: add(Quantity(2.54, CENTIMETERS), Quantity(1.0, INCHES), CENTIMETERS) → Output: "
                + Quantity.add(new Quantity(2.54, Unit.CENTIMETERS), new Quantity(1.0, Unit.INCHES), Unit.CENTIMETERS));

        System.out.println("Input: add(Quantity(5.0, FEET), Quantity(0.0, INCHES), YARDS) → Output: "
                + Quantity.add(new Quantity(5.0, Unit.FEET), new Quantity(0.0, Unit.INCHES), Unit.YARDS));

        System.out.println("Input: add(Quantity(5.0, FEET), Quantity(-2.0, FEET), INCHES) → Output: "
                + Quantity.add(new Quantity(5.0, Unit.FEET), new Quantity(-2.0, Unit.FEET), Unit.INCHES));
    }
}
