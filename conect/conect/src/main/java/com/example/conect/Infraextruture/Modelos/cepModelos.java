package com.example.conect.Infraextruture.Modelos;


import jakarta.persistence.*;
import lombok.Data;

import javax.annotation.processing.Generated;
@Entity
@Table(name = "tabela_cep")
@Data
public class cepModelos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 10)
    private String cep;
    @Column(length = 30)
    private String logradouro;
    @Column(length = 30)
    private String bairro;
    @Column(length = 30)
    private String localidade;
    @Column(length = 2)
    private String uf;

}
