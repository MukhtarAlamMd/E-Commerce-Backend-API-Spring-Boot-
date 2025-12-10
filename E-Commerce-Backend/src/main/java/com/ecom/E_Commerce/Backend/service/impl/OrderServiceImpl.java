package com.ecom.E_Commerce.Backend.service.impl;
import com.ecom.E_Commerce.Backend.dto.OrderRequest;
import com.ecom.E_Commerce.Backend.entity.Inventory;
import com.ecom.E_Commerce.Backend.entity.Order;
import com.ecom.E_Commerce.Backend.entity.Product;
import com.ecom.E_Commerce.Backend.entity.User;
import com.ecom.E_Commerce.Backend.repository.CartRepository;
import com.ecom.E_Commerce.Backend.repository.OrderRepository;
import com.ecom.E_Commerce.Backend.repository.ProductRepository;
import com.ecom.E_Commerce.Backend.repository.UserRepository;
import com.ecom.E_Commerce.Backend.service.InventoryService;
import com.ecom.E_Commerce.Backend.service.OrderService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class OrderServiceImpl implements OrderService {
    private final ProductRepository productRepository;
    private final InventoryService inventoryService;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository,
                            CartRepository cartRepository, ProductRepository productRepository, InventoryService inventoryService) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.inventoryService = inventoryService;
    }

    @Override
    public Order createOrder(OrderRequest orderRequest) {

        Product product = productRepository.findById(orderRequest.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // STEP 1: Validate Inventory
        Inventory inventory = inventoryService.getStock(orderRequest.getProductId());
        if (inventory == null || inventory.getQuantity() < orderRequest.getQuantity()) {
            throw new RuntimeException("Stock not available");
        }

        // STEP 2: Create Order
        Order order = new Order();
        order.setProduct(product);
        order.setQuantity(orderRequest.getQuantity());
        order.setTotalAmount(product.getPrice() * orderRequest.getQuantity());
        order.setStatus("CREATED");

        orderRepository.save(order);

        // STEP 3: Reduce stock in Inventory
        inventoryService.reduceStock(orderRequest.getProductId(), (long) orderRequest.getQuantity());

        return order;
    }


    @Override
    public Order placeOrder(Long userId) {

        // 1️⃣ Get user by ID
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2️⃣ Create new Order
        Order order = new Order();
        order.setStatus("PENDING");
        order.setOrderDate(LocalDateTime.now());

        // 3️⃣ Set User into Order  **THIS IS WHAT YOU ASKED**
        order.setUser(user);

        // 4️⃣ Save order

        return orderRepository.save(order);
    }

    @Override
    public Order getOrder(Long orderId) {
        return null;
    }

    @Override
    public Order getOrdersForUser(Long userId) {
        return null;
    }
}
