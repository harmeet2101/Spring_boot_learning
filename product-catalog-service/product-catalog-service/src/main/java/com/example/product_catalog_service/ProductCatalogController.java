package com.example.product_catalog_service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductCatalogController {

    public List<Product> products = new ArrayList<>();

    public ProductCatalogController() {
        products.add(new Product(100, "Shirts",
                "Allen Solly Men Colorblock Polo Neck Cotton Blend Blue T-Shirt",
                551.0, 5, 4.1));

        products.add(new Product(101, "Jeans", "KOTTY Men Regular Mid Rise Grey Jeans", 438, 15, 3.7));

        products.add(new Product(102, "Titan Watch", "Titan Automatic Silver Dial Silver Metal Strap Analog Watch.",
                12870, 30, 4.6));

        products.add(new Product(103, "Wallet", "URBAN LEATHER Men Formal Black Genuine Leather RFID  Wallet.",
                390, 9, 4.1));

        products.add(new Product(104, "Sunglasses", "ROYAL SON Polarized, UV Protection Retro Square Sunglasses.",
                799, 10, 3.9));
    }


    @RequestMapping(method = RequestMethod.GET,path = "/products")
    public ResponseEntity<List<Product>> getAllProducts(){

        return new ResponseEntity<List<Product>>(products, HttpStatus.OK);
    }


    @GetMapping("/products/{productId}")
    public ResponseEntity<?> getProductById(@PathVariable("productId") int id){

        Optional<Product> producOptional= products.stream().filter(m->m.getId() == id).findFirst();

        if (producOptional.isPresent()) {
            return new ResponseEntity<Product>(producOptional.get(), HttpStatus.OK);
        }else
            return new ResponseEntity<String>("Product with id: "+id+ " not found", HttpStatus.NOT_FOUND);
    }

    
}
