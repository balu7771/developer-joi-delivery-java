package com.tw.joi.delivery.service;

import com.tw.joi.delivery.domain.GroceryProduct;
import com.tw.joi.delivery.domain.GroceryStore;
import com.tw.joi.delivery.dto.response.InventoryStatus;
import com.tw.joi.delivery.dto.response.StoreInventoryHealthResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private ProductService productService;

    @Test
    void shouldMarkProductAsLowStockWhenAvailableStockIsBelowThreshold() {
        InventoryService inventoryService = new InventoryService(productService);

        GroceryStore store = GroceryStore.builder().outletId("store101").name("Fresh Picks").build();
        GroceryProduct lowStockProduct = GroceryProduct.builder()
                .productId("wheat")
                .productName("Wheat Bread")
                .store(store)
                .threshold(10)
                .availableStock(5)
                .build();

        when(productService.getProductsForStore("store101")).thenReturn(List.of(lowStockProduct));

        StoreInventoryHealthResponse response = inventoryService.getStoreInventoryHealth("store101");

        assertThat(response.products()).hasSize(1);
        assertThat(response.products().getFirst().status()).isEqualTo(InventoryStatus.LOW_STOCK);

    }

    @Test
    void shouldMarkProductAsHealthyWhenAvailablestockIsAboveThreshold(){
        InventoryService inventoryService = new InventoryService(productService);

        GroceryStore store = GroceryStore.builder().outletId("store102").name("Fresh Veggies").build();

        GroceryProduct healthyStockProduct = GroceryProduct.builder()
                .productId("102")
                .productName("Spinach")
                .store(store)
                .availableStock(16)
                .threshold(7)
                .build();

        when(productService.getProductsForStore("store102")).thenReturn(List.of(healthyStockProduct));

        StoreInventoryHealthResponse inventoryHealthResponse = inventoryService.getStoreInventoryHealth("store102");

        assertThat(inventoryHealthResponse.products()).hasSize(1);
        assertThat(inventoryHealthResponse.products().getFirst().status()).isEqualTo(InventoryStatus.HEALTHY);
    }

    @Test
    void shouldMarkProductAOutOfStockWhenAvailablestockIsZero(){
        InventoryService inventoryService = new InventoryService(productService);

        GroceryStore store = GroceryStore.builder().outletId("store103").name("Fresh Paneer").build();

        GroceryProduct oOOStockProduct = GroceryProduct.builder()
                .productId("103")
                .productName("Paneer")
                .store(store)
                .availableStock(0)
                .threshold(7)
                .build();

        when(productService.getProductsForStore("store103")).thenReturn(List.of(oOOStockProduct));

        StoreInventoryHealthResponse inventoryHealthResponse = inventoryService.getStoreInventoryHealth("store103");

        assertThat(inventoryHealthResponse.products()).hasSize(1);
        assertThat(inventoryHealthResponse.products().getFirst().status()).isEqualTo(InventoryStatus.OUT_OF_STOCK);
    }
}