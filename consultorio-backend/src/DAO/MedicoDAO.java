package DAO;

import model.Medico;
import util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO implements GenericDAO {

    private Connection conn;

    public MedicoDAO() throws Exception {
        try {
            this.conn = ConnectionFactory.getConnection();
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public List<Object> getAll() {
        List<Object> medicoList = new ArrayList<>();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String sql = "SELECT id, nome, convenio FROM medico ORDER BY id";

        try {
            stmt = this.conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Medico medico = new Medico();
                medico.setId(rs.getInt("id"));
                medico.setNome(rs.getString("nome"));
                medico.setConvenio(rs.getString("convenio"));

                medicoList.add(medico);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeConnection(stmt, rs);
        }
        return medicoList;
    }

    @Override
    public Object getById(int id) {
        Medico medicoEncontrado = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String sql = "SELECT id, nome, convenio FROM medico WHERE id = ?";
        try {
            stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                medicoEncontrado = new Medico();
                medicoEncontrado.setId(rs.getInt("id"));
                medicoEncontrado.setNome(rs.getString("nome"));
                medicoEncontrado.setConvenio(rs.getString("convenio"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeConnection(stmt, rs);
        }

        return medicoEncontrado;
    }

    @Override
    public Boolean insert(Object object) {
        Medico medico = (Medico) object;
        PreparedStatement stmt = null;
        String sql = "INSERT INTO medico (nome, convenio) VALUES (?,?)";

        try {
            stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, medico.getNome());
            stmt.setString(2, medico.getConvenio());
            stmt.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Problemas ao inserir medico. Erro: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            this.closeConnection(stmt, null);
        }
    }

    @Override
    public Boolean update(Object object) {
        Medico medico = (Medico) object;
        PreparedStatement stmt = null;
        String sql = "UPDATE medico SET nome = ?, convenio = ? WHERE id = ?";

        try {
            stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, medico.getNome());
            stmt.setString(2, medico.getConvenio());
            stmt.setInt(3, medico.getId());
            stmt.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Problemas ao alterar medico. Erro: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            this.closeConnection(stmt, null);
        }
    }

    @Override
    public void delete(int id) {
        PreparedStatement stmt = null;
        String sql = "DELETE FROM medico WHERE id = ?";
        try {
            stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeConnection(stmt, null);
        }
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
