package com.tw.joi.delivery.dto.response;


import java.util.List;

public record StoreInventoryHealthResponse(String storeId, List<ProductInventoryStatus> products) {
}
