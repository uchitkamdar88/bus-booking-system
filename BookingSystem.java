import java.util.Arrays;

// BOOKING SYSTEM
class BookingSystem {
    private Bus[] buses;
    private int busCount;
    private Ticket[] tickets;
    private int ticketCount;
    private static final int INITIAL_CAPACITY = 10;

    static {
        System.out.println("--------------------------------------------------");
        System.out.println("BUS BOOKING SYSTEM STARTED");
        System.out.println("--------------------------------------------------");
    }

    public BookingSystem() {
        this.buses = new Bus[INITIAL_CAPACITY];
        this.tickets = new Ticket[INITIAL_CAPACITY];
        this.busCount = 0;
        this.ticketCount = 0;
        
        addDefaultBuses();
    }

    private void addDefaultBuses() {
        // Bus 1
        ACBus bus1 = new ACBus("AC101", 40);
        String[] stops1 = {"Than", "Surendranagar", "Viramgam"};
        bus1.setRoute(new Route("Rajkot", "Ahmedabad", stops1, 214));
        bus1.setDepartureTime("13:10");
        bus1.setArrivalTime("12:45");
        addBus(bus1);

        // Bus 2
        ExpressBus bus2 = new ExpressBus("EXP102", 35);
        String[] stops2 = {"Paddhari", "Dhrol"};
        bus2.setRoute(new Route("Rajkot", "Jamnagar", stops2, 91));
        bus2.setDepartureTime("14:30");
        bus2.setArrivalTime("15:00");
        addBus(bus2);

        // Bus 3
        SleeperACBus bus3 = new SleeperACBus("SLP103", 30);
        String[] stops3 = {"Atkot", "Babra"};
        bus3.setRoute(new Route("Rajkot", "Bhavnagar", stops3, 175));
        bus3.setDepartureTime("09:00");
        bus3.setArrivalTime("11:00");
        addBus(bus3);

        // Bus 4
        EVBus bus4 = new EVBus("EV104", 25);
        String[] stops4 = {"Ahmedabad", "Gandhinagar"};
        bus4.setRoute(new Route("Rajkot", "Vadodara", stops4, 285));
        bus4.setDepartureTime("14:00");
        bus4.setArrivalTime("13:15");
        addBus(bus4);
    }

    private void ensureBusCapacity() {
        if (busCount >= buses.length) {
            Bus[] newBuses = new Bus[buses.length * 2];
            for (int i = 0; i < buses.length; i++) {
                newBuses[i] = buses[i];
            }
            buses = newBuses;
        }
    }

    private void ensureTicketCapacity() {
        if (ticketCount >= tickets.length) {
            Ticket[] newTickets = new Ticket[tickets.length * 2];
            for (int i = 0; i < tickets.length; i++) {
                newTickets[i] = tickets[i];
            }
            tickets = newTickets;
        }
    }

    public void addBus(Bus bus) {
        ensureBusCapacity();
        buses[busCount++] = bus;
    }

