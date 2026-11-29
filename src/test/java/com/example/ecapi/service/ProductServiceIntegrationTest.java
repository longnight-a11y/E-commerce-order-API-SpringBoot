package com.example.ecapi.service;

import com.example.ecapi.config.TestcontainersConfig;
import com.example.ecapi.dto.product.ProductResponse;
import com.example.ecapi.dto.product.ProductUpdateRequest;
import com.example.ecapi.entity.Category;
import com.example.ecapi.entity.Product;
import com.example.ecapi.entity.User;
import com.example.ecapi.enums.Role;
import com.example.ecapi.fixture.*;
import com.example.ecapi.repository.CategoryRepository;
import com.example.ecapi.repository.ProductRepository;
import com.example.ecapi.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
@Import(TestcontainersConfig.class)
@Transactional
public class ProductServiceIntegrationTest {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EntityManager entityManager;


    @Test
    void updateProduct_success_sellerUpdatesTheirOwnProduct(){
        User seller = createUser(Role.SELLER);
        Category category = createCategory();
        Jwt jwt = JwtFixture.jwt(seller);
        Product product = createProduct(seller, category);
        ProductUpdateRequest request = new ProductUpdateRequest(
                "Updated Product", "Updated Description",
                BigDecimal.valueOf(2000), null, null);
        // Act
        ProductResponse response = productService.updateProduct(request, product.getId(), jwt);
        // Assert: Response
        assertEquals("Updated Product", response.name());
        assertEquals("Updated Description", response.description());
        assertEquals(0, BigDecimal.valueOf(2000).compareTo(response.price()));
        assertEquals(100, response.stockQuantity());
        assertEquals(category.getId(), response.categoryId());
        // Let JPA execute SQL
        entityManager.flush();
        // Make Persistence Context clear
        entityManager.clear();;

        Product updatedProduct = productRepository.findByIdWithUserAndCategory(product.getId())
                .orElseThrow();
        // Assert: Saved Product
        assertEquals("Updated Product", updatedProduct.getName());
        assertEquals("Updated Description", updatedProduct.getDescription());
        assertEquals(0, BigDecimal.valueOf(2000).compareTo(updatedProduct.getPrice()));
        assertEquals(100, updatedProduct.getStockQuantity());
        assertEquals(category.getId(), updatedProduct.getCategory().getId());
    }

    // -----------------------------------------------------------

    User createUser(Role role){
        User user = new User();
        // Since @GeneratedValue(strategy = GenerationType.UUID) is set on id, id shouldn't be set manually
        user.setUsername("Mikasa");
        user.setPassword("testpassword");
        user.setEmail("testuser@example.com");
        user.setRole(role);
        user.setCart(CartFixture.cart(user));
        user.setCreatedAt(Instant.now());
        user.setUpdatedAt(Instant.now());
        return userRepository.saveAndFlush(user);
    }

    Product createProduct(User user, Category category){
        Product product = new Product();
        product.setName("Test Product");
        product.setDescription("This is for test");
        product.setStockQuantity(100);
        product.setPrice(BigDecimal.valueOf(1000));
        product.setCategory(category);
        product.setSeller(user);
        product.setCreatedAt(Instant.now());
        product.setUpdatedAt(Instant.now());
        return productRepository.saveAndFlush(product);
    }

    Category createCategory(){
        Category category = new Category();
        category.setName("test-category");
        category.setCreatedAt(Instant.now());
        category.setUpdatedAt(Instant.now());
        return categoryRepository.saveAndFlush(category);
    }
}
