package com.example.empresaUsuario.Dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EmpresaCreateDTO{
    private String nome;
    private String endereco;
}