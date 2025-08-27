package LuizHFAnjos.com.github.Biblioteca.controller;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import LuizHFAnjos.com.github.Biblioteca.DTO.LivroDTO;
import LuizHFAnjos.com.github.Biblioteca.service.LivroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService livroService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("livros", livroService.listar());
        return "listar";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("livroDTO", new LivroDTO());
        return "form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("livroDTO") LivroDTO livroDTO,
                         @RequestParam("capaFile") MultipartFile capaFile) throws IOException {

        if (!capaFile.isEmpty()) {
            String uploadDir = "uploads"; // pasta raiz do projeto
            String fileName = UUID.randomUUID() + "_" + capaFile.getOriginalFilename();
            Path caminho = Paths.get(uploadDir, fileName);

            Files.createDirectories(caminho.getParent()); // cria pasta se não existir
            Files.copy(capaFile.getInputStream(), caminho, StandardCopyOption.REPLACE_EXISTING);

            // URL pública para o Thymeleaf
            livroDTO.setCapaUrl("/uploads/" + fileName);
        }

        livroService.salvar(livroDTO);
        return "redirect:/livros";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        LivroDTO livroDTO = livroService.buscarPorId(id); // precisa existir no service
        model.addAttribute("livroDTO", livroDTO);
        return "form"; // reaproveita o mesmo formulário
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        livroService.deletar(id);
        return "redirect:/livros";
    }

    @GetMapping("/search")
    @ResponseBody
    public List<LivroDTO> search(@RequestParam String nome) {
        return livroService.buscarPorNome(nome);
    }
}
