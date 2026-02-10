/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import models.Ingresso;
import models.IIngressoCRUD;
import java.util.List;
import dao.IngressoDAO;

public class IngressoService implements IIngressoCRUD {
    //Atributo:
    private final IngressoDAO objIngressoDAO = new IngressoDAO();

    @Override
    public void cadastrarIngresso(Ingresso ingresso) throws Exception {
        try {
            validar(ingresso);
            objIngressoDAO.cadastrarIngresso(ingresso);

        } catch (Exception erro) {
            throw new Exception("Erro ao cadastrar ingresso: " + erro.getMessage());
        }
    }

    @Override
    public void alterarIngresso(Ingresso ingresso) throws Exception {
        try {
            if (objIngressoDAO.buscarIngresso(ingresso.getIdIngresso()) == null) {
                throw new Exception("Ingresso não encontrado.");
            }

            validar(ingresso);
            objIngressoDAO.alterarIngresso(ingresso);

        } catch (Exception erro) {
            throw new Exception("Erro ao alterar ingresso: " + erro.getMessage());
        }
    }

    @Override
    public void excluirIngresso(int idIngresso) throws Exception {
        try {
            if (objIngressoDAO.buscarIngresso(idIngresso) == null) {
                throw new Exception("Ingresso não encontrado.");
            }

            objIngressoDAO.excluirIngresso(idIngresso);

        } catch (Exception erro) {
            throw new Exception("Erro ao excluir ingresso: " + erro.getMessage());
        }
    }

    @Override
    public Ingresso buscarIngresso(int idIngresso) throws Exception {
        try {
            return objIngressoDAO.buscarIngresso(idIngresso);
        } catch (Exception erro) {
            throw new Exception("Erro ao buscar ingresso: " + erro.getMessage());
        }
    }

    @Override
    public List<Ingresso> listarIngresso() throws Exception {
        try {
            return objIngressoDAO.listarIngresso();
        } catch (Exception erro) {
            throw new Exception("Erro ao listar ingressos: " + erro.getMessage());
        }
    }

    private void validar(Ingresso ingresso) throws Exception {
        String erro = "";

        if (ingresso.getValorIngresso() <= 0) {
            erro += "O valor do ingresso deve ser maior que zero.\n";
        }

        if (ingresso.getIdSessaoFK() <= 0) {
            erro += "Sessão inválida.\n";
        }

        if (!erro.isEmpty()) {
            throw new Exception(erro);
        }
    }
    
}
