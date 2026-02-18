package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.Product;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepo; 

    public String saveProduct(Product product){
        // Check if the product has an ID (for update scenario) or is new (null ID)
        if(product.getId() != null) {
            Optional<Product> checkProduct = productRepo.findById(product.getId());
            
            if(checkProduct.isPresent()){
                return "Product with id "+ product.getId() + " already exists.";
            }
        }
        
        productRepo.save(product);
        return "Product saved successfully.";
       

    }
    
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }
    
    public Product getProductById(Long id) {
        Optional<Product> product = productRepo.findById(id);
        return product.orElse(null);
    }
    
    public String updateProduct(Long id, Product productDetails) {
        Optional<Product> product = productRepo.findById(id);
        
        if (product.isPresent()) {
            Product existingProduct = product.get();
            existingProduct.setName(productDetails.getName());
            existingProduct.setDescription(productDetails.getDescription());
            existingProduct.setPrice(productDetails.getPrice());
            existingProduct.setCategory(productDetails.getCategory());
            existingProduct.setStockQuantity(productDetails.getStockQuantity());
            productRepo.save(existingProduct);
            return "Product updated successfully.";
        } else {
            return "Product with id " + id + " not found.";
        }
    }
    
    public String deleteProduct(Long id) {
        Optional<Product> product = productRepo.findById(id);
        
        if (product.isPresent()) {
            productRepo.deleteById(id);
            return "Product deleted successfully.";
        } else {
            return "Product with id " + id + " not found.";
        }
    }
}