    public void showBuses() {
        if (busCount == 0) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("NO BUSES AVAILABLE");
            System.out.println("--------------------------------------------------");
            return;
        }
        System.out.println("\n--------------------------------------------------");
        System.out.println("AVAILABLE BUSES");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < busCount; i++) {
            buses[i].showBusInfo();
        }
    }

    public void showBusesCompact() {
        if (busCount == 0) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("NO BUSES AVAILABLE");
            System.out.println("--------------------------------------------------");
            return;
        }
        
        System.out.println("\n==================================================================================================================");
        System.out.println("                                              AVAILABLE BUSES                                                      ");
        System.out.println("==================================================================================================================");
        System.out.printf("| %-8s | %-4s | %-20s | %-12s | %-6s | %-8s | %-8s | %-12s |\n", 
            "BUS ID", "No", "Route", "Type", "Dist", "Dep", "Arr", "Seats:Total");
        System.out.println("==================================================================================================================");
        
        for (int i = 0; i < busCount; i++) {
            Bus bus = buses[i];
            if (bus.getRoute() != null) {
                String route = bus.getRoute().getStart() + " -> " + bus.getRoute().getEnd();
                // It can short route name for spacing
                if (route.length() > 20) {
                    route = route.substring(0, 17) + "...";
                }
                
                System.out.printf("| %-8s | %-4s | %-20s | %-12s | %-6s | %-8s | %-8s | %3d :%-3d   |\n",
                    bus.getBusNumber(),
                    (i + 101),
                    route,
                    bus.getType(),
                    (int)bus.getRoute().getDistanceKm() + "km",
                    bus.getDepartureTime(),
                    bus.getArrivalTime(),
                    bus.getAvailableSeats(),
                    bus.getTotalSeats());
            }
        }
        System.out.println("==================================================================================================================");
        System.out.println("Total Buses Available: " + busCount);
        System.out.println("==================================================================================================================");
    }

    public void showBusesByRoute(String start, String end) {
        boolean found = false;
        System.out.println("\n--------------------------------------------------");
        System.out.println("BUSES FROM " + start + " TO " + end);
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < busCount; i++) {
            if (buses[i].getRoute() != null && 
                buses[i].getRoute().getStart().equalsIgnoreCase(start) && 
                buses[i].getRoute().getEnd().equalsIgnoreCase(end)) {
                buses[i].showBusInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("NO BUSES FOUND FOR ROUTE");
            System.out.println("--------------------------------------------------");
        }
    }

    public Ticket bookTicket(Passenger p, Bus bus, int[] seatNumbers, double fare) {
        int booked = 0;
        for (int sn : seatNumbers) {
            boolean ok = bus.markSeatBooked(sn);
            if (ok) booked++;
        }
        if (booked == 0) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("NO SEATS BOOKED!");
            System.out.println("--------------------------------------------------");
            return null;
        } else {
            System.out.println("\n--------------------------------------------------");
            System.out.println("BOOKING SUCCESSFUL");
            System.out.println("--------------------------------------------------");
            System.out.println("Seats Booked: " + booked);
            System.out.println("--------------------------------------------------");
            Ticket ticket = new Ticket(p, bus, seatNumbers, fare);
            ensureTicketCapacity();
            tickets[ticketCount++] = ticket;
            return ticket;
        }
    }

    public Bus findBusByNumber(String busNumber) {
        for (int i = 0; i < busCount; i++) {
            if (buses[i].getBusNumber().equalsIgnoreCase(busNumber)) {
                return buses[i];
            }
        }
        return null;
    }

    public Ticket findTicketById(String ticketId) {
        for (int i = 0; i < ticketCount; i++) {
            if (tickets[i].getTicketId().equalsIgnoreCase(ticketId)) {
                return tickets[i];
            }
        }
        return null;
    }

    public void showMyBookings(String passengerEmail) {
        boolean found = false;
        System.out.println("\n--------------------------------------------------");
        System.out.println("YOUR BOOKINGS");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < ticketCount; i++) {
            if (tickets[i].getPassenger().getEmail().equalsIgnoreCase(passengerEmail)) {
                tickets[i].showTicket();
                found = true;
            }
        }
        if (!found) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("NO BOOKINGS FOUND");
            System.out.println("--------------------------------------------------");
        }
    }

    public void showAllBookings() {
        if (ticketCount == 0) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("NO BOOKINGS IN SYSTEM");
            System.out.println("--------------------------------------------------");
            return;
        }
        
        System.out.println("\n====================================================================================================================================================");
        System.out.println("                                                                 ALL SYSTEM BOOKINGS                                                                 ");
        System.out.println("====================================================================================================================================================");
        System.out.printf("| %-7s | %-11s | %-8s | %-8s | %-14s | %-5s | %-7s | %-8s |\n", 
            "Ticket ID", "Passenger Name", "Contact", "Bus No", "Route", "Seats", "Fare", "Status");
        System.out.println("====================================================================================================================================================");
        
        int confirmedCount = 0;
        int cancelledCount = 0;
        double totalRevenue = 0;
        
        for (int i = 0; i < ticketCount; i++) {
            Ticket ticket = tickets[i];
            Passenger passenger = ticket.getPassenger();
            Bus bus = ticket.getBus();
            
            String route = "N/A";
            if (bus.getRoute() != null) {
                route = bus.getRoute().getStart() + "->" + bus.getRoute().getEnd();
                if (route.length() > 15) {
                    route = route.substring(0, 12) + "...";
                }
            }
            
            String seats = Arrays.toString(ticket.getSeats());
            if (seats.length() > 8) {
                seats = seats.substring(0, 5) + "...";
            }
            
            String status = ticket.isCancelled() ? "CANCELLED" : "CONFIRMED";
            
            System.out.printf("| %-7s | %-11s | %-8s | %-8s | %-14s | %-5s | Rs.%-7.2f | %-8s |\n",
                ticket.getTicketId(),
                passenger.getName().length() > 20 ? passenger.getName().substring(0, 17) + "..." : passenger.getName(),
                passenger.getContactNumber(),
                bus.getBusNumber(),
                route,
                seats,
                ticket.getFare(),
                status);
            
            if (ticket.isCancelled()) {
                cancelledCount++;
            } else {
                confirmedCount++;
                if (ticket.getFare() > 0) {
                    totalRevenue += ticket.getFare();
                }
            }
        }
        
        System.out.println("====================================================================================================================================================");
        
        // Display summary
        System.out.println("\nBOOKING SUMMARY:");
        System.out.println("Total Bookings : " + ticketCount);
        System.out.println("Confirmed      : " + confirmedCount);
        System.out.println("Cancelled      : " + cancelledCount);
        System.out.println("Total Revenue  : Rs. " + totalRevenue);
        System.out.println("====================================================================================================================================================");
    }

    public void deleteBus(String busNumber) {
        for (int i = 0; i < busCount; i++) {
            if (buses[i].getBusNumber().equalsIgnoreCase(busNumber)) {
                for (int j = i; j < busCount - 1; j++) {
                    buses[j] = buses[j + 1];
                }
                buses[--busCount] = null;
                System.out.println("\n--------------------------------------------------");
                System.out.println("BUS DELETED");
                System.out.println("--------------------------------------------------");
                System.out.println("Bus Number: " + busNumber);
                System.out.println("--------------------------------------------------");
                return;
            }
        }
        System.out.println("\n--------------------------------------------------");
        System.out.println("BUS NOT FOUND!");
        System.out.println("--------------------------------------------------");
    }

    public int getBusCount() { return busCount; }
    public int getTicketCount() { return ticketCount; }
}