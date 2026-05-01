import java.util.Arrays;

// TICKET
class Ticket {
    private static int counter = 1000; // Static Variable
    private String ticketId;
    private Passenger passenger;
    private Bus bus;
    private int[] seats;
    private double fare;
    private Payment payment;
    private boolean cancelled;

    public Ticket(Passenger passenger, Bus bus, int[] seats, double fare) {
        this.ticketId = "T" + counter++;
        this.passenger = passenger;
        this.bus = bus;
        this.seats = seats;
        this.fare = fare;
        this.cancelled = false;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void cancelTicket() {
        this.cancelled = true;
        for (int seat : seats) {
            bus.markSeatCancelled(seat);
        }
        if (payment != null) {
            double refundAmount = Cancellation.computeRefund(fare);
            System.out.println("\n--------------------------------------------------");
            System.out.println("TICKET CANCELLED");
            System.out.println("--------------------------------------------------");
            System.out.println("Refund Amount: Rs." + refundAmount);
            System.out.println("--------------------------------------------------");
        }
    }

    public void showTicket() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("TICKET DETAILS");
        System.out.println("--------------------------------------------------");
        System.out.println("Ticket ID    : " + ticketId);
        System.out.println("Status       : " + (cancelled ? "CANCELLED" : "CONFIRMED"));
        System.out.println("Bus          : " + bus.getBusNumber() + " (" + bus.getType() + ")");
        System.out.println("Seats        : " + Arrays.toString(seats));
        System.out.println("Fare         : Rs." + fare);
        if (payment != null) {
            System.out.println("Payment ID   : " + payment.getPaymentId());
            System.out.println("Payment      : " + (payment.isCompleted() ? "PAID" : "PENDING"));
        }
        System.out.println("--------------------------------------------------");
        passenger.showPassengerInfo();
    }

    public int[] getSeats() { return seats; }
    public String getTicketId() { return ticketId; }
    public Passenger getPassenger() { return passenger; }
    public Bus getBus() { return bus; }
    public boolean isCancelled() { return cancelled; }
    public double getFare() { return fare; }
}