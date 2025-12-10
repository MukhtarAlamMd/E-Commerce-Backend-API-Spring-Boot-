package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class DashboardResponse {
    private Long totalProducts;
    private Long totalCategories;
    private Long totalUsers;
    private Long totalOrders;
    private Double totalRevenue;
    private Long pendingOrders;
    private Long deliveredOrders;
}
