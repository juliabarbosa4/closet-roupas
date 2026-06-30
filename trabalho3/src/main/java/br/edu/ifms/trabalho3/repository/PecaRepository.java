package br.edu.ifms.trabalho3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifms.trabalho3.model.Peca;

public interface PecaRepository extends JpaRepository<Peca, Long> {
	// Item 3: buscar pelo nome para verificar duplicidade
	Peca findByNome(String nome);
}
