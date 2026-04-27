package FeetMeasurementEquality;
 class MeasurementEquality {

    // Compare inches
    public static boolean areInchesEqual(double inch1, double inch2) {
        return inch1 == inch2;
    }

    // Compare feet
    public static boolean areFeetEqual(double foot1, double foot2) {
        return foot1 == foot2;
    }

    public static void main(String[] args) {
        // Example 1: Inches
        double inch1 = 1.0;
        double inch2 = 1.0;
        boolean inchResult = areInchesEqual(inch1, inch2);
        System.out.println("Input: " + inch1 + " inch and " + inch2 + " inch");
        System.out.println("Output: Equal (" + inchResult + ")");

        // Example 2: Feet
        double foot1 = 1.0;
        double foot2 = 1.0;
        boolean footResult = areFeetEqual(foot1, foot2);
        System.out.println("Input: " + foot1 + " ft and " + foot2 + " ft");
        System.out.println("Output: Equal (" + footResult + ")");
    }
}
