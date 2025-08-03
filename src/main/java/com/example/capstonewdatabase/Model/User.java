package com.example.capstonewdatabase.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "username must not be empty")
    @Size(min = 6,max = 25, message = "username have to be more than 5 length, and 25 maximum")
    @Column(columnDefinition = "varchar(25) not null unique")
    private String username;


    @NotEmpty(message = "password must not be empty")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]+$", message = "password must have character and digits")
    @Size(min = 7,max = 25, message = "password have to be more than 6 length long, and 25 maximum")
    @Column(columnDefinition = "varchar(25) not null")
    private String password;  //password123


    @NotEmpty(message = "email must not be empty")
    @Email(message = "email should be valid !")
    @Column(columnDefinition = "VARCHAR(255) NOT NULL UNIQUE")
    private String email;


    @NotEmpty(message = "role must not be emtpy")
    @Pattern(regexp = "^(Admin|Customer)$", message = "role must be Admin|Customer")
    @Column(columnDefinition = "VARCHAR(20) NOT NULL")
    private String role;


    @NotNull(message = "balance must not be empty")
    @Positive(message = "balance should be positive")
    @Column(columnDefinition = "DOUBLE NOT NULL")
    private Double balance;


    /// additional attribute for login endpoint, later these variable should not be controlled by user:
    private boolean block;

    private int loginAttemptCounter;

    private LocalDateTime firstFailedAttempt;






}