package com.example.capstonewdatabase.Respository;


import com.example.capstonewdatabase.Model.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository extends JpaRepository<Merchant,Integer> {
}
