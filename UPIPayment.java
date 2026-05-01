class UPIPayment extends Payment {
    private String upiId;

    public UPIPayment(String paymentId, String upiId, double amount) {
        super(paymentId, amount);
        this.upiId = upiId;
    }

    @Override
    public void processPayment() {
        super.processPayment();
        System.out.println("\n--------------------------------------------------");
        System.out.println("UPI PAYMENT");
        System.out.println("--------------------------------------------------");
        System.out.println("UPI ID: " + upiId);
        System.out.println("--------------------------------------------------");
        Payment.PaymentReceipt.printReceipt(paymentId, amount);
    }
}