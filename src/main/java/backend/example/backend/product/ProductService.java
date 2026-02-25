package backend.example.backend.product;

import backend.example.backend.entity.Category;
import backend.example.backend.entity.Product;
import backend.example.backend.entity.ProductImage;
import backend.example.backend.entity.Shop;
import backend.example.backend.product.dto.ProductRequest;
import backend.example.backend.product.dto.ProductResponse;
import backend.example.backend.repository.CategoryRepository;
import backend.example.backend.repository.ProductRepository;
import backend.example.backend.repository.ShopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final ShopRepository shopRepository;
    private final CategoryRepository categoryRepository;

    // =====================================================
    // GET ALL (chỉ lấy product chưa bị xoá)
    // =====================================================
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .filter(p -> !Boolean.TRUE.equals(p.getIsDeleted()))
                .map(this::mapToResponse)
                .toList();
    }

    // =====================================================
    // GET BY ID (tăng viewCount)
    // =====================================================
    public ProductResponse getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (Boolean.TRUE.equals(product.getIsDeleted())) {
            throw new RuntimeException("Product has been deleted");
        }

        // tăng lượt xem
        product.setViewCount(product.getViewCount() + 1);

        return mapToResponse(product);
    }

    // =====================================================
    // CREATE
    // =====================================================
    public ProductResponse createProduct(ProductRequest request) {

        Shop shop = shopRepository.findById(request.getShopId())
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .type(request.getType())
                .thumbnailUrl(request.getThumbnailUrl())
                .shop(shop)
                .category(category)
                .isApproved(false)
                .isHidden(false)
                .isDeleted(false)
                .soldCount(0)
                .viewCount(0)
                .build();

        Product savedProduct = productRepository.save(product);

        // Lưu ảnh demo
        if (request.getImageUrls() != null && !request.getImageUrls().isEmpty()) {

            List<ProductImage> images = request.getImageUrls().stream()
                    .map(url -> ProductImage.builder()
                            .imageUrl(url)
                            .product(savedProduct)
                            .build())
                    .toList();

            savedProduct.setImages(images);
        }

        return mapToResponse(savedProduct);
    }

    // =====================================================
    // UPDATE
    // =====================================================
    public ProductResponse updateProduct(Long id, ProductRequest request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (Boolean.TRUE.equals(product.getIsDeleted())) {
            throw new RuntimeException("Product has been deleted");
        }

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setType(request.getType());
        product.setThumbnailUrl(request.getThumbnailUrl());

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }

        // Cập nhật ảnh demo
        if (request.getImageUrls() != null) {

            // clear ảnh cũ
            product.getImages().clear();

            List<ProductImage> images = request.getImageUrls().stream()
                    .map(url -> ProductImage.builder()
                            .imageUrl(url)
                            .product(product)
                            .build())
                    .toList();

            product.getImages().addAll(images);
        }

        return mapToResponse(product);
    }

    // =====================================================
    // SOFT DELETE
    // =====================================================
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setIsDeleted(true);
    }

    // =====================================================
    // MAP ENTITY -> RESPONSE
    // =====================================================
    private ProductResponse mapToResponse(Product product) {

        List<String> imageUrls = product.getImages() == null
                ? List.of()
                : product.getImages().stream()
                .map(ProductImage::getImageUrl)
                .toList();

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .type(product.getType())
                .isApproved(product.getIsApproved())
                .isHidden(product.getIsHidden())
                .soldCount(product.getSoldCount())
                .viewCount(product.getViewCount())
                .thumbnailUrl(product.getThumbnailUrl())
                .imageUrls(imageUrls)
                .shopId(product.getShop().getId())
                .shopName(product.getShop().getName())
                .categoryId(product.getCategory().getId())
                .categoryName(product.getCategory().getName())
                .build();
    }
}