package FeetMeasurementEquality;
 class QuantityMeasurementApp {

    // ================= INTERFACE =================
    interface IMeasurable {
        double toBase(double value);
        double fromBase(double baseValue);
    }

    // ================= LENGTH =================
    enum LengthUnit implements IMeasurable {
        FEET(12.0), INCHES(1.0);

        private final double factor;

        LengthUnit(double factor) {
            this.factor = factor;
        }

        public double toBase(double value) {
            return value * factor;
        }

        public double fromBase(double baseValue) {
            return baseValue / factor;
        }
    }

    // ================= WEIGHT =================
    enum WeightUnit implements IMeasurable {
        KILOGRAM(1000.0), GRAM(1.0);

        private final double factor;

        WeightUnit(double factor) {
            this.factor = factor;
        }

        public double toBase(double value) {
            return value * factor;
        }

        public double fromBase(double baseValue) {
            return baseValue / factor;
        }
    }

    // ================= VOLUME =================
    enum VolumeUnit implements IMeasurable {
        LITRE(1000.0), MILLILITRE(1.0);

        private final double factor;

        VolumeUnit(double factor) {
            this.factor = factor;
        }

        public double toBase(double value) {
            return value * factor;
        }

        public double fromBase(double baseValue) {
            return baseValue / factor;
        }
    }

    // ================= QUANTITY CLASS =================
    static class Quantity<U extends IMeasurable> {

        private final double value;
        private final U unit;

        public Quantity(double value, U unit) {
            if (unit == null)
                throw new IllegalArgumentException("Unit cannot be null");

            if (Double.isNaN(value) || Double.isInfinite(value))
                throw new IllegalArgumentException("Invalid value");

            this.value = value;
            this.unit = unit;
        }

        public double getValue() {
            return value;
        }

        public U getUnit() {
            return unit;
        }

        // ----------- SUBTRACTION -----------

        public Quantity<U> subtract(Quantity<U> other) {
            return subtract(other, this.unit);
        }

        public Quantity<U> subtract(Quantity<U> other, U targetUnit) {

            validate(other, targetUnit);

            double base1 = unit.toBase(value);
            double base2 = other.unit.toBase(other.value);

            double resultBase = base1 - base2;

            double result = targetUnit.fromBase(resultBase);

            result = round(result);

            return new Quantity<>(result, targetUnit);
        }

        // ----------- DIVISION -----------

        public double divide(Quantity<U> other) {

            if (other == null)
                throw new IllegalArgumentException("Other quantity cannot be null");

            if (!unit.getClass().equals(other.unit.getClass()))
                throw new IllegalArgumentException("Different measurement categories");

            if (other.value == 0)
                throw new ArithmeticException("Division by zero");

            double base1 = unit.toBase(value);
            double base2 = other.unit.toBase(other.value);

            return base1 / base2;
        }

        // ----------- HELPERS -----------

        private void validate(Quantity<U> other, U targetUnit) {

            if (other == null)
                throw new IllegalArgumentException("Other quantity cannot be null");

            if (targetUnit == null)
                throw new IllegalArgumentException("Target unit cannot be null");

            if (!unit.getClass().equals(other.unit.getClass()))
                throw new IllegalArgumentException("Different measurement categories");
        }

        private double round(double value) {
            return Math.round(value * 100.0) / 100.0;
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }
    }

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        System.out.println("===== SUBTRACTION =====");

        // Implicit target unit
        System.out.println(
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(6.0, LengthUnit.INCHES))
        ); // 9.5 FEET

        // Explicit target unit
        System.out.println(
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(6.0, LengthUnit.INCHES), LengthUnit.INCHES)
        ); // 114 INCHES

        // Negative result
        System.out.println(
                new Quantity<>(5.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(10.0, LengthUnit.FEET))
        );

        // Zero result
        System.out.println(
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(120.0, LengthUnit.INCHES))
        );

        // Weight
        System.out.println(
                new Quantity<>(10.0, WeightUnit.KILOGRAM)
                        .subtract(new Quantity<>(5000.0, WeightUnit.GRAM))
        );

        // Volume
        System.out.println(
                new Quantity<>(5.0, VolumeUnit.LITRE)
                        .subtract(new Quantity<>(500.0, VolumeUnit.MILLILITRE))
        );

        System.out.println("\n===== DIVISION =====");

        System.out.println(
                new Quantity<>(10.0, LengthUnit.FEET)
                        .divide(new Quantity<>(2.0, LengthUnit.FEET))
        ); // 5

        System.out.println(
                new Quantity<>(24.0, LengthUnit.INCHES)
                        .divide(new Quantity<>(2.0, LengthUnit.FEET))
        ); // 1

        System.out.println(
                new Quantity<>(5.0, VolumeUnit.LITRE)
                        .divide(new Quantity<>(10.0, VolumeUnit.LITRE))
        ); // 0.5

        System.out.println(
                new Quantity<>(2000.0, WeightUnit.GRAM)
                        .divide(new Quantity<>(1.0, WeightUnit.KILOGRAM))
        ); // 2

        // -------- ERROR CASE (uncomment to test) --------
        // new Quantity<>(10.0, LengthUnit.FEET).divide(new Quantity<>(0.0, LengthUnit.FEET));
        // new Quantity<>(10.0, LengthUnit.FEET).subtract(null);
        // new Quantity<>(10.0, LengthUnit.FEET).subtract(new Quantity<>(5.0, WeightUnit.KILOGRAM));
    }
}