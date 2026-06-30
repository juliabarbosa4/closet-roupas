package br.edu.ifms.trabalho3.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.edu.ifms.trabalho3.model.Ocasiao;
import br.edu.ifms.trabalho3.repository.OcasiaoRepository;

// Item 5: @Component que popula a tabela Ocasiao automaticamente ao iniciar
@Component
public class CarregadoraDados implements CommandLineRunner {

	@Autowired
	private OcasiaoRepository ocasiaoRepository;

	@Override
	public void run(String... args) throws Exception {
		String[] ocasioes = {"CASUAL", "TRABALHO", "FESTA", "ACADEMIA"};

		for (String ocasiaoStr : ocasioes) {
			Ocasiao ocasiao = ocasiaoRepository.findByOcasiao(ocasiaoStr);
			if (ocasiao == null) {
				ocasiao = new Ocasiao(ocasiaoStr);
				ocasiaoRepository.save(ocasiao);
			}
		}
	}

}
