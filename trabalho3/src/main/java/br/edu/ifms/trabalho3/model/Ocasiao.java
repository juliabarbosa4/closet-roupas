package br.edu.ifms.trabalho3.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Ocasiao {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String ocasiao;

	public Ocasiao() {}

	public Ocasiao(String ocasiao) {
		super();
		this.ocasiao = ocasiao;
	}

	@ManyToMany(mappedBy = "ocasioes", fetch = FetchType.EAGER)
	private List<Peca> pecas;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOcasiao() {
		return ocasiao;
	}

	public void setOcasiao(String ocasiao) {
		this.ocasiao = ocasiao;
	}

	public List<Peca> getPecas() {
		return pecas;
	}

	public void setPecas(List<Peca> pecas) {
		this.pecas = pecas;
	}

}
