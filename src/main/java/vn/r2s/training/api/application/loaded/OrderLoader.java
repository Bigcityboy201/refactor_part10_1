package vn.r2s.training.api.application.loaded;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import vn.r2s.training.api.entity.CustomerEntity;
import vn.r2s.training.api.entity.ProductEntity;
import vn.r2s.training.api.exception.NotFoundException;
import vn.r2s.training.api.repository.CustomerRepository;
import vn.r2s.training.api.repository.ProductRepository;

@Component
@RequiredArgsConstructor
public class OrderLoader {

    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;

    public CustomerEntity loadCustomer(String email) {
        return customerRepo.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Customer not found"));
    }

    public ProductEntity loadProduct(String sku) {
        return productRepo.findBySku(sku)
                .orElseThrow(() -> new NotFoundException("Product not found"));
    }
}