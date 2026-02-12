package com.divij.order_inventory.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public class CreateOrderRequest {
    @NotEmpty public List<Item> items;

    public static class Item {
        @NotNull public Long productId;
        @NotNull @Min(1) public Integer qty;
    }
}
