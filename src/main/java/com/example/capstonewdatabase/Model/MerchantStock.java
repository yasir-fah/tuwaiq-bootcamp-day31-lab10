package com.example.capstonewdatabase.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // inject product service at this class service:
    @NotNull(message = "product id must not be empty")
    @Column(columnDefinition = "int not null")
    private Integer productId;

    // inject product service at this class service
    @NotNull(message = "merchant id must not be empty")
    @Column(columnDefinition = "int not null")
    private Integer merchantId;

    @NotNull(message = "stock must not be empty")
    @Min(value = 11, message = "stock must be above 10 at start !")
    @Column(columnDefinition = "int not null")
    private Integer stock;


}