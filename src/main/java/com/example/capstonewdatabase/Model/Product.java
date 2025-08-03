package com.example.capstonewdatabase.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "name must not be empty")
    @Size(min = 4,max = 12, message = "name length between 4-12")
    @Column(columnDefinition = "varchar(12) not null")
    private String name;


    @NotNull(message = "price must not be empty")
    @Positive(message = "price should be positive")
    @Column(columnDefinition = "double not null")
    private Double price;


    @NotNull(message = "category id must not be empty")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;


    // new added attribute for extra end-point (filter for user on certain values of rate and date) :
    /// added for second endpoint
    @NotNull(message = "rate can't be empty")
    @Min(value = 0)
    @Max(value = 5)
    @Column(columnDefinition = "double not null")
    private Double rate;


    @PastOrPresent(message = "date can't be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "DATE")
    private LocalDate date;



    ///  added for 5th end-point:
    // this variable doesn't change or seen by user:
    private double previousRate;



}