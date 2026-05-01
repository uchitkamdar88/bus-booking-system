class NetBankingPayment extends Payment {
    private String bankName;
    private String accountNumber;

    public NetBankingPayment(String paymentId, String bankName, String accountNumber, double amount) {
        super(paymentId, amount);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }

    @Override
    public void processPayment() {
        super.processPayment();
        System.out.println("\n--------------------------------------------------");
        System.out.println("NET BANKING");
        System.out.println("--------------------------------------------------");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account  : ****" + accountNumber.substring(accountNumber.length() - 4));
        System.out.println("--------------------------------------------------");
        Payment.PaymentReceipt.printReceipt(paymentId, amount);
    }
}