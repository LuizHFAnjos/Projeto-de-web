package LuizHFAnjos.com.github.Biblioteca.service;

import LuizHFAnjos.com.github.Biblioteca.DTO.LivroDTO;
import LuizHFAnjos.com.github.Biblioteca.mapper.LivroMapper;
import LuizHFAnjos.com.github.Biblioteca.model.LivroEntity;
import LuizHFAnjos.com.github.Biblioteca.repository.LivroRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;
    private final LivroMapper livroMapper;

    public void salvar(LivroDTO dto) {
        LivroEntity entity = livroMapper.toEntity(dto);
        livroRepository.save(entity);
    }

    public List<LivroDTO> listar() {
        return livroRepository.findAll().stream()
                .map(livroMapper::toDTO)
                .collect(Collectors.toList());
    }

    public void deletar(Long id) {
        livroRepository.deleteById(id);
    }

    // Buscar livros pelo nome (usado no autocomplete)
    public List<LivroDTO> buscarPorNome(String nome) {
        return livroRepository.findByNomeStartingWithIgnoreCase(nome)
                .stream()
                .map(livroMapper::toDTO)
                .collect(Collectors.toList());
    }

    public LivroDTO buscarPorId(Long id) {
        return livroRepository.findById(id)
            .map(livroMapper::toDTO)
            .orElseThrow(() -> new RuntimeException("Livro não encontrado"));
    }

}


