package prjClinicaMedica.model;

public enum Especialidade {

	CARDIOLOGIA("Cardiologia"),
	DERMATOLOGIA("Dermatologia"),
	PEDIATRIA("Pediatria"),
	ORTOPEDIA("Ortopedia");

	private String descricao;

	Especialidade(String descricao) {
		this.descricao = descricao;
	}

	public String getDescricao() {
		return descricao;
	}
}
