package com.example.capstonewdatabase.Service;

import com.example.capstonewdatabase.Model.Category;
import com.example.capstonewdatabase.Respository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategory(){
        return categoryRepository.findAll();
    }

    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public Boolean updateCategory(Integer id,Category category){
        // repo is the one who deals with database, so we take objects from it
        Category oldCategory = categoryRepository.getById(id);

        if(oldCategory.getId() == null){
            return false;
        }
        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
        return true;
    }

    public Boolean deleteCategory(Integer id){
        Category deleteCategory = categoryRepository.getById(id);

        if(deleteCategory.getId() == null){
            return false;
        }
        categoryRepository.delete(deleteCategory);
        return true;
    }


    //check if category exist or not:
    public Boolean isCategoryExist(Integer id){
        /// 1- use findById() :
        return categoryRepository.findById(id).isPresent();

        ///  2- use getById() :
//        Category isCategory = categoryRepository.getById(id);
//
//        if(isCategory.getId() == null){
//            return false;
//        }
//        // when category exist:
//        return true;
//    }

    }


}
