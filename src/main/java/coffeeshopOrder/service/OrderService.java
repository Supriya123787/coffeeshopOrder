package coffeeshopOrder.service;

import coffeeshopOrder.dao.OrderDAO;
import coffeeshopOrder.dao.ProductDAO;
import coffeeshopOrder.entity.Order;
import coffeeshopOrder.entity.Product;

public class OrderService {

    OrderDAO orderDAO = new OrderDAO();
    ProductDAO productDAO = new ProductDAO();

    public void placeOrder(int productId, int qty) {
        Product p = productDAO.getById(productId);

        if (p == null) {
            System.out.println("Product not found");
            return;
        }

        double total = p.getPrice() * qty;

        Order o = new Order();
        o.setProductId(productId);
        o.setQuantity(qty);
        o.setTotal(total);

        orderDAO.save(o);
        System.out.println("Total Bill: ₹" + total);
    }
}