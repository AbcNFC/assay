public class OrderService {
    private OrderDAO orderDAO;
    private MenuDAO menuDAO;
    
    public OrderService() {
        this.orderDAO = new OrderDAO();
        this.menuDAO = new MenuDAO();
    }
    
    public Order createOrder(Order order, Map<Integer, Integer> cartItems) {
        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();
        
        for (Map.Entry<Integer, Integer> entry : cartItems.entrySet()) {
            MenuItem item = menuDAO.getItemById(entry.getKey());
            OrderItem orderItem = new OrderItem();
            orderItem.setMenuItem(item);
            orderItem.setQuantity(entry.getValue());
            orderItem.setPrice(item.getPrice());
            
            total += item.getPrice() * entry.getValue();
            orderItems.add(orderItem);
        }
        
        order.setTotalAmount(total);
        order.setOrderItems(orderItems);
        
        int orderId = orderDAO.createOrder(order);
        order.setOrderId(orderId);
        
        return order;
    }
    
    public boolean updateOrderStatus(int orderId, String status) {
        return orderDAO.updateOrderStatus(orderId, status);
    }
}