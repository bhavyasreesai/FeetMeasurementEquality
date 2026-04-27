package FeetMeasurementEquality;
class Quantity {
    private final double value;
    private final String unit;
    public Quantity(double value, String unit) {
        this.value = value;
        this.unit = unit.toLowerCase();
    }
    private double toInches() {
        switch (unit) {
            case "feet":
                return value * 12.0;
            case "inch":
            case "inches":
                return value;
            default:
                throw new IllegalArgumentException("Unsupported unit: " + unit);
        }
    }
    public boolean equals(Quantity other) {
        return Double.compare(this.toInches(), other.toInches()) == 0;
    }
    @Override
    public String toString() {
        return "Quantity(" + value + ", \"" + unit + "\")";
    }
}
public class Main {
    public static void main(String[] args) {
        Quantity q1 = new Quantity(1.0, "feet");
        Quantity q2 = new Quantity(12.0, "inches");
        System.out.println("Input: " + q1 + " and " + q2);
        System.out.println("Output: Equal (" + q1.equals(q2) + ")");

        Quantity q3 = new Quantity(1.0, "inch");
        Quantity q4 = new Quantity(1.0, "inch");
        System.out.println("Input: " + q3 + " and " + q4);
        System.out.println("Output: Equal (" + q3.equals(q4) + ")");
    }
}
