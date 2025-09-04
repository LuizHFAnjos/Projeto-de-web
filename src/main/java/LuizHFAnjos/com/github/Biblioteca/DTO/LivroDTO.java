package LuizHFAnjos.com.github.Biblioteca.DTO;

import LuizHFAnjos.com.github.Biblioteca.model.GeneroEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LivroDTO{
        Long id;

        @NotBlank(message = "O título é obrigatório")
        @Size(min = 2, max = 100, message = "O título deve ter entre 2 e 100 caracteres")
        String nome;

        @NotBlank(message = "O autor é obrigatório")
        @Size(min = 2, max = 100, message = "O autor deve ter entre 2 e 100 caracteres")
        String autor;

        @NotNull(message = "O ano de publicação é obrigatório")
        Integer anoPublicacao;

        String capaUrl;

        String pdfUrl;

        @Size(max = 2000)
        private String sinopse;

        private GeneroEnum genero;

        @Size(max = 1000)
        private String descricaoAutor;


 }

