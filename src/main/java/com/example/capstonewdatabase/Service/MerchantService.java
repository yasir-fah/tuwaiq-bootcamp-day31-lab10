package com.example.capstonewdatabase.Service;

import com.example.capstonewdatabase.Model.Merchant;
import com.example.capstonewdatabase.Respository.MerchantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;
    private final CategoryService categoryService;
    private final ProductService productService;

    public List<Merchant> getAllMerchant(){
        return merchantRepository.findAll();
    }

    public void addMerchant(Merchant merchant){
        merchantRepository.save(merchant);
    }

    public boolean updateMerchant(Integer id, Merchant merchant ){
        Merchant oldMerchant = merchantRepository.getById(id);

        if(oldMerchant.getId() == null){
            return false;
        }
        oldMerchant.setName(merchant.getName());
        merchantRepository.save(oldMerchant);
        return true;
    }

    public boolean deleteMerchant(Integer id){
        Merchant merchant = merchantRepository.getById(id);

        if(merchant.getId() == null){
            return false;
        }
        merchantRepository.delete(merchant);
        return true;
    }

    /// merchant existence
    public boolean isMerchantExist(Integer id){
        return merchantRepository.findById(id).isPresent();
    }


    /// 1st extra endpoint from 5 endpoints
    //this endpoint check return average and min and max, from certain category, to make merchant able to add an affordable price to his new items
    public String getPriceGuidance(Integer category){

        boolean isCategory          = categoryService.isCategoryExist(category);

        double totalInCategoryPrice = productService.totalInCategoryPrice(category);
        int numOfProducts           = productService.numberOfProduct(category);

        double min                  = productService.minPrice(category);
        double max                  = productService.maxPrice(category);
        double average              = (totalInCategoryPrice / numOfProducts);

        if(!isCategory){
            return "1"; // category not found
        }

        if(totalInCategoryPrice == 0){
            return "2"; // category is empty
        }

        return "min:"+ min +" max:"+ max +"average:"+average;

    }


}
