package com.example.empresaUsuario.modal;
import lombok.Data;
import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import com.example.empresaUsuario.modal.Empresa;


@Entity
@Table(name = "usuarios")
@Data
public class Usuario{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;

    private LocalDate dataNascimento;
    
    private String email;
   
    @ManyToOne
    @JoinColumn(name = "empresa_id")
    private Empresa empresa;

}