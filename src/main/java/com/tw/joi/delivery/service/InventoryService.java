package com.tw.joi.delivery.service;

import com.tw.joi.delivery.domain.GroceryProduct;
import com.tw.joi.delivery.dto.response.InventoryStatus;
import com.tw.joi.delivery.dto.response.ProductInventoryStatus;
import com.tw.joi.delivery.dto.response.StoreInventoryHealthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductService productService;

    public StoreInventoryHealthResponse getStoreInventoryHealth(String storeId) {
        List<ProductInventoryStatus> productStatus
                = productService.getProductsForStore(storeId)
                .stream()
                .map(this::toProductInventoryStatus)
                .toList();

        return new StoreInventoryHealthResponse(storeId, productStatus);

    }

    private ProductInventoryStatus toProductInventoryStatus(GroceryProduct groceryProduct) {
        return new ProductInventoryStatus(
                groceryProduct.getProductId(),
                groceryProduct.getProductName(),
                groceryProduct.getAvailableStock(),
                groceryProduct.getThreshold(),
                determineStatus(groceryProduct));
    }

    private InventoryStatus determineStatus(GroceryProduct groceryProduct) {
        if(groceryProduct.getAvailableStock() <= 0) {
            return InventoryStatus.OUT_OF_STOCK;
        } else if (groceryProduct.getAvailableStock() <= groceryProduct.getThreshold()) {
            return InventoryStatus.LOW_STOCK;
        } else {
            return InventoryStatus.HEALTHY;
        }
    }
}
