package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Data
public class OrderRequest {
    private Long productId;
    private int quantity;
    private Long userId;
    private List<OrderProductItem> items;

    @Setter
    @Getter
    public static class OrderProductItem {
        private Long productId;
        private Integer quantity;

    }

}
