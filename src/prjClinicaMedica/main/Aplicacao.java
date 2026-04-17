package prjClinicaMedica.main;

import prjClinicaMedica.model.Consulta;
import prjClinicaMedica.model.Especialidade;
import prjClinicaMedica.model.Medico;
import prjClinicaMedica.model.Paciente;

public class Aplicacao {

	public static void main(String[] args) {

		Paciente paciente = new Paciente(1, "Joana de Souza Oliveira", "123", "9999", "P001", "Unimed");

		Medico medico = new Medico(2, "Dr João Antônio Pedrozo", "456", "8888", 12345, Especialidade.CARDIOLOGIA);

		Consulta consulta = paciente.agendarConsulta(medico, "20/04", "14:00");

		consulta.exibirConsulta();
	}
}