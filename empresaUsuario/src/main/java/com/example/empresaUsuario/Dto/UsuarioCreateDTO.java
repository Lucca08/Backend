package com.example.empresaUsuario.Dto;
import lombok.Data;

@Data
public class UsuarioCreateDTO {
    private String nome;
    private String email;
    private String dataNascimento;
    private Long empresaId;
}
