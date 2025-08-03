package com.example.capstonewdatabase.Controller;

import com.example.capstonewdatabase.Api.ApiResponse;
import com.example.capstonewdatabase.Model.Product;
import com.example.capstonewdatabase.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllProducts() {
        return ResponseEntity.status(200).body(productService.getAllProduct());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        boolean isAdd = productService.addProduct(product);

        if(isAdd){
            return ResponseEntity.status(200).body(new ApiResponse("product added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("category id not found"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id,@Valid @RequestBody Product product, Errors errors){
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        int updateProduct = productService.updateProduct(id,product);

        switch (updateProduct){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("category not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("product not found"));
            default:
                return ResponseEntity.status(200).body(new ApiResponse("product updated successfully"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id) {
        boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("product deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("product id not found"));
    }


    @GetMapping("/get/filter/{name}/{start}/{end}/{rate}")
    public ResponseEntity<?> filterProductsByNameDateRate(@PathVariable String name,
                                                          @PathVariable LocalDate start,
                                                          @PathVariable LocalDate end,
                                                          @PathVariable double rate) {
        List<Product> filteredProducts = productService.getByNameDateRate(name, start, end, rate);

        if (filteredProducts.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("no products match the criteria"));
        }

        return ResponseEntity.status(200).body(filteredProducts);
    }



    @GetMapping("/get/rate/trend/{productId}")
    public ResponseEntity<?> getRateTrend(@PathVariable Integer productId) {
        String result = productService.rateTrend(productId);

        if (result.equals("product does not exist")) {
            return ResponseEntity.status(400).body(new ApiResponse(result));
        }

        return ResponseEntity.status(200).body(new ApiResponse(result));
    }



}
