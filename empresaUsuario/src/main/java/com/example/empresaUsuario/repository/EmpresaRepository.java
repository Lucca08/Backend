package com.example.empresaUsuario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.empresaUsuario.modal.Empresa;
import java.util.Optional;


public interface EmpresaRepository extends JpaRepository<Empresa, Long>{
    public Optional<Empresa> findByEndereco(String endereco);
}