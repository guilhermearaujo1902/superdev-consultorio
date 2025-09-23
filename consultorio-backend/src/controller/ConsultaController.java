package controller;

import DAO.ConsultaDAO;
import model.Consulta;
import model.Paciente;

import javax.swing.*;
import java.util.List;

public class ConsultaController {

    public void realizar(Consulta consulta) throws Exception {
        ConsultaDAO dao = new ConsultaDAO();
        boolean consultaSucesso = dao.realizar(consulta);

        if (consultaSucesso) {
            JOptionPane.showMessageDialog(null, "Consulta realizada com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Erro ao realizar consulta...");
        }
    }

    public void imprimirListaPacientesPorMedico(int idMedico) throws Exception {
        StringBuilder impressaoListaPaciente = new StringBuilder();
        impressaoListaPaciente.append("*** Lista de Pacientes ***\n");
        impressaoListaPaciente.append("\nCódigo ");
        impressaoListaPaciente.append(" Nome ");
        impressaoListaPaciente.append(" Convenio ");

        ConsultaDAO dao = new ConsultaDAO();
        List<Paciente> pacienteList = dao.getPacientesByMedicoId(idMedico);
        for (Paciente paciente : pacienteList) {
            impressaoListaPaciente.append("\n");
            impressaoListaPaciente.append(paciente.getId()).append(" ");
            impressaoListaPaciente.append(paciente.getNome()).append(" ");
            impressaoListaPaciente.append(paciente.getConvenio());
        }

        JOptionPane.showMessageDialog(null, impressaoListaPaciente);
    }

}
