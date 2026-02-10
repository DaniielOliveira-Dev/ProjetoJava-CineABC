/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import models.Sala;
import models.ISalaCRUD;
import java.util.List;
import dao.SalaDAO;

public class SalaService implements ISalaCRUD {
    //Atributo:
    private SalaDAO objSalaDAO = new SalaDAO();

    @Override
    public void cadastrarSala(Sala sala) throws Exception {
        try {
            validar(sala);
            objSalaDAO.cadastrarSala(sala);

        } catch (Exception e) {
            throw new Exception("Erro ao cadastrar sala. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public void alterarSala(Sala sala) throws Exception {
        try {
            if (objSalaDAO.buscarSala(sala.getIdSala()) == null) {
                throw new Exception("Sala não encontrada.");
            }

            validar(sala);
            objSalaDAO.alterarSala(sala);

        } catch (Exception e) {
            throw new Exception("Erro ao atualizar sala. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public void excluirSala(int idSala) throws Exception {
        try {
            if (objSalaDAO.buscarSala(idSala) == null) {
                throw new Exception("Sala não encontrada.");
            }

            objSalaDAO.excluirSala(idSala);

        } catch (Exception e) {
            throw new Exception("Erro ao excluir sala. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public Sala buscarSala(int idSala) throws Exception {
        try {
            return objSalaDAO.buscarSala(idSala);
        } catch (Exception e) {
            throw new Exception("Erro ao buscar sala. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Sala> listarSala() throws Exception {
        try {
            return objSalaDAO.listarSala();
        } catch (Exception e) {
            throw new Exception("Erro ao listar salas. Detalhes: " + e.getMessage(), e);
        }
    }

    private void validar(Sala sala) throws Exception {
        String erro = "";

        if (sala.getNomeSala() == null || sala.getNomeSala().isEmpty()) {
            erro += "O nome da sala é obrigatório.\n";
        }

        if (sala.getCapacidade() <= 0) {
            erro += "A capacidade deve ser maior que zero.\n";
        }

        if (!erro.isEmpty()) {
            throw new Exception(erro);
        }

        sala.setNomeSala(sala.getNomeSala().toUpperCase());
    }
}
