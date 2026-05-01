// Static utility class (Nested) for fare calculation
class FareCalculator {
    public static double calculateFarePerKm(String busType) {
        switch (busType.toLowerCase()) {
            case "ac": return 5.0;
            case "express": return 4.0;
            case "ev": return 3.0;
            case "sleeperac": return 6.0;
            default: return 3.0;
        }
    }
}