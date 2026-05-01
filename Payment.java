// PAYMENT
class Payment {
    protected String paymentId;
    protected double amount;
    protected boolean completed;

    public Payment(String paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.completed = false;
    }

    public void processPayment() {
        this.completed = true;
        System.out.println("\n--------------------------------------------------");
        System.out.println("PAYMENT PROCESSED");
        System.out.println("--------------------------------------------------");
        System.out.println("Amount: Rs. " + amount);
        System.out.println("--------------------------------------------------");
    }

    public void refund() {
        if (completed) {
            completed = false;
            System.out.println("\n--------------------------------------------------");
            System.out.println("PAYMENT REFUNDED");
            System.out.println("--------------------------------------------------");
            System.out.println("Refund Amount: Rs. " + amount);
            System.out.println("--------------------------------------------------");
        } else {
            System.out.println("\n--------------------------------------------------");
            System.out.println("NO PAYMENT TO REFUND");
            System.out.println("--------------------------------------------------");
        }
    }

    public boolean isCompleted() { return completed; }
    public String getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }

    public static class PaymentReceipt {
        public static void printReceipt(String paymentId, double amount) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("PAYMENT RECEIPT");
            System.out.println("--------------------------------------------------");
            System.out.println("Payment ID : " + paymentId);
            System.out.println("Amount Paid: Rs. " + amount);
            System.out.println("Status     : Successful");
            System.out.println("--------------------------------------------------");
        }
    }
}