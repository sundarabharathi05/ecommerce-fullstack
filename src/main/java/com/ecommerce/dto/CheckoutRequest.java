package com.ecommerce.dto;

public class CheckoutRequest {
    private Long userId;
    private String shippingAddress;

    // Constructors
    public CheckoutRequest() {}

    public CheckoutRequest(Long userId, String shippingAddress) {
        this.userId = userId;
        this.shippingAddress = shippingAddress;
    }

    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
}