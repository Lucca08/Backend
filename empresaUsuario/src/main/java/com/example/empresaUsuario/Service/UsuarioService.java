package com.example.empresaUsuario.Service;
import org.springframework.stereotype.Service;
import com.example.empresaUsuario.repository.UsuarioRepository;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    

    public UsuarioResponseDTO criarUsuario(UsuarioCreateDTO dto) {
        
        //validacoes
        if(dto.getEmail() == null || dto.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email não pode ser nulo ou vazio");
        }

        if(dto.getName() == null || dto.getName().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }


        if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        validarEmail(dto.getEmail());
        LocalDate dataNascimento = validateLocalDate(dto.getDataNascimento());
        validarMaiorIdade(dataNascimento);

        //criar usuario
        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setDataNascimento(dto.getDataNascimento());
        usuario.setEmpresaParceiraId(dto.getEmpresaParceiraId());  
        //salvar usuario
        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        //retornar response
        UsuarioResponseDTO response = new UsuarioResponseDTO();
        response.setId(usuarioSalvo.getId());
        response.setName(usuarioSalvo.getName());
        response.setEmail(usuarioSalvo.getEmail());
        response.setDataNascimento(usuarioSalvo.getDataNascimento().toString());
        response.setEmpresaParceiraId(usuarioSalvo.getEmpresaParceiraId());
        return response;
    }

    private LocalDate validateLocalDate(String dataNascimento) {
        try {
            return LocalDate.parse(dataNascimento);
        } catch (Exception e) {
            throw new IllegalArgumentException("Formato de data inválido");
        }
    }

    private void validarMaiorIdade(LocalDate dataNascimento) {
        if (dataNascimento.plusYears(18).isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Usuário deve ser maior de idade");
        }
    }

    private void validarEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (email == null || !email.matches(emailRegex)) {
            throw new IllegalArgumentException("Email inválido");
        }
    }


}
