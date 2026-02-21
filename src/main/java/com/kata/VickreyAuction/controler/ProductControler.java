package com.kata.VickreyAuction.controler;

import com.kata.VickreyAuction.DTO.ProductCreateDTO;
import com.kata.VickreyAuction.model.Bidders;
import com.kata.VickreyAuction.model.Product;
import com.kata.VickreyAuction.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/product/")
public class ProductControler {

    private final ProductService productService;

    @Autowired
    public ProductControler(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody ProductCreateDTO productDto) throws Exception {
            productService.addItem(productDto);
            return ResponseEntity.ok("le produit a bien etait ajouter");
    }

    @GetMapping("{idProduct}")
    public ResponseEntity<?> getProduct(@PathVariable UUID idProduct) throws Exception {
            return ResponseEntity.ok(productService.getItem(idProduct));
    }

    @DeleteMapping("{idProduct}")
    public ResponseEntity<?> deleteProduct(@PathVariable UUID idProduct) throws Exception {
            productService.deleteItem(idProduct);
            return ResponseEntity.ok("le produit a etait supprimer");
    }

}
