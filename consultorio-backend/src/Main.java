import controller.MedicoController;
import controller.PacienteController;
import model.Medico;
import model.Paciente;

import javax.swing.*;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {

        PacienteController pacienteController = new PacienteController();
        MedicoController medicoController = new MedicoController();

        StringBuilder menuInicial = new StringBuilder();
        menuInicial.append("*** Menu Inicial do Sistema ***\n");
        menuInicial.append("\n[1] Paciente");
        menuInicial.append("\n[2] Médico");
        menuInicial.append("\n[3] Consulta");
        menuInicial.append("\n[0] Sair");
        menuInicial.append("\nEscolha uma opção");

        int opMenuInicial;
        do {
            opMenuInicial = Integer.parseInt(JOptionPane.showInputDialog(menuInicial));

            switch (opMenuInicial) {
                case 1:
                    StringBuilder menuPaciente = new StringBuilder();
                    menuPaciente.append("\n");
                    menuPaciente.append("\n[1] Cadastrar");
                    menuPaciente.append("\n[2] Alterar");
                    menuPaciente.append("\n[3] Excluir");
                    menuPaciente.append("\n[4] Buscar todos");
                    menuPaciente.append("\n[5] Buscar por ID");
                    menuPaciente.append("\n[0] Menu Inicial");

                    int opMenuPaciente;
                    do {
                        opMenuPaciente = Integer.parseInt(JOptionPane.showInputDialog(menuPaciente));

                        switch (opMenuPaciente) {
                            case 1:
                                String nome = JOptionPane.showInputDialog("Digite o nome");
                                String convenio = JOptionPane.showInputDialog("Digite o convênio");

                                Paciente novoPaciente = new Paciente();
                                novoPaciente.setNome(nome);
                                novoPaciente.setConvenio(convenio);

                                String msgCadastroPac = pacienteController.insert(novoPaciente);
                                JOptionPane.showMessageDialog(null, msgCadastroPac);
                                break;
                            case 2:
                                int idAlterar = Integer.parseInt(JOptionPane.showInputDialog("Digite o código para alterar o paciente"));
                                Paciente pacienteAlterar = pacienteController.getById(idAlterar);

                                if (pacienteAlterar != null) {

                                    String novoNome = JOptionPane.showInputDialog("Digite o novo nome");
                                    String novoConvenio = JOptionPane.showInputDialog("Digite o novo convênio");

                                    pacienteAlterar.setNome(novoNome);
                                    pacienteAlterar.setConvenio(novoConvenio);

                                    pacienteController.update(pacienteAlterar);
                                } else {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Registro não encontrado para o código " + idAlterar);
                                }
                                break;
                            case 3:
                                int idDelete = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do paciente para excluir"));
                                pacienteController.delete(idDelete);
                                break;
                            case 4:
                                StringBuilder impressaoListaPaciente = new StringBuilder();
                                impressaoListaPaciente.append("*** Lista de Pacientes ***\n");
                                impressaoListaPaciente.append("\nCódigo ");
                                impressaoListaPaciente.append(" Nome ");
                                impressaoListaPaciente.append(" Convenio ");

                                List<Paciente> pacienteList = pacienteController.getAll();
                                for (Paciente paciente : pacienteList) {
                                    impressaoListaPaciente.append("\n");
                                    impressaoListaPaciente.append(paciente.getId()).append(" ");
                                    impressaoListaPaciente.append(paciente.getNome()).append(" ");
                                    impressaoListaPaciente.append(paciente.getConvenio());
                                }

                                JOptionPane.showMessageDialog(null, impressaoListaPaciente);
                                break;
                            case 5:
                                int idBuscar = Integer.parseInt(JOptionPane.showInputDialog("Digite o ID para buscar o paciente"));
                                Paciente pacienteEncontrado = pacienteController.getById(idBuscar);
                                if (pacienteEncontrado != null) {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "*** Registro Encontrado! ***\n" +
                                                    "\nCódigo: " + pacienteEncontrado.getId() +
                                                    "\nNome: " + pacienteEncontrado.getNome() +
                                                    "\nConvênio: " + pacienteEncontrado.getConvenio());
                                } else {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Nenhum registro econtrado com o código " + idBuscar
                                    );
                                }
                                break;
                            case 0:
                                break;
                            default:
                                JOptionPane.showMessageDialog(null, "Opção inválida!");
                        }
                    } while (opMenuPaciente != 0);
                    break;
                case 2:
                    StringBuilder menuMedico = new StringBuilder();
                    menuMedico.append("\n");
                    menuMedico.append("\n[1] Cadastrar");
                    menuMedico.append("\n[2] Alterar");
                    menuMedico.append("\n[3] Excluir");
                    menuMedico.append("\n[4] Buscar todos");
                    menuMedico.append("\n[5] Buscar por ID");
                    menuMedico.append("\n[0] Menu Inicial");

                    int opmenuMedico;
                    do {

                        opmenuMedico = Integer.parseInt(JOptionPane.showInputDialog(menuMedico));
                        switch (opmenuMedico) {
                            case 1:
                                String nome = JOptionPane.showInputDialog("Digite o nome");
                                String convenio = JOptionPane.showInputDialog("Digite o convênio");

                                Medico novoMedico = new Medico();
                                novoMedico.setNome(nome);
                                novoMedico.setConvenio(convenio);

                                String msgCadastroPac = medicoController.insert(novoMedico);
                                JOptionPane.showMessageDialog(null, msgCadastroPac);
                                break;
                            case 2:
                                int idAlterar = Integer.parseInt(JOptionPane.showInputDialog("Digite o código para alterar o médico"));
                                Medico medicoAlterar = medicoController.getById(idAlterar);

                                if (medicoAlterar != null) {

                                    String novoNome = JOptionPane.showInputDialog("Digite o novo nome");
                                    String novoConvenio = JOptionPane.showInputDialog("Digite o novo convênio");

                                    medicoAlterar.setNome(novoNome);
                                    medicoAlterar.setConvenio(novoConvenio);

                                    medicoController.update(medicoAlterar);
                                } else {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Registro não encontrado para o código " + idAlterar);
                                }
                                break;
                            case 3:
                                int idDelete = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do médico para excluir"));
                                medicoController.delete(idDelete);
                                break;
                            case 4:
                                StringBuilder impressaoListaMedico = new StringBuilder();
                                impressaoListaMedico.append("*** Lista de Médicos ***\n");
                                impressaoListaMedico.append("\nCódigo ");
                                impressaoListaMedico.append(" Nome ");
                                impressaoListaMedico.append(" Convenio ");

                                List<Medico> medicoList = medicoController.getAll();
                                for (Medico medico : medicoList) {
                                    impressaoListaMedico.append("\n");
                                    impressaoListaMedico.append(medico.getId()).append(" ");
                                    impressaoListaMedico.append(medico.getNome()).append(" ");
                                    impressaoListaMedico.append(medico.getConvenio());
                                }

                                JOptionPane.showMessageDialog(null, impressaoListaMedico);
                                break;
                            case 5:
                                int idBuscar = Integer.parseInt(JOptionPane.showInputDialog("Digite o ID para buscar o médico"));
                                Medico medicoEncontrado = medicoController.getById(idBuscar);
                                if (medicoEncontrado != null) {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "*** Registro Encontrado! ***\n" +
                                                    "\nCódigo: " + medicoEncontrado.getId() +
                                                    "\nNome: " + medicoEncontrado.getNome() +
                                                    "\nConvênio: " + medicoEncontrado.getConvenio());
                                } else {
                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Nenhum registro econtrado com o código " + idBuscar
                                    );
                                }
                                break;
                            case 0:
                                break;
                            default:
                                JOptionPane.showMessageDialog(null, "Opção inválida!");
                        }

                    } while (opmenuMedico != 0);

                    break;
                case 3:
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "Saindo do sistema ...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }

        } while (opMenuInicial != 0);


    }
}