package dao;

import models.Filme;
import connections.ConexaoBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import models.IFilmeCRUD;

public class FilmeDAO implements IFilmeCRUD {
    
    @Override
    public void cadastrarFilme(Filme objFilme) throws Exception{
        String sqlFilme = "INSERT INTO Filme (tituloFilme) VALUES (?)";
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psFilme = conexao.prepareStatement(sqlFilme)) {
            
            psFilme.setString(1, objFilme.getTituloFilme());
            psFilme.executeUpdate();
            
        } catch (SQLException erro) {
            throw new Exception("Erro ao cadastrar filme", erro);
        }
    }
    
    @Override
    public List<Filme> listarFilme() throws Exception{
        List<Filme> filmes = new ArrayList<>();
        String sqlFilme = "SELECT * FROM Filme";
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psFilme = conexao.prepareStatement(sqlFilme);
             ResultSet rsFilme = psFilme.executeQuery()) {
             
            while (rsFilme.next()) {
            Filme objFilme = new Filme();
            objFilme.setIdFilme(rsFilme.getInt("idFilme"));
            objFilme.setTituloFilme(rsFilme.getString("tituloFilme"));

            filmes.add(objFilme); 
        }
        } catch (SQLException erro) {
            throw new Exception("Erro ao listar filmes", erro);
    }
     
     return filmes;
    }
    
    @Override
    public Filme buscarFilme(int idFilme) throws Exception{
        String sqlFilme = "SELECT * FROM Filme WHERE idFilme = ?";
        Filme filme = null;
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psFilme = conexao.prepareStatement(sqlFilme)) {
            
            psFilme.setInt(1, idFilme);
            ResultSet rsFilme = psFilme.executeQuery();
            
            if(rsFilme.next()){
               filme = new Filme();
               filme.setIdFilme(rsFilme.getInt("idFilme"));
               filme.setTituloFilme(rsFilme.getString("tituloFilme"));
               
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao buscar filme pelo ID", erro);
    }
    
    return filme;
    
    }

    @Override
    public void alterarFilme(Filme filme) throws Exception {
        String sqlFilme = "UPDATE Filme SET tituloFilme = ? WHERE idFilme = ?";
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psFilme = conexao.prepareStatement(sqlFilme)) {
            
            psFilme.setString(1, filme.getTituloFilme());
            psFilme.setInt(2, filme.getIdFilme());
            
            psFilme.executeUpdate(); 
        } catch (SQLException erro) {
            throw new Exception("Erro ao atualizar filme", erro);
    }
       
    }
    
    @Override
    public void excluirFilme(int idFilme) throws Exception {
        String sqlFilme = "DELETE FROM Filme WHERE idFilme = ?";
        
        try (Connection conexao = ConexaoBD.criarConexao();
             PreparedStatement psFilme = conexao.prepareStatement(sqlFilme)) {
            
            psFilme.setInt(1, idFilme);
            psFilme.executeUpdate();
        } catch (SQLException erro) {
            throw new Exception("Erro ao deletar filme", erro);
    }
}
    
}