package com.example.capstonewdatabase.Controller;

import com.example.capstonewdatabase.Api.ApiResponse;
import com.example.capstonewdatabase.Model.MerchantStock;
import com.example.capstonewdatabase.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMerchantStocks() {
        return ResponseEntity.status(200).body(merchantStockService.getAllMerchantStock());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@Valid @RequestBody MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        int result = merchantStockService.addMerchantStock(merchantStock);

        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("product not found"));
        }

        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
        }

        // result == 3
        return ResponseEntity.status(200).body(new ApiResponse("merchant stock added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable Integer id,
                                                 @Valid @RequestBody MerchantStock merchantStock,
                                                 Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        int result = merchantStockService.updateMerchantStock(id, merchantStock);

        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("product not found"));
        }

        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
        }

        if (result == 3) {
            return ResponseEntity.status(400).body(new ApiResponse("merchant stock id not found"));
        }

        // result == 4
        return ResponseEntity.status(200).body(new ApiResponse("merchant stock updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable Integer id) {
        boolean isDeleted = merchantStockService.deleteMerchantStock(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("merchant stock deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("merchant stock id not found"));
    }

    // 1st endpoint (non-CRUD)
    @PutMapping("/update/stock/{stockId}/{prodId}/{merchantId}/{amount}")
    public ResponseEntity<?> updateStock(@PathVariable Integer stockId,@PathVariable Integer prodId,@PathVariable Integer merchantId,@PathVariable int amount){
        boolean isIncrement = merchantStockService.updateStock(stockId,prodId,merchantId,amount);

        if(isIncrement){
            return ResponseEntity.status(200).body(new ApiResponse("increment done successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("wrong, check from ids"));
    }
}
