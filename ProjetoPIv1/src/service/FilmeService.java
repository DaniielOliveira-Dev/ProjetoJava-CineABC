/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import models.Filme;
import models.IFilmeCRUD;
import dao.FilmeDAO;
import java.util.List;

public class FilmeService implements IFilmeCRUD {
    //Atributo:
    FilmeDAO objFilmeDAO = new FilmeDAO();
    
    @Override
    public void cadastrarFilme(Filme filme) throws Exception {
        try {
            
            validar(filme);
            objFilmeDAO.cadastrarFilme(filme);

        } catch (Exception e) {
            throw new Exception("Erro ao cadastrar filme. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public void alterarFilme(Filme filme) throws Exception {
        try {
            if (objFilmeDAO.buscarFilme(filme.getIdFilme()) == null) {
                throw new Exception("Filme não encontrado.");
            }

            validar(filme);
            objFilmeDAO.alterarFilme(filme);

        } catch (Exception e) {
            throw new Exception("Erro ao atualizar filme. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public void excluirFilme(int idFilme) throws Exception {
        try {
            if (objFilmeDAO.buscarFilme(idFilme) == null) {
                throw new Exception("Filme não encontrado.");
            }

            objFilmeDAO.excluirFilme(idFilme);

        } catch (Exception e) {
            throw new Exception("Erro ao excluir filme. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public Filme buscarFilme(int idFilme) throws Exception {
        try {
            return objFilmeDAO.buscarFilme(idFilme);
        } catch (Exception e) {
            throw new Exception("Erro ao buscar filme. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Filme> listarFilme() throws Exception {
        try {
            return objFilmeDAO.listarFilme();
        } catch (Exception e) {
            throw new Exception("Erro ao listar filmes. Detalhes: " + e.getMessage(), e);
        }
    }

    private void validar(Filme filme) throws Exception {
        String erro = "";

        if (filme.getTituloFilme() == null || filme.getTituloFilme().isEmpty()) {
            erro += "O título do filme é obrigatório.\n";
        }

        if (!erro.isEmpty()) {
            throw new Exception(erro);
        }

        filme.setTituloFilme(filme.getTituloFilme().toUpperCase());
    }
    
}
