package br.edu.ifms.trabalho3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifms.trabalho3.model.Ocasiao;

public interface OcasiaoRepository extends JpaRepository<Ocasiao, Long> {
	Ocasiao findByOcasiao(String ocasiao);
}
