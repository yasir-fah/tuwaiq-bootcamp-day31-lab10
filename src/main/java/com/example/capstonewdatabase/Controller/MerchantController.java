package com.example.capstonewdatabase.Controller;


import com.example.capstonewdatabase.Api.ApiResponse;
import com.example.capstonewdatabase.Model.Merchant;
import com.example.capstonewdatabase.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMerchants() {
        return ResponseEntity.status(200).body(merchantService.getAllMerchant());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@Valid @RequestBody Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("merchant added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable Integer id, @Valid @RequestBody Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        boolean updateMerchant = merchantService.updateMerchant(id, merchant);

        if (updateMerchant) {
            return ResponseEntity.status(200).body(new ApiResponse("merchant updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchant id not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable Integer id) {
        boolean isDeleted = merchantService.deleteMerchant(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("merchant deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }


    /// 1st extra endpoint:
    @GetMapping("/get/price-guidance/{categoryId}")
    public ResponseEntity<?> getPriceGuidance(@PathVariable Integer categoryId) {
        String result = merchantService.getPriceGuidance(categoryId);

        switch (result) {
            case "1":
                return ResponseEntity.status(400).body(new ApiResponse("category not found"));
            case "2":
                return ResponseEntity.status(400).body(new ApiResponse("category has no products"));
            default:
                return ResponseEntity.status(200).body(new ApiResponse(result));
        }
    }

}