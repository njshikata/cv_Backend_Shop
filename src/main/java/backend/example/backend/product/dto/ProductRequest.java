package backend.example.backend.product.dto;

import backend.example.backend.ENUMS.ProductType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductRequest {

    @NotBlank
    private String name;

    private String description;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotNull
    @Min(0)
    private Integer stock;

    @NotNull
    private ProductType type;

    @NotNull
    private Long shopId;

    @NotNull
    private Long categoryId;

    // Ảnh đại diện
    @NotBlank
    private String thumbnailUrl;

    // Ảnh demo
    private List<String> imageUrls;
}