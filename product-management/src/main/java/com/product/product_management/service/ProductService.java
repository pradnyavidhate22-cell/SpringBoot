
package com.product.product_management.service;

import java.util.List;
import com.product.product_management.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.product.product_management.entity.Product;
import com.product.product_management.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Add Product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get Product By ID
    public Product getProductById(Long id) {
    return productRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Product not found with ID: " + id));
}

    // Update Product
    public Product updateProduct(Long id, Product product) {

        Product existingProduct = getProductById(id);

        existingProduct.setName(product.getName());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());

        return productRepository.save(existingProduct);
    }

    // Delete Product
    public String deleteProduct(Long id) {

        Product product = getProductById(id);

        productRepository.delete(product);

        return "Product deleted successfully";
    }

    // Search Products By Category using @Query
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findProductsByCategory(category);
    }

    // Pagination and Sorting
    public Page<Product> getProductsWithPaginationAndSorting(
            Pageable pageable) {

        return productRepository.findAll(pageable);
    }
}
