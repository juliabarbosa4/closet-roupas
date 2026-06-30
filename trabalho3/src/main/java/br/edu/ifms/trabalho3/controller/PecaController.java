package br.edu.ifms.trabalho3.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifms.trabalho3.model.Ocasiao;
import br.edu.ifms.trabalho3.model.Peca;
import br.edu.ifms.trabalho3.repository.OcasiaoRepository;
import br.edu.ifms.trabalho3.repository.PecaRepository;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/peca")
public class PecaController {

	@Autowired
	private PecaRepository pecaRepository;

	@Autowired
	private OcasiaoRepository ocasiaoRepository;

	// Exibe formulário de cadastro
	@GetMapping("/novo")
	public String adicionarPeca(Model model) {
		model.addAttribute("peca", new Peca());
		return "peca-cadastrar";
	}

	// Item 3 + Item 7: salva peça, valida nome duplicado e atribui ocasião CASUAL
	@PostMapping("/salvar")
	public String salvarPeca(@Valid Peca peca,
			BindingResult result, RedirectAttributes attributes,
			Model model) {

		if (result.hasErrors()) {
			return "peca-cadastrar";
		}

		// Item 3: verificar se já existe uma peça com o mesmo nome
		Peca pecaExistente = pecaRepository.findByNome(peca.getNome());
		if (pecaExistente != null) {
			model.addAttribute("nomeExiste", "Já existe uma peça cadastrada com este nome");
			return "peca-cadastrar";
		}

		// Item 7: ao cadastrar, associar obrigatoriamente a ocasião CASUAL
		Ocasiao ocasiaoCasual = ocasiaoRepository.findByOcasiao("CASUAL");
		List<Ocasiao> ocasioes = new ArrayList<Ocasiao>();
		ocasioes.add(ocasiaoCasual);
		peca.setOcasioes(ocasioes);

		pecaRepository.save(peca);
		attributes.addFlashAttribute("mensagem", "Peça cadastrada com sucesso!");
		return "redirect:/peca/novo";
	}

	// Item 8 (parte 1): listar todas as peças
	@RequestMapping("/listar")
	public String listarPecas(Model model) {
		model.addAttribute("pecas", pecaRepository.findAll());
		return "peca-listar";
	}

	// Apagar peça
	@GetMapping("/apagar/{id}")
	public String apagarPeca(@PathVariable("id") long id, Model model) {
		Peca peca = pecaRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
		pecaRepository.delete(peca);
		return "redirect:/peca/listar";
	}

	// Item 8: botão "Ocasiões" na listagem abre este método
	@GetMapping("/editarOcasiao/{id}")
	public String selecionarOcasiao(@PathVariable("id") long id, Model model) {

		Optional<Peca> pecaOptional = pecaRepository.findById(id);

		if (!pecaOptional.isPresent()) {
			throw new IllegalArgumentException("Peça inválida: " + id);
		}

		Peca peca = pecaOptional.get();

		model.addAttribute("peca", peca);

		// Item 8: carregar todas as ocasiões para exibir nos checkboxes
		model.addAttribute("listaOcasioes", ocasiaoRepository.findAll());

		return "peca-editar-ocasiao"; // Item 9: página HTML criada para isso
	}

	// Item 10: salva as ocasiões selecionadas para a peça
	@PostMapping("/editarOcasiao/{id}")
	public String atribuirOcasiao(@PathVariable("id") long id,
			@RequestParam(value = "ocs", required = false) int[] ocs,
			Peca peca, RedirectAttributes attributes) {

		// Item 10: validar se pelo menos uma ocasião foi marcada
		if (ocs == null) {
			attributes.addFlashAttribute("mensagem", "Pelo menos uma ocasião deve ser selecionada");
			return "redirect:/peca/editarOcasiao/" + id;
		} else {
			List<Ocasiao> ocasioes = new ArrayList<Ocasiao>();
			for (int i = 0; i < ocs.length; i++) {
				long idOcasiao = ocs[i];
				Optional<Ocasiao> ocasiaoOptional = ocasiaoRepository.findById(idOcasiao);
				if (ocasiaoOptional.isPresent()) {
					Ocasiao ocasiao = ocasiaoOptional.get();
					ocasioes.add(ocasiao);
				}
			}

			Optional<Peca> pecaOptional = pecaRepository.findById(id);
			if (pecaOptional.isPresent()) {
				Peca p = pecaOptional.get();
				p.setOcasioes(ocasioes);
				pecaRepository.save(p);
			}
		}

		return "redirect:/peca/listar";
	}

}
