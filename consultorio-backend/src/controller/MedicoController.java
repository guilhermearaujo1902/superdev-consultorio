package controller;

import DAO.GenericDAO;
import DAO.MedicoDAO;
import DAO.PacienteDAO;
import model.Medico;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class MedicoController {

    public String insert(Medico medico) throws Exception {
        GenericDAO dao = new MedicoDAO();
        boolean isCadastrado = dao.insert(medico);
        if (isCadastrado) {
            return "Cadastro realizado com sucesso!";
        } else {
            return "Erro ao cadastrar!";
        }
    }

    public List<Medico> getAll() throws Exception {
        List<Medico> medicoList = new ArrayList<>();
        GenericDAO dao = new MedicoDAO();
        List<Object> listaGenerica = dao.getAll();

        for (Object objetoGenerico : listaGenerica) {
            medicoList.add( (Medico) objetoGenerico);
        }

        return medicoList;
    }

    public Medico getById(int id) throws Exception {
        GenericDAO dao = new MedicoDAO();
        return (Medico) dao.getById(id);
    }

    public void delete(int id) throws Exception {
        Medico medicoEncontrado = this.getById(id);

        if (medicoEncontrado == null) {
            JOptionPane.showMessageDialog(
                    null,
                    "Nâo foi encontrado registro para o código " + id);
        } else {
            GenericDAO dao = new PacienteDAO();
            dao.delete(id);
            JOptionPane.showMessageDialog(
                    null,
                    "*** Registro excluído com sucesso! ***\n" +
                            "\nCódigo: " + medicoEncontrado.getId() +
                            "\nNome: " + medicoEncontrado.getNome()
            );
        }

    }

    public void update(Medico medico) throws Exception {
        GenericDAO dao = new MedicoDAO();
        if (dao.update(medico) == true) {
            JOptionPane.showMessageDialog(
                    null,
                    medico.getNome() + " foi atualizado com sucesso!"
            );
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Não foi possível alterar o registro " + medico.getNome()
            );
        }
    }

}
