package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.dto.DashboardResponse;
import com.ecom.E_Commerce.Backend.repository.CategoryRepository;
import com.ecom.E_Commerce.Backend.repository.OrderRepository;
import com.ecom.E_Commerce.Backend.repository.ProductRepository;
import com.ecom.E_Commerce.Backend.repository.UserRepository;
import com.ecom.E_Commerce.Backend.service.AdminDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminDashboardServiceImpl implements AdminDashboardService {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private CategoryRepository categoryRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Override
    public DashboardResponse getDashboardDetails() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalProducts(productRepo.count());
        response.setTotalCategories(categoryRepo.count());
        response.setTotalUsers(userRepo.count());
        response.setTotalOrders(orderRepo.count());

        response.setPendingOrders(orderRepo.countByStatus("PENDING"));
        response.setDeliveredOrders(orderRepo.countByStatus("DELIVERED"));

        Double revenue = orderRepo.getTotalRevenue();
        response.setTotalRevenue(revenue != null ? revenue : 0);

        return response;
    }
}
