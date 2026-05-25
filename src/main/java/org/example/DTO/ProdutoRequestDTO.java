package org.example.DTO;

import lombok.Data;

@Data
public class ProdutoRequestDTO {
    private String nome;
    private Double preco;
    private String categoria;
}