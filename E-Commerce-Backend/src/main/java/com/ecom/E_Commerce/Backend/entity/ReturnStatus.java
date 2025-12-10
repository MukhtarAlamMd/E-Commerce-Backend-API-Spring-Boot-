package com.ecom.E_Commerce.Backend.entity;

public enum ReturnStatus {
    PENDING,    // user applied
    APPROVED,   // admin approved (expecting return)
    REJECTED,   // admin rejected
    RECEIVED,   // warehouse received returned goods
    REFUNDED    // refund completed
}
