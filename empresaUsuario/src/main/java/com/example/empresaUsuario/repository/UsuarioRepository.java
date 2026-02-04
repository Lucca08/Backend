package com.example.empresaUsuario.repository;

import com.example.empresaUsuario.modal.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    public Optional<Usuario> findByEmail(String email);
    public List<Usuario> findByEmpresaId(Long empresaId);
    public List<Usuario> findByEndereco(String endereco);

}