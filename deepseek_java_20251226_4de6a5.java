public class PaymentService {
    private PaymentDAO paymentDAO;
    
    public PaymentService() {
        this.paymentDAO = new PaymentDAO();
    }
    
    public boolean processPayment(int orderId, double amount, String paymentMethod) {
        // Σύνδεση με εξωτερικό PaymentAPI
        boolean paymentSuccess = callPaymentAPI(amount, paymentMethod);
        
        if (paymentSuccess) {
            Payment payment = new Payment();
            payment.setOrderId(orderId);
            payment.setAmount(amount);
            payment.setPaymentMethod(paymentMethod);
            payment.setPaymentStatus("completed");
            payment.setTransactionId(generateTransactionId());
            
            paymentDAO.savePayment(payment);
            return true;
        }
        
        return false;
    }
    
    private boolean callPaymentAPI(double amount, String paymentMethod) {
        // Υλοποίηση κλήσης στο εξωτερικό API
        // Πλασματική υλοποίηση - στην πραγματικότητα θα καλείτε πραγματικό API
        return Math.random() > 0.1; // 90% επιτυχία για testing
    }
}