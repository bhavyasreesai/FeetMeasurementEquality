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
    public Quantity add(Quantity other) {
        double sumInches = this.toInches() + other.toInches();
        switch (this.unit) {
            case YARDS: return new Quantity(sumInches / 36.0, Unit.YARDS);
            case FEET: return new Quantity(sumInches / 12.0, Unit.FEET);
            case INCHES: return new Quantity(sumInches, Unit.INCHES);
            case CENTIMETERS: return new Quantity(sumInches / 0.393701, Unit.CENTIMETERS);
            default: throw new IllegalArgumentException("Unsupported unit: " + this.unit);
        }
    }
    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(2.0, FEET))");
        System.out.println("Output: " + new Quantity(1.0, Unit.FEET).add(new Quantity(2.0, Unit.FEET)));

        System.out.println("\nInput: add(Quantity(1.0, FEET), Quantity(12.0, INCHES))");
        System.out.println("Output: " + new Quantity(1.0, Unit.FEET).add(new Quantity(12.0, Unit.INCHES)));

        System.out.println("\nInput: add(Quantity(12.0, INCHES), Quantity(1.0, FEET))");
        System.out.println("Output: " + new Quantity(12.0, Unit.INCHES).add(new Quantity(1.0, Unit.FEET)));

        System.out.println("\nInput: add(Quantity(1.0, YARDS), Quantity(3.0, FEET))");
        System.out.println("Output: " + new Quantity(1.0, Unit.YARDS).add(new Quantity(3.0, Unit.FEET)));

        System.out.println("\nInput: add(Quantity(36.0, INCHES), Quantity(1.0, YARDS))");
        System.out.println("Output: " + new Quantity(36.0, Unit.INCHES).add(new Quantity(1.0, Unit.YARDS)));

        System.out.println("\nInput: add(Quantity(2.54, CENTIMETERS), Quantity(1.0, INCHES))");
        System.out.println("Output: " + new Quantity(2.54, Unit.CENTIMETERS).add(new Quantity(1.0, Unit.INCHES)));

        System.out.println("\nInput: add(Quantity(5.0, FEET), Quantity(0.0, INCHES))");
        System.out.println("Output: " + new Quantity(5.0, Unit.FEET).add(new Quantity(0.0, Unit.INCHES)));

        System.out.println("\nInput: add(Quantity(5.0, FEET), Quantity(-2.0, FEET))");
        System.out.println("Output: " + new Quantity(5.0, Unit.FEET).add(new Quantity(-2.0, Unit.FEET)));
    }
}
