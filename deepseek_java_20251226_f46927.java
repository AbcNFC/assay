@WebServlet("/menu")
public class MenuServlet extends HttpServlet {
    private MenuService menuService;
    
    @Override
    public void init() {
        menuService = new MenuService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<MenuItem> menuItems = menuService.getAllMenuItems();
        request.setAttribute("menuItems", menuItems);
        request.getRequestDispatcher("/views/menu.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Προσθήκη στο καλάθι
        HttpSession session = request.getSession();
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
        }
        
        int itemId = Integer.parseInt(request.getParameter("itemId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
        cart.put(itemId, cart.getOrDefault(itemId, 0) + quantity);
        session.setAttribute("cart", cart);
        
        response.sendRedirect("menu?added=true");
    }
}