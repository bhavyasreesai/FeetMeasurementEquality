package FeetMeasurementEquality;
enum Unit {
    YARDS, FEET, INCHES, CENTIMETERS
}

class Converter {
    // Convert any value from one unit to another
    public static double convert(double value, Unit from, Unit to) {
        // Step 1: normalize everything to inches
        double inches;
        switch (from) {
            case YARDS: inches = value * 36.0; break;
            case FEET: inches = value * 12.0; break;
            case INCHES: inches = value; break;
            case CENTIMETERS: inches = value * 0.393701; break;
            default: throw new IllegalArgumentException("Unsupported unit: " + from);
        }

        // Step 2: convert inches into target unit
        switch (to) {
            case YARDS: return inches / 36.0;
            case FEET: return inches / 12.0;
            case INCHES: return inches;
            case CENTIMETERS: return inches / 0.393701;
            default: throw new IllegalArgumentException("Unsupported unit: " + to);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Input: convert(1.0, FEET, INCHES) → Output: " +
                Converter.convert(1.0, Unit.FEET, Unit.INCHES));

        System.out.println("Input: convert(3.0, YARDS, FEET) → Output: " +
                Converter.convert(3.0, Unit.YARDS, Unit.FEET));

        System.out.println("Input: convert(36.0, INCHES, YARDS) → Output: " +
                Converter.convert(36.0, Unit.INCHES, Unit.YARDS));

        System.out.println("Input: convert(1.0, CENTIMETERS, INCHES) → Output: " +
                Converter.convert(1.0, Unit.CENTIMETERS, Unit.INCHES));

        System.out.println("Input: convert(0.0, FEET, INCHES) → Output: " +
                Converter.convert(0.0, Unit.FEET, Unit.INCHES));
    }
}


