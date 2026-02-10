
package dao;

import connections.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.Sala;
import models.ISalaCRUD;


public class SalaDAO implements ISalaCRUD {

    @Override
    public void cadastrarSala(Sala objSala) throws Exception {
    String sqlSala = "INSERT INTO Sala (nomeSala, capacidade) VALUES (?, ?)";
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSala = conexao.prepareStatement(sqlSala)) {
            
            psSala.setString(1, objSala.getNomeSala());
            psSala.setFloat(2, objSala.getCapacidade());
            psSala.executeUpdate();
            
        } catch (SQLException erro) {
            throw new Exception("Erro ao cadastrar sala", erro);
        }
    }

    @Override
    public List<Sala> listarSala() throws Exception {
       List<Sala> salas = new ArrayList<>();
        String sqlSala = "SELECT * FROM Sala";
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSala = conexao.prepareStatement(sqlSala);
             ResultSet rsSala = psSala.executeQuery()) {
             
            while (rsSala.next()) {
                Sala objSala = new Sala();
                objSala.setIdSala(rsSala.getInt("idSala"));
                objSala.setNomeSala(rsSala.getString("nomeSala"));
                objSala.setCapacidade(rsSala.getInt("capacidade"));
                salas.add(objSala);
            } 
        } catch (SQLException erro) {
            throw new Exception("Erro ao listar salas", erro);
    }
     
     return salas; 
    }

    @Override
    public Sala buscarSala(int idSala) throws Exception {
        String sqlSala = "SELECT * FROM Sala WHERE idSala = ?";
        Sala sala = null;
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSala = conexao.prepareStatement(sqlSala)) {
            
            psSala.setInt(1, idSala);
            ResultSet rsSala = psSala.executeQuery();
            
            if(rsSala.next()){
               sala = new Sala();
               sala.setIdSala(rsSala.getInt("idSala"));
               sala.setNomeSala(rsSala.getString("nomeSala"));
               sala.setCapacidade(rsSala.getInt("capacidade"));
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao buscar sala pelo ID", erro);
    }
    
    return sala;
        
    }

    @Override
    public void alterarSala(Sala objSala) throws Exception {
        String sqlSala = "UPDATE Sala SET nomeSala = ?, capacidade = ? WHERE idSala = ?";
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSala = conexao.prepareStatement(sqlSala)) {
            
            psSala.setString(1, objSala.getNomeSala());
            psSala.setFloat(2, objSala.getCapacidade());
            psSala.setInt(3, objSala.getIdSala());
            
            psSala.executeUpdate(); 
        } catch (SQLException erro) {
            throw new Exception("Erro ao atualizar sala", erro);
    }
    }

    @Override
    public void excluirSala(int idSala) throws Exception {
        String sqlSala = "DELETE FROM Sala WHERE idSala = ?";
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psSala = conexao.prepareStatement(sqlSala)) {
            
            psSala.setInt(1, idSala);
            psSala.executeUpdate();
        } catch (SQLException erro) {
            throw new Exception("Erro ao deletar sala", erro);
    }
}
 
    
}
