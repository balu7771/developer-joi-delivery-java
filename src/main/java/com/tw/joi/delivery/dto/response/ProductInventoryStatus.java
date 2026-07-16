package com.tw.joi.delivery.dto.response;

public record ProductInventoryStatus(
    String productId,
    String productName,
    int availableStock,
    int threshold,
    InventoryStatus status){
}
