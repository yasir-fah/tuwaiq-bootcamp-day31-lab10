package com.example.capstonewdatabase.Service;

import com.example.capstonewdatabase.Model.Merchant;
import com.example.capstonewdatabase.Model.MerchantStock;
import com.example.capstonewdatabase.Respository.MerchantStockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final MerchantStockRepository merchantStockRepository;

    private final ProductService productService;
    private final MerchantService merchantService;

    public List<MerchantStock> getAllMerchantStock() {
        return merchantStockRepository.findAll();
    }

    // check from merchant_id & product_id by calling function in their service:
    public int addMerchantStock(MerchantStock merchantStock){

        boolean isProduct = productService.isProductExist(merchantStock.getProductId());
        boolean isMerchant = merchantService.isMerchantExist(merchantStock.getMerchantId());

        if(!isProduct){
            return 1; // product not found
        }

        if(!isMerchant){
            return 2; // merchant not found
        }

        // when conditions met successfully:
        merchantStockRepository.save(merchantStock);
        return 3; // added well.
    }


    public int updateMerchantStock(Integer id, MerchantStock merchantStock){
        boolean isProduct = productService.isProductExist(merchantStock.getProductId());
        boolean isMerchant = merchantService.isMerchantExist(merchantStock.getMerchantId());

        if(!isProduct){
            return 1; // product not found
        }

        if(!isMerchant){
            return 2; // merchant not found
        }

        MerchantStock oldStock = merchantStockRepository.getById(id);
        if(oldStock.getId() == null){
            return 3; // row not found
        }

        // when conditions met :
        oldStock.setProductId(merchantStock.getProductId());
        oldStock.setMerchantId(merchantStock.getMerchantId());
        oldStock.setStock(merchantStock.getStock());
        merchantStockRepository.save(oldStock);

        return 4;

    }


    public boolean deleteMerchantStock(Integer id){
        MerchantStock stock = merchantStockRepository.getById(id);

        if(stock.getId() == null){
            return false; // row not found
        }
        merchantStockRepository.delete(stock);
        return true;
    }



    // 1st endpoint (after CRUD)
    public boolean updateStock(Integer stockId,Integer prodId, Integer merchantId, int amount){
        MerchantStock stock = merchantStockRepository.getById(stockId);

        if(stock.getId() == null){
            return false;
        }

        if(stock.getProductId().equals(prodId) && stock.getMerchantId().equals(merchantId)){
            stock.setStock(stock.getStock() + amount);
            merchantStockRepository.save(stock);
            return true;
        }
        return false; // not combatable at stock field
    }

    ///  for 2nd(non-crud) endpoint used in userService.java
    public boolean isAvailableStockDecrement(Integer prodId,Integer merId, int quantity){
         List<MerchantStock> stockList = merchantStockRepository.findAll();

         for (MerchantStock stock : stockList){
             if(stock.getProductId().equals(prodId) && stock.getMerchantId().equals(merId)){
                 if(stock.getStock() >= quantity){
                     stock.setStock(stock.getStock() - quantity);
                     merchantStockRepository.save(stock);
                     return true;
                 }
             }
         }
        return false;
    }






}
