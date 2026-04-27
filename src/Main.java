package FeetMeasurementEquality;
class FeetMeasurementEquality {

    public static boolean areFeetEqual(double measurement1, double measurement2) {
        return measurement1 == measurement2;
    }

    public static void main(String[] args) {
        double foot1 = 1.0;
        double foot2 = 1.0;

        boolean result = areFeetEqual(foot1, foot2);

        System.out.println("Input: " + foot1 + " ft and " + foot2 + " ft");
        System.out.println("Output: Equal (" + result + ")");
    }
}

