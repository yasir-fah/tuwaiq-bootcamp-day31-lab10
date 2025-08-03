package com.example.capstonewdatabase.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Merchant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "name must not be empty")
    @Size(min = 4,max = 15, message = "name should be at least 4 characters, at most 15")
    @Column(columnDefinition = "varchar(15) not null")
    private String name;

}