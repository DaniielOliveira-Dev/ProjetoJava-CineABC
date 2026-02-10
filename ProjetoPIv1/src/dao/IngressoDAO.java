/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connections.ConexaoBD;
import java.util.List;
import java.util.ArrayList;
import models.IIngressoCRUD;
import models.Ingresso;
import java.sql.*;

public class IngressoDAO implements IIngressoCRUD {

    private SessaoDAO sessaoDAO = new SessaoDAO();
    
    @Override
    public void cadastrarIngresso(Ingresso objIngresso) throws Exception {
        String sqlIngresso = "INSERT INTO Ingresso (tipoIngresso, valorIngresso, poltrona, idSessaoFK) VALUES (?, ?, ?, ?)";

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psIngresso = conexao.prepareStatement(sqlIngresso)) {

            psIngresso.setString(1, objIngresso.isMeiaEntrada() ? "MEIA" : "INTEIRA");
            psIngresso.setDouble(2, objIngresso.getValorIngresso());
            psIngresso.setString(3, objIngresso.getPoltrona());
            psIngresso.setInt(4, objIngresso.getIdSessaoFK());

            psIngresso.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Erro ao cadastrar ingresso.", e);
        }
    }

    @Override
    public List<Ingresso> listarIngresso() throws Exception {
    List<Ingresso> ingressos = new ArrayList<>();
        String sqlIngresso = "SELECT * FROM Ingresso";

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psIngresso = conexao.prepareStatement(sqlIngresso);
             ResultSet rsIngresso = psIngresso.executeQuery()) {

            while (rsIngresso.next()) {
                Ingresso objIngresso = new Ingresso();
                
                objIngresso.setIdIngresso(rsIngresso.getInt("idIngresso"));
                objIngresso.setPoltrona(rsIngresso.getString("poltrona"));
                objIngresso.setValorIngresso((float) rsIngresso.getDouble("valorIngresso"));

                String tipo = rsIngresso.getString("tipoIngresso");
                objIngresso.setMeiaEntrada(tipo.equals("MEIA"));

                int idSessao = rsIngresso.getInt("idSessaoFK");
                objIngresso.setIdSessaoFK(idSessao);

                ingressos.add(objIngresso);
            }

        } catch (SQLException e) {
            throw new Exception("Erro ao listar ingressos.", e);
        }

        return ingressos;
    }

    @Override
    public Ingresso buscarIngresso(int idIngresso) throws Exception {
    String sqlIngresso = "SELECT * FROM Ingresso WHERE idIngresso = ?";
        Ingresso ingresso = null;

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psIngresso = conexao.prepareStatement(sqlIngresso)) {

            psIngresso.setInt(1, idIngresso);
            ResultSet rsIngresso = psIngresso.executeQuery();

            if (rsIngresso.next()) {
                ingresso = new Ingresso();

                ingresso.setIdIngresso(rsIngresso.getInt("idIngresso"));
                ingresso.setPoltrona(rsIngresso.getString("poltrona"));
                ingresso.setValorIngresso((float) rsIngresso.getDouble("valorIngresso"));

                String tipo = rsIngresso.getString("tipoIngresso");
                ingresso.setMeiaEntrada(tipo.equals("MEIA"));

                int idSessao = rsIngresso.getInt("idSessaoFK");
                ingresso.setIdSessaoFK(idSessao);
            }

        } catch (SQLException e) {
            throw new Exception("Erro ao buscar ingresso.", e);
        }

        return ingresso;
    }

    @Override
    public void alterarIngresso(Ingresso objIngresso) throws Exception {
    String sqlIngresso = "UPDATE Ingresso SET tipoIngresso = ?, valorIngresso = ?, poltrona = ?, idSessaoFK = ? WHERE idIngresso = ?";

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psIngresso = conexao.prepareStatement(sqlIngresso)) {

            psIngresso.setString(1, objIngresso.isMeiaEntrada() ? "MEIA" : "INTEIRA");
            psIngresso.setDouble(2, objIngresso.getValorIngresso());
            psIngresso.setString(3, objIngresso.getPoltrona());
            psIngresso.setInt(4, objIngresso.getIdSessaoFK());
            psIngresso.setInt(5, objIngresso.getIdIngresso());

            psIngresso.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Erro ao atualizar ingresso.", e);
        }
    }

    @Override
    public void excluirIngresso(int idIngresso) throws Exception {
    String sqlIngresso = "DELETE FROM Ingresso WHERE idIngresso = ?";

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psIngresso = conexao.prepareStatement(sqlIngresso)) {

            psIngresso.setInt(1, idIngresso);
            psIngresso.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Erro ao excluir ingresso.", e);
        }
    }
    
    public boolean poltronaExiste(int idSessao, String poltrona) throws Exception {
        String sqlIngresso = "SELECT COUNT(*) FROM Ingresso WHERE idSessaoFK = ? AND poltrona = ?";

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psIngresso = conexao.prepareStatement(sqlIngresso)) {

            psIngresso.setInt(1, idSessao);
            psIngresso.setString(2, poltrona);

            ResultSet rsIngresso = psIngresso.executeQuery();

            if (rsIngresso.next()) {
                return rsIngresso.getInt(1) > 0;
            }

        } catch (SQLException e) {
            throw new Exception("Erro ao verificar poltrona ocupada.", e);
        }

        return false;
    }
    
}
