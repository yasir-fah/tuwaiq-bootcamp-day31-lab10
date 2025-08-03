package com.example.capstonewdatabase.Controller;

import com.example.capstonewdatabase.Api.ApiResponse;
import com.example.capstonewdatabase.Model.User;
import com.example.capstonewdatabase.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("user added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,
                                        @Valid @RequestBody User user,
                                        Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        boolean isUpdated = userService.updateUser(id, user);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("user id not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        boolean isDeleted = userService.deleteUser(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("user deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("user id not found"));
    }


    @PostMapping("/buy/{userId}/{productId}/{merchantId}/{quantity}")
    public ResponseEntity<?> buyProduct(@PathVariable Integer userId,
                                        @PathVariable Integer productId,
                                        @PathVariable Integer merchantId,
                                        @PathVariable int quantity) {

        int result = userService.buyProduct(userId, productId, merchantId, quantity);

        switch (result) {
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("user not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("product not found"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("insufficient balance"));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("stock not available"));
            default:
                return ResponseEntity.status(200).body(new ApiResponse("purchase successful"));
        }
    }



    @PutMapping("/put/promote/{adminId}/{customerId}")
    public ResponseEntity<?> promoteToMerchant(@PathVariable Integer adminId,
                                               @PathVariable Integer customerId) {

        int result = userService.promoteToMerchant(adminId, customerId);

        switch (result) {
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("admin not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("customer not found"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("only admin can promote users"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("target user is not a customer"));
            case 5:
                return ResponseEntity.status(200).body(new ApiResponse("customer promoted to merchant successfully"));
            default:
                return ResponseEntity.status(500).body(new ApiResponse("unexpected error"));
        }
    }



    @GetMapping("/get/login/{userId}/{password}")
    public ResponseEntity<?> loginAttempt(@PathVariable Integer userId,
                                          @PathVariable String password) {

        String result = userService.accountLoginAttempts(userId, password);

        if (result.startsWith("1")) {
            return ResponseEntity.status(400).body(new ApiResponse("user not found"));
        }

        if (result.contains("blocked")) {
            return ResponseEntity.status(403).body(new ApiResponse(result));
        }

        if (result.startsWith("Incorrect") || result.startsWith("warning")) {
            return ResponseEntity.status(401).body(new ApiResponse(result));
        }

        if (result.startsWith("too many failed attempts")) {
            return ResponseEntity.status(403).body(new ApiResponse(result));
        }

        return ResponseEntity.status(200).body(new ApiResponse(result));
    }



}
