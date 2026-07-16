package com.tw.joi.delivery.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.tw.joi.delivery.dto.response.ProductInventoryStatus;
import com.tw.joi.delivery.dto.response.StoreInventoryHealthResponse;
import com.tw.joi.delivery.service.InventoryService;
import org.hamcrest.core.Is;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.List;

@WebMvcTest(InventoryController.class)
class InventoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private InventoryService inventoryService;

    @Test
    void shouldReturnTheHealthOfTheStore() throws Exception {
        String getUrl = "/inventory/health?storeId={storeId}";

        StoreInventoryHealthResponse storeInventoryHealthResponse = new StoreInventoryHealthResponse("store101",null);

        when(inventoryService.getStoreInventoryHealth("store101")).thenReturn(storeInventoryHealthResponse);

        mockMvc.perform(MockMvcRequestBuilders.get(getUrl,"store101")
                            .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.storeId", Is.is("store101")));

    }
}