package LuizHFAnjos.com.github.Biblioteca.repository;

import LuizHFAnjos.com.github.Biblioteca.model.LivroEntity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivroEntity,Long> {

    List<LivroEntity> findByNomeStartingWithIgnoreCase(String nome);
}
