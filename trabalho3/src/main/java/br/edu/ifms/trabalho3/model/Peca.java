package br.edu.ifms.trabalho3.model;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "PECA")
public class Peca {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotEmpty(message = "O nome é obrigatório")
	@Size(min = 2, message = "O nome deve ter no mínimo 2 caracteres")
	private String nome;

	@NotEmpty(message = "A marca é obrigatória")
	private String marca;

	@NotEmpty(message = "O tamanho é obrigatório")
	private String tamanho;

	@NotEmpty(message = "A cor é obrigatória")
	private String cor;

	// Item 4: relacionamento ManyToMany com Ocasiao
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "peca_ocasiao",
	           joinColumns = @JoinColumn(name = "peca_id"),
	           inverseJoinColumns = @JoinColumn(name = "ocasiao_id"))
	private List<Ocasiao> ocasioes;

	public List<Ocasiao> getOcasioes() {
		return ocasioes;
	}

	public void setOcasioes(List<Ocasiao> ocasioes) {
		this.ocasioes = ocasioes;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getTamanho() {
		return tamanho;
	}

	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cor, id, marca, nome, tamanho);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Peca other = (Peca) obj;
		return Objects.equals(cor, other.cor) && Objects.equals(id, other.id)
				&& Objects.equals(marca, other.marca) && Objects.equals(nome, other.nome)
				&& Objects.equals(tamanho, other.tamanho);
	}

}
