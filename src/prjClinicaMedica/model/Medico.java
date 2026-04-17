package prjClinicaMedica.model;

public class Medico extends Pessoa {

	private Especialidade especialidade;
	private int crm;

	public Medico(int id, String nome, String cpf, String telefone, int crm, Especialidade especialidade) {
		super(id, nome, cpf, telefone);
		this.crm = crm;
		this.especialidade = especialidade;
	}

	public Especialidade getEspecialidade() {
		return especialidade;
	}

	public void setEspecialidade(Especialidade especialidade) {
		this.especialidade = especialidade;
	}

	public int getCrm() {
		return crm;
	}

	public void setCrm(int crm) {
		this.crm = crm;
	}
}

