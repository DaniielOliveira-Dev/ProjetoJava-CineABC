/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connections.ConexaoBD;
import java.sql.Date;
import java.util.List;
import models.ISessaoCRUD;
import models.Sessao;
import java.util.ArrayList;
import java.sql.*;

public class SessaoDAO implements ISessaoCRUD{

    @Override
    public void cadastrarSessao(Sessao objSessao) throws Exception {
    String sqlSessao = "INSERT INTO Sessao (idFilmeFK, idSalaFK, nomeSessao, dataSessao, horarioSessao) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSessao = conexao.prepareStatement(sqlSessao)) {
            
            psSessao.setInt(1, objSessao.getIdFilmeFK());
            psSessao.setInt(2, objSessao.getIdSalaFK());
            psSessao.setString(3, objSessao.getNomeSessao());
            psSessao.setDate(4, Date.valueOf(objSessao.getDataSessao())); //LocalDate -> Date
            psSessao.setString(5, objSessao.getHorarioSessao());
            psSessao.executeUpdate();
            
        } catch (SQLException erro) {
            throw new Exception("Erro ao cadastrar sala", erro);
        }
    }

    @Override
    public List<Sessao> listarSessao() throws Exception {
    ArrayList<Sessao> lista = new ArrayList<>();
        String sqlSessao = "SELECT * FROM Sessao";

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSessao = conexao.prepareStatement(sqlSessao);
             ResultSet rsSessao = psSessao.executeQuery()) {

            while (rsSessao.next()) {
                Sessao objSessao = new Sessao();

                objSessao.setIdSessao(rsSessao.getInt("idSessao"));
                objSessao.setIdFilmeFK(rsSessao.getInt("idFilmeFK"));
                objSessao.setIdSalaFK(rsSessao.getInt("idSalaFK"));
                objSessao.setNomeSessao(rsSessao.getString("nomeSessao"));
                objSessao.setDataSessao(rsSessao.getDate("dataSessao").toLocalDate());
                objSessao.setHorarioSessao(rsSessao.getString("horarioSessao"));

                lista.add(objSessao);
            }

        } catch (SQLException e) {
            throw new Exception("Erro ao listar sessões.", e);
        }

        return lista;
    }

    @Override
    public Sessao buscarSessao(int idSessao) throws Exception {
    String sqlSessao = "SELECT * FROM Sessao WHERE idSessao = ?";
        Sessao sessao = null;

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSessao = conexao.prepareStatement(sqlSessao)) {

            psSessao.setInt(1, idSessao);
            ResultSet rs = psSessao.executeQuery();

            if (rs.next()) {
                sessao = new Sessao();

                sessao.setIdSessao(rs.getInt("idSessao"));
                sessao.setIdFilmeFK(rs.getInt("idFilmeFK"));
                sessao.setIdSalaFK(rs.getInt("idSalaFK"));
                sessao.setNomeSessao(rs.getString("nomeSessao"));
                sessao.setDataSessao(rs.getDate("dataSessao").toLocalDate());
                sessao.setHorarioSessao(rs.getString("horarioSessao"));
            }

        } catch (SQLException e) {
            throw new Exception("Erro ao buscar sessão por ID.", e);
        }

        return sessao; 
    }

    @Override
    public void alterarSessao(Sessao objSessao) throws Exception {
    String sqlSessao = "UPDATE Sessao SET idFilmeFK = ?, idSalaFK = ?, nomeSessao = ?, "
                   + "dataSessao = ?, horarioSessao = ? WHERE idSessao = ?";

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSessao = conexao.prepareStatement(sqlSessao)) {

            psSessao.setInt(1, objSessao.getIdFilmeFK());
            psSessao.setInt(2, objSessao.getIdSalaFK());
            psSessao.setString(3, objSessao.getNomeSessao());
            psSessao.setDate(4, Date.valueOf(objSessao.getDataSessao()));
            psSessao.setString(5, objSessao.getHorarioSessao());
            psSessao.setInt(6, objSessao.getIdSessao());

            psSessao.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Erro ao atualizar sessão.", e);
        }
    }

    @Override
    public void excluirSessao(int idSessao) throws Exception {
String sqlSessao = "DELETE FROM Sessao WHERE idSessao = ?";

        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSessao = conexao.prepareStatement(sqlSessao)) {

            psSessao.setInt(1, idSessao);
            psSessao.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Erro ao excluir sessão.", e);
        }
    }
    
}
