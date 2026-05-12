package com.guilherme.controleDeEquipamentos.models;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "tb_equipamentos")
@JsonPropertyOrder({ "id", "nome", "responsavel", "emprestado", "descricao" })
@Data
public class Equipamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nome;

    private String descricao;

    private boolean emprestado = false;

    private String responsavel;

}
