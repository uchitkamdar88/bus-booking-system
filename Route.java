// ROUTE
class Route {
    private String start;
    private String end;
    private String[] stops;
    private double distanceKm;

    public Route(String start, String end, String[] stops, double distanceKm) {
        this.start = start;
        this.end = end;
        this.stops = stops;
        this.distanceKm = distanceKm;
    }

    public String getStart() { return start; }
    public String getEnd() { return end; }
    public String[] getStops() { return stops; }
    public double getDistanceKm() { return distanceKm; }

    public void showRouteInfo() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("ROUTE INFO");
        System.out.println("--------------------------------------------------");
        System.out.println("Route   : " + start + " -> " + end);
        System.out.println("Stops   : " + String.join(" -> ", stops));
        System.out.println("Distance: " + distanceKm + " km");
        System.out.println("--------------------------------------------------");
    }
}