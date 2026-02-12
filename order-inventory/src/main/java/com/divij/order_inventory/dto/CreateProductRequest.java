package com.divij.order_inventory.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class CreateProductRequest {
    @NotBlank public String sku;
    @NotBlank public String name;
    @NotNull @Positive public BigDecimal price;
    @NotNull @Min(0) public Integer stock;
}
