package com.example.empresaUsuario.Service;
import lombok.Data;
import java.time.LocalDate;
import com.example.empresaUsuario.service.EmpresaService;

@Data
public class EmpresaService {
    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public EmpresaResponseDTO criarEmpresa(EmpresaCreateDTO dto){


        if(dto.getNome() == null || dto.getNome().isEmpty()) {
            throw new IllegalArgumentException("O nome da empresa é obrigatório.");
        }

        if(dto.getEndereco() == null || dto.getEndereco().isEmpty()) {
            throw new IllegalArgumentException("O endereço da empresa é obrigatório.");
        }

        if(dto.getEndereco().findByEmail(dto.getEndereco()).isPresent()) {
            throw new IllegalArgumentException("O endereço da empresa já existe.");
        }


        Empresa empresa = new Empresa();
        empresa.setNome(dto.getNome());
        empresa.setEndereco(dto.getEndereco());
        Empresa empresaSalva = empresaRepository.save(empresa);

        EmpresaResponseDTO response = new EmpresaResponseDTO();
        response.setId(empresaSalva.getId());
        response.setNome(empresaSalva.getNome());
        response.setEndereco(empresaSalva.getEndereco());
        return response;
    }

    public EmpresaResponseDTO getEmpresaById(Long id) {
        Empresa empresa = empresaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Empresa não encontrada com id: " + id));

        EmpresaResponseDTO response = new EmpresaResponseDTO();
        response.setId(empresa.getId());
        response.setNome(empresa.getNome());
        response.setEndereco(empresa.getEndereco());
        return response;
    }

    public List<EmpresaResponseDTO> getAllEmpresas() {
        List<Empresa> empresas = empresaRepository.findAll();
        return empresas.stream().map(empresa -> {
            EmpresaResponseDTO response = new EmpresaResponseDTO();
            response.setId(empresa.getId());
            response.setNome(empresa.getNome());
            response.setEndereco(empresa.getEndereco());
            return response;
        }).collect(Collectors.toList());
    }

    public void deleteEmpresa(Long id) {
        if (!empresaRepository.existsById(id)) {
            throw new IllegalArgumentException("Empresa não encontrada com id: " + id);
        }
        empresaRepository.deleteById(id);
    }

    public EmpresaResponseDTO addUsuarioParaEmpresa(Long empresaId, Long usuarioId) {
        Empresa empresa = empresaRepository.findById(empresaId)
                .orElseThrow(() -> new IllegalArgumentException("Empresa não encontrada com id: " + empresaId));

        

}

