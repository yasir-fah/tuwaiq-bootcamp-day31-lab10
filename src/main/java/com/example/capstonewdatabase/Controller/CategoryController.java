package com.example.capstonewdatabase.Controller;

import com.example.capstonewdatabase.Api.ApiResponse;
import com.example.capstonewdatabase.Model.Category;
import com.example.capstonewdatabase.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCategories(){
        return ResponseEntity.status(200).body(categoryService.getAllCategory());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@Valid @RequestBody Category category, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponse("category added successfully"));
    }


    @PutMapping("update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id, @Valid @RequestBody Category category, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        
        boolean isUpdate = categoryService.updateCategory(id,category);
        
        if(isUpdate){
            return ResponseEntity.status(200).body("category updated successfully");
        }
        return ResponseEntity.status(400).body(new ApiResponse("category id not found"));
    }


    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id){
        boolean isDelete = categoryService.deleteCategory(id);

        if(isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("category deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }

}
