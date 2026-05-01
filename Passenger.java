import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

// PASSENGER
class Passenger {
    private String name;
    private String email;
    private String gender;
    private int age;
    private String contactNumber;
    private LocalDateTime bookingDateTime;
    private LocalDateTime journeyDateTime;
    private String pickupPoint;
    private String dropPoint;
    private int[] seatNumbers;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public Passenger(String name, String email, String gender, int age, String contactNumber) {
        this.name = name;
        this.email = email;
        this.gender = gender;
        this.age = age;
        this.contactNumber = contactNumber;
        this.bookingDateTime = LocalDateTime.now();
    }

    public void setJourneyDateTime(LocalDateTime journeyDateTime) {
        this.journeyDateTime = journeyDateTime;
    }

    public void setPickupPoint(String pickupPoint) {
        this.pickupPoint = pickupPoint;
    }

    public void setDropPoint(String dropPoint) {
        this.dropPoint = dropPoint;
    }

    public void setSeatNumbers(int[] seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getGender() { return gender; }
    public int getAge() { return age; }
    public String getContactNumber() { return contactNumber; }
    public LocalDateTime getBookingDateTime() { return bookingDateTime; }
    public LocalDateTime getJourneyDateTime() { return journeyDateTime; }
    public String getPickupPoint() { return pickupPoint; }
    public String getDropPoint() { return dropPoint; }
    public int[] getSeatNumbers() { return seatNumbers; }

    public void showPassengerInfo() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("PASSENGER DETAILS");
        System.out.println("--------------------------------------------------");
        System.out.println("Name          : " + name);
        System.out.println("Email         : " + email);
        System.out.println("Gender        : " + gender);
        System.out.println("Age           : " + age);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Booking Time  : " + bookingDateTime.format(formatter));
        if (journeyDateTime != null) {
            System.out.println("Journey Time  : " + journeyDateTime.format(formatter));
        }
        if (pickupPoint != null && dropPoint != null) {
            System.out.println("Pickup Point  : " + pickupPoint);
            System.out.println("Drop Point    : " + dropPoint);
        }
        if (seatNumbers != null && seatNumbers.length > 0) {
            System.out.println("Seats Booked  : " + Arrays.toString(seatNumbers));
        }
        System.out.println("--------------------------------------------------");
    }
}