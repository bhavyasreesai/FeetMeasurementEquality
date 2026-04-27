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
            case YARDS:
                return value * 36.0; // 1 yard = 36 inches
            case FEET:
                return value * 12.0; // 1 foot = 12 inches
            case INCHES:
                return value;
            case CENTIMETERS:
                return value * 0.393701; // 1 cm = 0.393701 inches
            default:
                throw new IllegalArgumentException("Unsupported unit: " + unit);
        }
    }
    public boolean equals(Quantity other) {
        return Double.compare(this.toInches(), other.toInches()) == 0;
    }
    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}
public class Main {
    public static void main(String[] args) {
        Quantity q1 = new Quantity(1.0, Unit.YARDS);
        Quantity q2 = new Quantity(3.0, Unit.FEET);
        System.out.println("Input: " + q1 + " and " + q2);
        System.out.println("Output: Equal (" + q1.equals(q2) + ")\n");

        Quantity q3 = new Quantity(1.0, Unit.YARDS);
        Quantity q4 = new Quantity(36.0, Unit.INCHES);
        System.out.println("Input: " + q3 + " and " + q4);
        System.out.println("Output: Equal (" + q3.equals(q4) + ")\n");

        Quantity q5 = new Quantity(2.0, Unit.YARDS);
        Quantity q6 = new Quantity(2.0, Unit.YARDS);
        System.out.println("Input: " + q5 + " and " + q6);
        System.out.println("Output: Equal (" + q5.equals(q6) + ")\n");

        Quantity q7 = new Quantity(2.0, Unit.CENTIMETERS);
        Quantity q8 = new Quantity(2.0, Unit.CENTIMETERS);
        System.out.println("Input: " + q7 + " and " + q8);
        System.out.println("Output: Equal (" + q7.equals(q8) + ")\n");

        Quantity q9 = new Quantity(1.0, Unit.CENTIMETERS);
        Quantity q10 = new Quantity(0.393701, Unit.INCHES);
        System.out.println("Input: " + q9 + " and " + q10);
        System.out.println("Output: Equal (" + q9.equals(q10) + ")");
    }
}

