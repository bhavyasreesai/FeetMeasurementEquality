package FeetMeasurementEquality;
 class QuantityMeasurementApp {

    // =========================
    // 1. IMeasurable Interface
    // =========================
    interface IMeasurable {
        double getConversionFactor();

        default double convertToBaseUnit(double value) {
            return value * getConversionFactor();
        }

        default double convertFromBaseUnit(double baseValue) {
            return baseValue / getConversionFactor();
        }

        String getUnitName();
    }

    // =========================
    // 2. LengthUnit Enum
    // =========================
    enum LengthUnit implements IMeasurable {
        FEET(0.3048),
        INCHES(0.0254),
        YARDS(0.9144),
        CENTIMETERS(0.01);

        private final double factor;

        LengthUnit(double factor) {
            this.factor = factor;
        }

        public double getConversionFactor() {
            return factor;
        }

        public String getUnitName() {
            return name();
        }
    }

    // =========================
    // 3. WeightUnit Enum
    // =========================
    enum WeightUnit implements IMeasurable {
        KILOGRAM(1.0),
        GRAM(0.001),
        TONNE(1000.0);

        private final double factor;

        WeightUnit(double factor) {
            this.factor = factor;
        }

        public double getConversionFactor() {
            return factor;
        }

        public String getUnitName() {
            return name();
        }
    }

    // =========================
    // 4. ✅ NEW: VolumeUnit Enum (UC11)
    // =========================
    enum VolumeUnit implements IMeasurable {
        LITRE(1.0),
        MILLILITRE(0.001),
        GALLON(3.78541);

        private final double factor;

        VolumeUnit(double factor) {
            this.factor = factor;
        }

        public double getConversionFactor() {
            return factor;
        }

        public String getUnitName() {
            return name();
        }
    }

    // =========================
    // 5. Generic Quantity Class
    // =========================
    static class Quantity<U extends IMeasurable> {

        private final double value;
        private final U unit;

        public Quantity(double value, U unit) {
            if (unit == null)
                throw new IllegalArgumentException("Unit cannot be null");

            if (!Double.isFinite(value))
                throw new IllegalArgumentException("Invalid value");

            this.value = value;
            this.unit = unit;
        }

        private double toBase() {
            return unit.convertToBaseUnit(value);
        }

        public Quantity<U> convertTo(U targetUnit) {
            double base = toBase();
            double converted = targetUnit.convertFromBaseUnit(base);
            return new Quantity<>(round(converted), targetUnit);
        }

        public Quantity<U> add(Quantity<U> other) {
            return add(other, this.unit);
        }

        public Quantity<U> add(Quantity<U> other, U targetUnit) {
            ensureSameCategory(other);

            double sumBase = this.toBase() + other.toBase();
            double result = targetUnit.convertFromBaseUnit(sumBase);

            return new Quantity<>(round(result), targetUnit);
        }

        private void ensureSameCategory(Quantity<U> other) {
            if (!this.unit.getClass().equals(other.unit.getClass())) {
                throw new IllegalArgumentException("Different categories not allowed");
            }
        }

        private double round(double val) {
            return Math.round(val * 100.0) / 100.0;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Quantity<?> other)) return false;

            if (!this.unit.getClass().equals(other.unit.getClass()))
                return false;

            return Double.compare(this.toBase(), other.toBase()) == 0;
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(toBase(), unit.getClass());
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit.getUnitName() + ")";
        }
    }

    // =========================
    // 6. Generic Demo Methods
    // =========================
    public static <U extends IMeasurable> void demonstrateEquality(
            Quantity<U> q1, Quantity<U> q2) {

        System.out.println(q1 + " == " + q2 + " → " + q1.equals(q2));
    }

    public static <U extends IMeasurable> void demonstrateConversion(
            Quantity<U> q, U target) {

        System.out.println(q + " → " + q.convertTo(target));
    }

    public static <U extends IMeasurable> void demonstrateAddition(
            Quantity<U> q1, Quantity<U> q2, U target) {

        System.out.println(q1 + " + " + q2 + " = " + q1.add(q2, target));
    }

    // =========================
    // 7. Main Method (UC11 Added)
    // =========================
    public static void main(String[] args) {

        // 🔹 Length
        Quantity<LengthUnit> l1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> l2 = new Quantity<>(12.0, LengthUnit.INCHES);

        demonstrateEquality(l1, l2);
        demonstrateConversion(l1, LengthUnit.INCHES);
        demonstrateAddition(l1, l2, LengthUnit.FEET);

        System.out.println();

        // 🔹 Weight
        Quantity<WeightUnit> w1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(1000.0, WeightUnit.GRAM);

        demonstrateEquality(w1, w2);
        demonstrateConversion(w1, WeightUnit.GRAM);
        demonstrateAddition(w1, w2, WeightUnit.KILOGRAM);

        System.out.println();

        // 🔹 ✅ Volume (UC11)
        Quantity<VolumeUnit> v1 = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> v2 = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> v3 = new Quantity<>(1.0, VolumeUnit.GALLON);

        // Equality
        demonstrateEquality(v1, v2);   // true
        demonstrateEquality(v1, v3);   // approx true

        System.out.println();

        // Conversion
        demonstrateConversion(v1, VolumeUnit.MILLILITRE);
        demonstrateConversion(v3, VolumeUnit.LITRE);

        System.out.println();

        // Addition
        demonstrateAddition(v1, v2, VolumeUnit.LITRE);
        demonstrateAddition(v1, v3, VolumeUnit.MILLILITRE);

        System.out.println();

        // 🔹 Cross-category check
        System.out.println("Cross-category:");
        System.out.println(v1.equals(l1)); // false
    }
}