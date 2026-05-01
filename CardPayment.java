class CardPayment extends Payment {
    private String cardNumber;
    private String cardHolder;

    public CardPayment(String paymentId, String cardNumber, String cardHolder, double amount) {
        super(paymentId, amount);
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void processPayment() {
        super.processPayment();
        System.out.println("\n--------------------------------------------------");
        System.out.println("CARD PAYMENT");
        System.out.println("--------------------------------------------------");
        System.out.println("Card Number: ****-****-****-" + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("--------------------------------------------------");
        Payment.PaymentReceipt.printReceipt(paymentId, amount);
    }
}