package com.example.capstonewdatabase.Service;

import com.example.capstonewdatabase.Model.Product;
import com.example.capstonewdatabase.Respository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

  private final ProductRepository productRepository;
  private final CategoryService categoryService;

  public List<Product> getAllProduct(){
      return productRepository.findAll();
  }

  public Boolean addProduct(Product product){
      boolean isCategory = categoryService.isCategoryExist(product.getCategoryId());

      if(isCategory){
          product.setPreviousRate(product.getRate());
          productRepository.save(product);
          return true;
      }
      return false; // category not exist

  }

  public int updateProduct(Integer id, Product product){
      boolean isCategory = categoryService.isCategoryExist(product.getCategoryId());

      if(!isCategory){
          return 1; // category not found
      }

      Product oldProduct = productRepository.getById(id);
      if(oldProduct.getId() == null){
          return 2; // product not found
      }

      oldProduct.setName(product.getName());
      oldProduct.setPrice(product.getPrice());
      oldProduct.setCategoryId(product.getCategoryId());
      oldProduct.setRate(product.getRate());
      oldProduct.setDate(product.getDate());
      oldProduct.setPreviousRate(product.getRate());
      productRepository.save(oldProduct);
      return 3; // product updated successfully
  }

  public Boolean deleteProduct(Integer id){
      Product product = productRepository.getById(id);

      if(product.getId() == null){
          return false;
      }
      productRepository.delete(product);
      return true;
  }

  /// product existence
  public boolean isProductExist(Integer id){
      return productRepository.findById(id).isPresent();
  }

//  ===============================================================================
  /// for 2nd endpoint at user.java
    public double canBuy(Integer prodId, double quantity){
        Product product = productRepository.getById(prodId);

        return quantity * product.getPrice();
    }



//  =====================================================================================

    /// for 1st extra endpoint used in merchantService.java
    // this method calculate the total price of all product within 1 category:
    public double totalInCategoryPrice(Integer categoryId){
        double counter = 0;
        List<Product> productList = productRepository.findAll();

        for (Product product : productList){
            if(product.getCategoryId().equals(categoryId)){
                counter = counter + product.getPrice();
            }
        }
        return counter;
    }


    // number of product within category:
    public int numberOfProduct(Integer categoryId){
        int counter = 0;
        List<Product> productList = productRepository.findAll();

        for (Product product : productList){
            if(product.getCategoryId().equals(categoryId)){
                counter++;
            }
        }
        return counter;
    }


    public double minPrice (Integer categoryId){
        double min = Integer.MAX_VALUE;
        List<Product> productList = productRepository.findAll();

        for (Product product : productList){
            if(product.getPrice() < min){
                min = product.getPrice();
            }
        }
        return min;
    }

    public double maxPrice (Integer categoryId){
        double max = Integer.MIN_VALUE;
        List<Product> productList = productRepository.findAll();

        for (Product product : productList){
            if(product.getPrice() > max){
                max = product.getPrice();
            }
        }
        return max;
    }

 //  ======================================================================================



    //  ======================================================================================
    /// 2nd extra endpoint to get product within date and rate
    public List<Product> getByNameDateRate(String name, LocalDate start, LocalDate end, double rate) {

        List<Product> allProducts = productRepository.findAll();
        List<Product> filteredList = new ArrayList<>();

        for (Product product : allProducts) {
            if (product.getName().equalsIgnoreCase(name) &&
                    (product.getDate().isEqual(start) || product.getDate().isAfter(start)) &&
                    (product.getDate().isEqual(end) || product.getDate().isBefore(end)) &&
                    product.getRate() >= rate) {
                filteredList.add(product);
            }
        }
        return filteredList;
    }
//  ======================================================================================



    /// 5th extra endpoint:
    public String rateTrend(Integer productId) {
        Product product = productRepository.getById(productId);

        if (product.getId() == null) {
            return "product does not exist";
        }

        double currentRate = product.getRate();
        double previousRate = product.getPreviousRate();
        String status;

        if (currentRate > previousRate) {
            double percentage = percentageOfChange(currentRate, previousRate);
            status = "improvement +" + percentage + "%";
        } else if (currentRate < previousRate) {
            double percentage = percentageOfChange(currentRate, previousRate);
            status = "dropping " + percentage + "%";
        } else {
            status = "rate is stable";
        }

        return "Product: " + product.getName() +
                "Current Rate: " + currentRate +
                "Previous Rate: " + previousRate +
                "Trend: " + status;
    }

    public double percentageOfChange(double currRate, double preRate) {
        return ((currRate - preRate) / preRate) * 100;
    }










}
