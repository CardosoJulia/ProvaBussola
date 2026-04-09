package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


@Data
@Entity
public class modelVeiculo {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    private String anoFabricacao;
    private String placa;


}
