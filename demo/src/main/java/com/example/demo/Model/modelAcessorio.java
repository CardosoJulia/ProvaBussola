package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity

public class modelAcessorio {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private long Id;
    private String acessorio;
}
