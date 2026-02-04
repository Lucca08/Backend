package com.example.empresaUsuario.Dto;
import lombok.Data;
import java.time.LocalDate;

@Data
public class UsuarioResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private String dataNascimento;
    private EmpresaResponseDTO empresa;
}