package LuizHFAnjos.com.github.Biblioteca.mapper;


import LuizHFAnjos.com.github.Biblioteca.DTO.LivroDTO;
import LuizHFAnjos.com.github.Biblioteca.model.LivroEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface LivroMapper {

    // Converte LivroDTO para LivroEntity
    @Mapping(target = "id", source = "dto.id")
    LivroEntity toEntity(LivroDTO dto);

    // Converte LivroEntity para LivroDTO
    LivroDTO toDTO(LivroEntity entity);
}

