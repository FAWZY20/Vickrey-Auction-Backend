package com.kata.VickreyAuction.service;
import com.kata.VickreyAuction.DTO.ProductCreateDTO;
import com.kata.VickreyAuction.DTO.ProductDTO;
import com.kata.VickreyAuction.model.Product;
import com.kata.VickreyAuction.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class ProductService implements InterfaceService<Product, ProductCreateDTO, ProductDTO> {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product addItem(ProductCreateDTO productDto) {
        Product product = new Product();
        product.setProductName(productDto.getProductName());
        product.setPrice(productDto.getPrice());
        productRepository.save(product);
        return null;
    }

    @Override
    public ProductDTO getItem(UUID idproduct) throws IllegalArgumentException {
        Product product =  productRepository.findById(idproduct)
                .orElseThrow(() -> new IllegalArgumentException("Produit non trouvé"));

        ProductDTO productDTO = new ProductDTO();
        productDTO.setProductName(product.getProductName());
        productDTO.setPrice(product.getPrice());

        return productDTO;
    }

    @Override
    public void deleteItem(UUID idproduct) {
        if (!productRepository.existsById(idproduct)) {
            throw new IllegalArgumentException("Produit introuvable");
        }
        productRepository.deleteById(idproduct);
    }
}
