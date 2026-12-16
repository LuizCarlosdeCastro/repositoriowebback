package br.com.ifba.repositoriowebback.infraestructure.config;

import br.com.ifba.repositoriowebback.categoria.dto.CategoriaPostRequestDto;
import br.com.ifba.repositoriowebback.categoria.service.CategoriaIService;
import br.com.ifba.repositoriowebback.fabricante.dto.FabricantePostRequestDto;
import br.com.ifba.repositoriowebback.fabricante.service.FabricanteIService;
import br.com.ifba.repositoriowebback.lote.dto.LotePostRequestDto;
import br.com.ifba.repositoriowebback.lote.service.LoteIService;
import br.com.ifba.repositoriowebback.produto.dto.ProdutoPostRequestDto;
import br.com.ifba.repositoriowebback.produto.repository.ProdutoIRepository;
import br.com.ifba.repositoriowebback.produto.service.ProdutoIService;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import br.com.ifba.repositoriowebback.usuario.service.UsuarioIService;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@Configuration
public class DadosIniciais {
    @Bean
    CommandLineRunner carregar(UsuarioIService usuarios, CategoriaIService categorias,
            FabricanteIService fabricantes, ProdutoIService catalogo, LoteIService lotes, ProdutoIRepository produtos) {
        return args -> {
            if (produtos.count() > 0) return;
            criar(usuarios, "Administrador", "admin@farmacia.com", "123456", "ADMIN", "admin");
            criar(usuarios, "Maria Cliente", "cliente@example.com", "123456", "CLIENTE", "cliente");
            Long remedios = categorias.salvar(new CategoriaPostRequestDto("Medicamentos")).getId();
            Long lab = fabricantes.salvar(new FabricantePostRequestDto("Laboratório Exemplo")).getId();
            Long a = catalogo.salvar(new ProdutoPostRequestDto("Dipirona 500mg", new BigDecimal("8.90"), 10, false, remedios, lab)).getId();
            Long b = catalogo.salvar(new ProdutoPostRequestDto("Amoxicilina 500mg", new BigDecimal("32.50"), 5, true, remedios, lab)).getId();
            lotes.salvar(new LotePostRequestDto(a, "D01", LocalDate.now().plusDays(45), 30));
            lotes.salvar(new LotePostRequestDto(b, "A01", LocalDate.now().plusYears(1), 4));
            lotes.salvar(new LotePostRequestDto(catalogo.salvar(new ProdutoPostRequestDto(
                    "Paracetamol 750mg", new BigDecimal("12.40"), 5, false, remedios, lab)).getId(), "L0", LocalDate.now().plusYears(1), 25));
            lotes.salvar(new LotePostRequestDto(catalogo.salvar(new ProdutoPostRequestDto(
                    "Ibuprofeno 400mg", new BigDecimal("18.90"), 5, false, remedios, lab)).getId(), "L1", LocalDate.now().plusYears(1), 25));
            lotes.salvar(new LotePostRequestDto(catalogo.salvar(new ProdutoPostRequestDto(
                    "Vitamina C 1g", new BigDecimal("24.00"), 5, false, remedios, lab)).getId(), "L2", LocalDate.now().plusYears(1), 25));
            lotes.salvar(new LotePostRequestDto(catalogo.salvar(new ProdutoPostRequestDto(
                    "Losartana 50mg", new BigDecimal("15.75"), 5, true, remedios, lab)).getId(), "L3", LocalDate.now().plusYears(1), 25));
        };
    }

    private void criar(UsuarioIService usuarios, String nome, String email, String senha, String tipo, String login) {
        Usuario u = new Usuario();
        u.setNome(nome);
        u.setEmail(email);
        u.setSenha(senha);
        u.setTipoUsuario(tipo);
        u.setLogin(login);
        u.setConfirmado(true);
        usuarios.save(u);
    }
}
