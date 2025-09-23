package DAO;

import model.Consulta;
import model.Paciente;
import util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    private Connection conn;

    public  ConsultaDAO() throws Exception {
        try {
            this.conn = ConnectionFactory.getConnection();
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    public boolean realizar(Consulta consulta) {
        PreparedStatement stmt = null;
        String sql = "INSERT INTO consulta (data, status, id_medico, id_paciente) VALUES (?,?,?,?)";
        try {
            stmt = this.conn.prepareStatement(sql);
            stmt.setDate(1, consulta.getData());
            stmt.setBoolean(2, true);
            stmt.setInt(3, consulta.getMedico().getId());
            stmt.setInt(4, consulta.getPaciente().getId());
            stmt.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            this.closeConnection(stmt, null);
        }
    }

    public List<Paciente> getPacientesByMedicoId(int idMedico) {
        List<Paciente> pacienteList = new ArrayList<>();
        PreparedStatement stmt;
        ResultSet rs = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ");
        sql.append("p.id as idPaciente, ");
        sql.append("p.nome as nomePaciente ");
        sql.append("FROM ");
        sql.append("consulta c ");
        sql.append("INNER JOIN medico m ON c.id_medico = m.id ");
        sql.append("INNER JOIN paciente p ON c.id_paciente = p.id ");
        sql.append("WHERE ");
        sql.append("m.id = ? ");
        try {
            stmt = this.conn.prepareStatement(sql.toString());
            stmt.setInt(1, idMedico);
            rs = stmt.executeQuery();
            while (rs.next()) {
                Paciente paciente = new Paciente();
                paciente.setId(rs.getInt("idPaciente"));
                paciente.setNome(rs.getString("nomePaciente"));
                pacienteList.add(paciente);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pacienteList;
    }

    private void closeConnection(PreparedStatement stmt, ResultSet rs) {
        try {
            ConnectionFactory.closeConnection(conn, stmt, rs);
        } catch (Exception ex) {
            System.out.println("Problemas ao fechar conexão. Erro: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

}
