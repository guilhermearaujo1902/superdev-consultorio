package controller;

import DAO.GenericDAO;
import DAO.PacienteDAO;
import model.Paciente;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteController {

    public String insert(Paciente paciente) throws Exception {
        GenericDAO dao = new PacienteDAO();
        boolean isCadastrado = dao.insert(paciente);
        if (isCadastrado) {
            return "Cadastro realizado com sucesso!";
        } else {
            return "Erro ao cadastrar!";
        }
    }

    public List<Paciente> getAll() throws Exception {
        List<Paciente> pacienteList = new ArrayList<>();
        GenericDAO dao = new PacienteDAO();
        List<Object> listaGenerica = dao.getAll();

        for (Object objetoGenerico : listaGenerica) {
            pacienteList.add( (Paciente) objetoGenerico);
        }

        return pacienteList;
    }

    public Paciente getById(int id) throws Exception {
        GenericDAO dao = new PacienteDAO();
        return (Paciente) dao.getById(id);
    }

    public void delete(int id) throws Exception {
        Paciente pacienteEncontrado = this.getById(id);

        if (pacienteEncontrado == null) {
            JOptionPane.showMessageDialog(
                    null,
                    "Nâo foi encontrado registro para o código " + id);
        } else {
            GenericDAO dao = new PacienteDAO();
            dao.delete(id);
            JOptionPane.showMessageDialog(
                    null,
                    "*** Registro excluído com sucesso! ***\n" +
                            "\nCódigo: " + pacienteEncontrado.getId() +
                            "\nNome: " + pacienteEncontrado.getNome()
            );
        }

    }

    public void update(Paciente paciente) throws Exception {
        GenericDAO dao = new PacienteDAO();
        if (dao.update(paciente) == true) {
            JOptionPane.showMessageDialog(
                    null,
                    paciente.getNome() + " foi atualizado com sucesso!"
            );
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Não foi possível alterar o registro " + paciente.getNome()
            );
        }
    }

}
