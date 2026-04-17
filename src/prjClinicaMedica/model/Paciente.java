package prjClinicaMedica.model;

public class Paciente extends Pessoa {

	private String numeroProntuario;
	private String convenio;

	public Paciente(int id, String nome, String cpf, String telefone, String numeroProntuario, String convenio) {
		super(id, nome, cpf, telefone);
		this.numeroProntuario = numeroProntuario;
		this.convenio = convenio;
	}

	public String getNumeroProntuario() {
		return numeroProntuario;
	}

	public void setNumeroProntuario(String numeroProntuario) {
		this.numeroProntuario = numeroProntuario;
	}

	public String getConvenio() {
		return convenio;
	}

	public void setConvenio(String convenio) {
		this.convenio = convenio;
	}

	// método de agendamento
	public Consulta agendarConsulta(Medico medico, String data, String horario) {
		return new Consulta(this, medico, data, horario);
	}
}
