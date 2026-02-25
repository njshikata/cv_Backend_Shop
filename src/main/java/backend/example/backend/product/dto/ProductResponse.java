package backend.example.backend.product.dto;

import backend.example.backend.ENUMS.ProductType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class ProductResponse {

    private Long id;

    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;

    private ProductType type;

    private Boolean isApproved;
    private Boolean isHidden;

    private Integer soldCount;
    private Integer viewCount;

    private String thumbnailUrl;
    private List<String> imageUrls;

    private Long shopId;
    private String shopName;

    private Long categoryId;
    private String categoryName;
}