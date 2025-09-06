package LuizHFAnjos.com.github.Biblioteca.repository;

import LuizHFAnjos.com.github.Biblioteca.model.LivroEntity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivroEntity,Long> {

    List<LivroEntity> findByNomeContainingIgnoreCase(String nome);//para pesquisar o nome no html
    boolean existsByNome(String nome);
    boolean existsByNomeAndIdNot(String nome, Long id);
}
