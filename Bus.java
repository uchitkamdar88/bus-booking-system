import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Bus
class Bus {
    private String busNumber;
    private String type;
    private int totalSeats;
    private int availableSeats;
    private Route route;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private Seat[] seats;

    public Bus(String busNumber, String type, int totalSeats) {
        this.busNumber = busNumber;
        this.type = type;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.seats = new Seat[totalSeats];
        for (int i = 0; i < totalSeats; i++) {
            this.seats[i] = new Seat(i + 1);
        }
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = LocalTime.parse(departureTime, DateTimeFormatter.ofPattern("HH:mm"));
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = LocalTime.parse(arrivalTime, DateTimeFormatter.ofPattern("HH:mm"));
    }

    public String getBusNumber() { return busNumber; }
    public String getType() { return type; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public Route getRoute() { return route; }
    public LocalTime getDepartureTime() { return departureTime; }
    public LocalTime getArrivalTime() { return arrivalTime; }
    public Seat[] getSeats() { return seats; }

    public void showBusInfo() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("BUS INFORMATION");
        System.out.println("--------------------------------------------------");
        System.out.println("Bus Number     : " + busNumber);
        System.out.println("Type           : " + type);
        System.out.println("Total Seats    : " + totalSeats);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("Departure Time : " + departureTime);
        System.out.println("Arrival Time   : " + arrivalTime);
        if (route != null) {
            System.out.println("Route          : " + route.getStart() + " -> " + route.getEnd());
            System.out.println("Stops          : " + String.join(", ", route.getStops()));
            System.out.println("Distance       : " + route.getDistanceKm() + " km");
        }
        System.out.println("--------------------------------------------------");
    }

    public boolean isSeatBooked(int seatNumber) {
        if (seatNumber < 1 || seatNumber > totalSeats) return true; 
        return seats[seatNumber - 1].isBooked();
    }

    public boolean markSeatBooked(int seatNumber) {
        if (seatNumber < 1 || seatNumber > totalSeats) return false;
        if (seats[seatNumber - 1].isBooked()) return false;
        seats[seatNumber - 1].setBooked(true);
        if (availableSeats > 0) availableSeats--;
        return true;
    }

    public boolean markSeatCancelled(int seatNumber) {
        if (seatNumber < 1 || seatNumber > totalSeats) return false;
        if (!seats[seatNumber - 1].isBooked()) return false;
        seats[seatNumber - 1].setBooked(false);
        if (availableSeats < totalSeats) availableSeats++;
        return true;
    }

    public void resetAllSeats() {
        for (Seat s : seats) s.setBooked(false);
        this.availableSeats = this.totalSeats;
    }

    public int[] getAvailableSeatNumbers() {
        int count = 0;
        for (Seat s : seats) {
            if (!s.isBooked()) count++;
        }
        
        int[] availableSeats = new int[count];
        int index = 0;
        for (Seat s : seats) {
            if (!s.isBooked()) {
                availableSeats[index++] = s.getSeatNumber();
            }
        }
        return availableSeats;
    }

    public void showSeatLayout() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("SEAT LAYOUT - Bus " + busNumber);
        System.out.println("--------------------------------------------------");
        System.out.println("X = Booked, O = Available");
        System.out.println();
        
        int seatsPerRow = 4;
        for (int i = 0; i < totalSeats; i += seatsPerRow) {
            for (int j = 0; j < seatsPerRow && (i + j) < totalSeats; j++) {
                int seatNum = i + j + 1;
                String status = seats[i + j].isBooked() ? "X" : "O";
                System.out.printf("%2d%s ", seatNum, status);
                if (j == 1) System.out.print("  "); 
            }
            System.out.println();
        }
        System.out.println("--------------------------------------------------");
    }
}