import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

// MAIN
public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static BookingSystem bookingSystem = new BookingSystem();
    private static int paymentCounter = 1000;
    
    // Final Variable for Login Credentials
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "Admin@123";
    
    private static Thread dateTimeThread;
    private static volatile boolean keepRunning = true;

    public static void main(String[] args) {
        startDateTimeThread();
        
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = getIntInput();

            switch (choice) {
                case 1: adminMenu(); break;
                case 2: userMenu(); break;
                case 3: 
                    System.out.println("\n--------------------------------------------------");
                    System.out.println("Thank you! Have a safe journey");
                    System.out.println("--------------------------------------------------");
                    running = false;
                    break;
                default: 
                    System.out.println("\n--------------------------------------------------");
                    System.out.println("INVALID CHOICE!");
                    System.out.println("--------------------------------------------------");
            }
        }
        
        stopDateTimeThread();
        sc.close();
    }
    
    private static void startDateTimeThread() {
        dateTimeThread = new Thread(() -> {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            
            while (keepRunning) {
                try {
                    // Display current date and time
                    String currentDateTime = LocalDateTime.now().format(formatter);
                    System.out.println("\n[SYSTEM TIME] Current Date & Time: " + currentDateTime);
                    
                    // 600000 milliseconds = 10 minutes
                    Thread.sleep(600000); 
                    
                } catch (InterruptedException e) {
                    break;
                } catch (Exception e) {
                    System.out.println("Error in DateTime thread: " + e.getMessage());
                }
            }
        });
        
        dateTimeThread.setDaemon(true); 
        dateTimeThread.setName("DateTimeDisplayThread");
        dateTimeThread.start();        
    }
    
    // Method to stop the date-time thread
    private static void stopDateTimeThread() {
        keepRunning = false;
        if (dateTimeThread != null && dateTimeThread.isAlive()) {
            dateTimeThread.interrupt();
            try {
                dateTimeThread.join(1000); 
            } catch (InterruptedException e) {
                System.out.println("Error stopping DateTime thread");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("BUS BOOKING SYSTEM");
        System.out.println("--------------------------------------------------");
        System.out.println("1. Admin Login");
        System.out.println("2. User Menu");
        System.out.println("3. Exit");
        System.out.println("--------------------------------------------------");
        System.out.print("Enter your Choice: ");
    }

    private static void adminMenu() {
        System.out.print("Enter Admin Username: ");
        String uname = sc.nextLine();
        
        if (!uname.equalsIgnoreCase(ADMIN_USERNAME)) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("INVALID USERNAME!");
            System.out.println("--------------------------------------------------");
            return;
        }
        
        System.out.print("Enter Admin Password: ");
        String pwd = sc.nextLine();
        
        if (!pwd.equals(ADMIN_PASSWORD)) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("INVALID PASSWORD!");
            System.out.println("--------------------------------------------------");
            return;
        }

        Admin currentAdmin = new Admin("Uchit Kamdar", "uchit08@gmail.com");
        System.out.println("\n--------------------------------------------------");
        System.out.println("WELCOME, " + currentAdmin.getName() + "!");
        System.out.println("Email: " + currentAdmin.getEmail());
        System.out.println("--------------------------------------------------");

        boolean adminRunning = true;
        while (adminRunning) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("ADMIN DASHBOARD");
            System.out.println("--------------------------------------------------");
            System.out.println("1. Add New Bus");
            System.out.println("2. View All Buses");
            System.out.println("3. Update Bus Details");
            System.out.println("4. Delete Bus");
            System.out.println("5. View All Bookings");
            System.out.println("6. Logout");
            System.out.println("--------------------------------------------------");
            System.out.print("Enter your choice: ");
            int adminChoice = getIntInput();

            switch (adminChoice) {
                case 1: addNewBus(); break;
                case 2: bookingSystem.showBusesCompact(); break;
                case 3: updateBusDetails(); break;
                case 4: deleteBus(); break;
                case 5: viewAllBookings(); break;
                case 6: 
                    System.out.println("\n--------------------------------------------------");
                    System.out.println("LOGGING OUT...");
                    System.out.println("--------------------------------------------------");
                    adminRunning = false;
                    break;
                default: 
                    System.out.println("\n--------------------------------------------------");
                    System.out.println("INVALID CHOICE!");
                    System.out.println("--------------------------------------------------");
            }
        }
    }

    private static void userMenu() {
        boolean userRunning = true;
        while (userRunning) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("PASSENGER MENU");
            System.out.println("--------------------------------------------------");
            System.out.println("1. View Available Buses");
            System.out.println("2. Search Bus by Route");
            System.out.println("3. Book Ticket");
            System.out.println("4. Make Payment for Unpaid Tickets");
            System.out.println("5. Cancel Ticket");
            System.out.println("6. View My Bookings");
            System.out.println("7. Back to Main Menu");
            System.out.println("--------------------------------------------------");
            System.out.print("Enter your choice: ");
            int userChoice = getIntInput();

            switch (userChoice) {
                case 1: 
                    bookingSystem.showBusesCompact();
                    break;
                case 2: searchBusByRoute(); break;
                case 3: bookTicket(); break;
                case 4: makePayment(); break;
                case 5: cancelTicket(); break;
                case 6: viewMyBookings(); break;
                case 7: 
                    System.out.println("\n--------------------------------------------------");
                    System.out.println("RETURNING TO MAIN MENU...");
                    System.out.println("--------------------------------------------------");
                    userRunning = false;
                    break;
                default: 
                    System.out.println("\n--------------------------------------------------");
                    System.out.println("INVALID CHOICE!");
                    System.out.println("--------------------------------------------------");
            }
        }
    }

    private static void viewAllBookings() {
        bookingSystem.showAllBookings();
    }

    private static void addNewBus() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("ADDING NEW BUS");
        System.out.println("--------------------------------------------------");
        
        System.out.print("Enter Bus Number: ");
        String busNo = sc.nextLine();
        
        // Check if bus ID already exists
        Bus existingBus = bookingSystem.findBusByNumber(busNo);
        if (existingBus != null) {
            try {
                throw new UchitException("Bus ID '" + busNo + "' already exists! Please use a different bus number.");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return;
            }
        }
        
        System.out.print("Enter Bus Type (AC, Express, EV, SleeperAC): ");
        String busType = sc.nextLine();
        System.out.print("Enter Total Seats: ");
        int seats = getIntInput();
        System.out.print("Enter Starting Point: ");
        String start = sc.nextLine();
        System.out.print("Enter Destination: ");
        String end = sc.nextLine();
        System.out.print("Enter Stops (comma separated): ");
        String stopsLine = sc.nextLine().trim();
        String[] stops = stopsLine.isEmpty() ? new String[0] : stopsLine.split(",");
        for (int i = 0; i < stops.length; i++) {
            stops[i] = stops[i].trim();
        }
        System.out.print("Enter Distance (km): ");
        double distance = getDoubleInput();
        System.out.print("Enter Departure Time (HH:mm): ");
        String departureTime = sc.nextLine();
        System.out.print("Enter Arrival Time (HH:mm): ");
        String arrivalTime = sc.nextLine();

        Bus newBus;
        switch (busType.toLowerCase()) {
            case "ac": newBus = new ACBus(busNo, seats); break;
            case "express": newBus = new ExpressBus(busNo, seats); break;
            case "ev": newBus = new EVBus(busNo, seats); break;
            case "sleeperac": newBus = new SleeperACBus(busNo, seats); break;
            default: 
                System.out.println("\n--------------------------------------------------");
                System.out.println("INVALID BUS TYPE!");
                System.out.println("Defaulting to EV Bus");
                System.out.println("--------------------------------------------------");
                newBus = new EVBus(busNo, seats);
        }

        newBus.setRoute(new Route(start, end, stops, distance));
        newBus.setDepartureTime(departureTime);
        newBus.setArrivalTime(arrivalTime);
        bookingSystem.addBus(newBus);
        
        System.out.println("\n--------------------------------------------------");
        System.out.println("BUS ADDED!");
        System.out.println("--------------------------------------------------");
        System.out.println("Bus Number : " + busNo);
        System.out.println("Type       : " + busType);
        System.out.println("Total Buses: " + bookingSystem.getBusCount());
        System.out.println("--------------------------------------------------");
    }

    private static void updateBusDetails() {
        System.out.print("Enter Bus Number to update: ");
        String busNo = sc.nextLine();
        Bus bus = bookingSystem.findBusByNumber(busNo);
        if (bus == null) {
            try {
                throw new UchitException("Bus '" + busNo + "' not found in the system!");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return;
            }
        }

        System.out.println("Current bus details:");
        bus.showBusInfo();
            
        System.out.print("Enter new Starting Point (or press enter to keep current): ");
        String start = sc.nextLine();
        System.out.print("Enter new Destination (or press enter to keep current): ");
        String end = sc.nextLine();
        System.out.print("Enter new Stops (comma separated, or press enter to keep current): ");
        String stopsLine = sc.nextLine().trim();
        System.out.print("Enter new Distance (km, or 0 to keep current): ");
        double distance = getDoubleInput();
        System.out.print("Enter new Departure Time (HH:mm, or press enter to keep current): ");
        String newDeparture = sc.nextLine();
        System.out.print("Enter new Arrival Time (HH:mm, or press enter to keep current): ");
        String newArrival = sc.nextLine();

        // Get current route, if values is not changed
        Route currentRoute = bus.getRoute();
        String currentStart = currentRoute != null ? currentRoute.getStart() : "";
        String currentEnd = currentRoute != null ? currentRoute.getEnd() : "";
        String[] currentStops = currentRoute != null ? currentRoute.getStops() : new String[0];
        double currentDistance = currentRoute != null ? currentRoute.getDistanceKm() : 0;

        if (!start.isEmpty() || !end.isEmpty()) {
            String actualStart = start.isEmpty() ? currentStart : start;
            String actualEnd = end.isEmpty() ? currentEnd : end;
                
            String[] stops;
            if (!stopsLine.isEmpty()) {
                stops = stopsLine.split(",");
                for (int i = 0; i < stops.length; i++) {
                    stops[i] = stops[i].trim();
                } 
            } else {
                stops = currentStops;
            }
                
            double actualDistance = distance > 0 ? distance : currentDistance;
                
            Route newRoute = new Route(actualStart, actualEnd, stops, actualDistance);
            bus.setRoute(newRoute);
        }
            
        if (!newDeparture.isEmpty()) {
            bus.setDepartureTime(newDeparture);
        }
        if (!newArrival.isEmpty()) {
            bus.setArrivalTime(newArrival);
        }

        System.out.println("\n--------------------------------------------------");
        System.out.println("BUS UPDATED SUCCESSFULLY!");
        System.out.println("--------------------------------------------------");
            
        System.out.println("Updated bus details:");
        bus.showBusInfo();
    }

    private static void deleteBus() {
        System.out.print("Enter Bus Number to delete: ");
        String busNo = sc.nextLine();
        Bus bus = bookingSystem.findBusByNumber(busNo);
        if (bus == null) {
            try {
                throw new UchitException("Bus '" + busNo + "' not found! Cannot delete.");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return;
            }
        }
        
        System.out.print("Are you sure you want to delete bus " + busNo + "? (yes/no): ");
        String confirm = sc.nextLine();
        if (confirm.equalsIgnoreCase("yes")) {
            bookingSystem.deleteBus(busNo);
        } else {
            System.out.println("\n--------------------------------------------------");
            System.out.println("DELETION CANCELLED");
            System.out.println("--------------------------------------------------");
        }
    }

    private static void searchBusByRoute() {
        System.out.print("Enter Starting Point: ");
        String start = sc.nextLine();
        System.out.print("Enter Destination: ");
        String end = sc.nextLine();
        bookingSystem.showBusesByRoute(start, end);
    }

    private static void bookTicket() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("BOOK TICKET");
        System.out.println("--------------------------------------------------");
        
        bookingSystem.showBusesCompact();
        System.out.print("Enter Bus Number you want to book: ");
        String busNum = sc.nextLine();

        Bus selectedBus = bookingSystem.findBusByNumber(busNum);
        if (selectedBus == null) {
            try {
                throw new UchitException("Bus '" + busNum + "' not found! Please check the bus number.");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return;
            }
        }

        // for seat layout
        selectedBus.showSeatLayout();

        // to get passenger details
        Passenger passenger = getPassengerDetails();
        if (passenger == null) return;

        // for set the journey details
        LocalDateTime journeyDateTime = setJourneyDetails(selectedBus);
        passenger.setJourneyDateTime(journeyDateTime);

        // for select seats
        int[] seatNumbers = selectSeats(selectedBus);
        if (seatNumbers == null) return;
        passenger.setSeatNumbers(seatNumbers);

        // for calculate fare
        double totalFare = calculateFare(selectedBus, seatNumbers.length);

        // for book ticket
        Ticket ticket = bookingSystem.bookTicket(passenger, selectedBus, seatNumbers, totalFare);
        if (ticket != null) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("BOOKING CONFIRMED!");
            System.out.println("Please make payment to complete booking");
            System.out.println("--------------------------------------------------");
            ticket.showTicket();
            System.out.println("Thank you! Have a safe journey");
        }
    }

    private static Passenger getPassengerDetails() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("PASSENGER DETAILS");
        System.out.println("--------------------------------------------------");
        
        System.out.print("Enter your Name: ");
        String pname = sc.nextLine();
        
        if (pname.trim().isEmpty()) {
            try {
                throw new UchitException("Name cannot be empty! Please enter your name.");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return null;
            }
        }
        
        System.out.print("Enter your Email: ");
        String pemail = sc.nextLine();
        System.out.print("Enter your Gender (Male/Female/Other): ");
        String gender = sc.nextLine();

        int age;
        while (true) {
            System.out.print("Enter your Age: ");
            try {
                age = getIntInput();
                if (age < 1 || age > 120) {
                    throw new UchitException("Age must be between 1 and 120 years.");
                }
                break;
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                System.out.print("Please enter a valid age: ");
            }
        }

        String contact;
        while (true) {
            System.out.print("Enter your Contact Number: ");
            contact = sc.nextLine().trim();
            if (contact.matches("\\d{10}")) break;
            try {
                throw new UchitException("Contact number must be exactly 10 digits!");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
            }
        }

        return new Passenger(pname, pemail, gender, age, contact);
    }

    private static LocalDateTime setJourneyDetails(Bus bus) {
        System.out.print("Enter Journey Date (dd-MM-yyyy): ");
        String journeyDateInput = sc.nextLine();
        LocalDate journeyDate;
        try {
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            journeyDate = LocalDate.parse(journeyDateInput, dateFormatter);
        } catch (Exception e) {
            System.out.println("Invalid date format. Setting to today's date.");
            journeyDate = LocalDate.now();
        }

        if (bus.getRoute() != null) {
            System.out.print("Enter Pickup Point " + bus.getRoute().getStart() + "): ");
            String pickup = sc.nextLine();
            if (!pickup.isEmpty()) {
            }
            System.out.print("Enter Drop Point " + bus.getRoute().getEnd() + "): ");
            String drop = sc.nextLine();
            if (!drop.isEmpty()) {
            }
        }

        return journeyDate.atTime(bus.getDepartureTime());
    }

    private static int[] selectSeats(Bus bus) {
        System.out.print("Enter number of seats to book: ");
        int seatCount = getIntInput();
        if (seatCount > bus.getAvailableSeats()) {
            try {
                throw new UchitException("Not enough seats! Available: " + bus.getAvailableSeats() + ", Requested: " + seatCount);
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return null;
            }
        }

        int[] seatNumbers = new int[seatCount];
        for (int i = 0; i < seatCount; i++) {
            while (true) {
                System.out.print("Enter seat number " + (i + 1) + ": ");
                int chosen = getIntInput();
                if (chosen < 1 || chosen > bus.getTotalSeats()) {
                    try {
                        throw new UchitException("Invalid seat number! Choose between 1 and " + bus.getTotalSeats());
                    } catch (UchitException e) {
                        System.out.println("\n" + e.getMessage());
                        continue;
                    }
                }
                if (bus.isSeatBooked(chosen)) {
                    try {
                        throw new UchitException("Seat " + chosen + " is already booked! Choose another seat.");
                    } catch (UchitException e) {
                        System.out.println("\n" + e.getMessage());
                        continue;
                    }
                }
                boolean duplicate = false;
                for (int j = 0; j < i; j++) {
                    if (seatNumbers[j] == chosen) {
                        duplicate = true;
                        break;
                    }
                }
                if (duplicate) {
                    try {
                        throw new UchitException("Seat " + chosen + " is already selected in this booking!");
                    } catch (UchitException e) {
                        System.out.println("\n" + e.getMessage());
                        continue;
                    }
                }
                seatNumbers[i] = chosen;
                break;
            }
        }
        return seatNumbers;
    }

    private static double calculateFare(Bus bus, int seatCount) {
        double farePerKm = FareCalculator.calculateFarePerKm(bus.getType());
        double totalFare;
        if (bus.getRoute() != null) {
            totalFare = bus.getRoute().getDistanceKm() * farePerKm * seatCount;
        } else {
            totalFare = 200.0 * seatCount;
        }
        System.out.println("\n--------------------------------------------------");
        System.out.println("FARE CALCULATION");
        System.out.println("--------------------------------------------------");
        System.out.println("Total Fare: Rs." + totalFare);
        System.out.println("--------------------------------------------------");
        return totalFare;
    }

    private static void makePayment() {
        System.out.print("Enter Ticket ID: ");
        String ticketId = sc.nextLine();
        Ticket ticket = bookingSystem.findTicketById(ticketId);
        if (ticket == null) {
            try {
                throw new UchitException("Ticket '" + ticketId + "' not found! Please check the ticket ID.");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return;
            }
        }

        if (ticket.isCancelled()) {
            try {
                throw new UchitException("Ticket '" + ticketId + "' has been cancelled! Cannot process payment.");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return;
            }
        }

        System.out.println("\n--------------------------------------------------");
        System.out.println("MAKE PAYMENT");
        System.out.println("--------------------------------------------------");
        System.out.println("Amount Due: Rs." + ticket.getFare());
        System.out.println("--------------------------------------------------");
        
        System.out.println("Select Payment Method:");
        System.out.println("1. Credit/Debit Card");
        System.out.println("2. UPI");
        System.out.println("3. Net Banking");
        System.out.print("Enter choice: ");
        int paymentChoice = getIntInput();

        Payment payment = null;
        String paymentId = "P" + (paymentCounter++);

        switch (paymentChoice) {
            case 1:
                System.out.print("Enter Card Number: ");
                String cardNumber = sc.nextLine();
                System.out.print("Enter Card Holder Name: ");
                String cardHolder = sc.nextLine();
                payment = new CardPayment(paymentId, cardNumber, cardHolder, ticket.getFare());
                break;
            case 2:
                System.out.print("Enter UPI ID: ");
                String upiId = sc.nextLine();
                payment = new UPIPayment(paymentId, upiId, ticket.getFare());
                break;
            case 3:
                System.out.print("Enter Bank Name: ");
                String bankName = sc.nextLine();
                System.out.print("Enter Account Number: ");
                String accountNumber = sc.nextLine();
                payment = new NetBankingPayment(paymentId, bankName, accountNumber, ticket.getFare());
                break;
            default:
                try {
                    throw new UchitException("Invalid payment method selected!");
                } catch (UchitException e) {
                    System.out.println("\n" + e.getMessage());
                    return;
                }
        }

        payment.processPayment();
        ticket.setPayment(payment);
        System.out.println("\n--------------------------------------------------");
        System.out.println("PAYMENT COMPLETED!");
        System.out.println("--------------------------------------------------");
        System.out.println("Thank you! Have a safe journey");
    }

    private static void cancelTicket() {
        System.out.print("Enter Ticket ID to cancel: ");
        String ticketId = sc.nextLine();
        Ticket ticket = bookingSystem.findTicketById(ticketId);
        if (ticket == null) {
            try {
                throw new UchitException("Ticket '" + ticketId + "' not found! Please check the ticket ID.");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return;
            }
        }

        if (ticket.isCancelled()) {
            try {
                throw new UchitException("Ticket '" + ticketId + "' is already cancelled!");
            } catch (UchitException e) {
                System.out.println("\n" + e.getMessage());
                return;
            }
        }

        System.out.println("Ticket Details:");
        ticket.showTicket();
        System.out.print("Are you sure you want to cancel this ticket? (yes/no): ");
        String confirmation = sc.nextLine();
        if (confirmation.equalsIgnoreCase("yes")) {
            ticket.cancelTicket();
            System.out.println("\n--------------------------------------------------");
            System.out.println("TICKET CANCELLED!");
            System.out.println("--------------------------------------------------");
        } else {
            System.out.println("\n--------------------------------------------------");
            System.out.println("CANCELLATION ABORTED!");
            System.out.println("--------------------------------------------------");
        }
    }

    private static void viewMyBookings() {
        System.out.print("Enter your Email: ");
        String email = sc.nextLine();
        bookingSystem.showMyBookings(email);
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                try {
                    throw new UchitException("Invalid number! Please enter a valid integer.");
                } catch (UchitException ex) {
                    System.out.println("\n" + ex.getMessage());
                    System.out.print("Please enter a valid number: ");
                }
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (Exception e) {
                try {
                    throw new UchitException("Invalid number! Please enter a valid decimal number.");
                } catch (UchitException ex) {
                    System.out.println("\n" + ex.getMessage());
                    System.out.print("Please enter a valid number: ");
                }
            }
        }
    }
}