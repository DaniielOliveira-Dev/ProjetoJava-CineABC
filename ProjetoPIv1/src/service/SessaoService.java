/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import models.ISessaoCRUD;
import models.Sessao;
import dao.SessaoDAO;
import java.util.List;

public class SessaoService implements ISessaoCRUD {
    //Atributo:
    private SessaoDAO objSessaoDAO = new SessaoDAO();
    

    @Override
    public void cadastrarSessao(Sessao sessao) throws Exception {
        try {
            validar(sessao);
            objSessaoDAO.cadastrarSessao(sessao);

        } catch (Exception e) {
            throw new Exception("Erro ao cadastrar sessão. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public void alterarSessao(Sessao sessao) throws Exception {
        try {
            if (objSessaoDAO.buscarSessao(sessao.getIdSessao()) == null) {
                throw new Exception("Sessão não encontrada.");
            }

            validar(sessao);
            objSessaoDAO.alterarSessao(sessao);

        } catch (Exception e) {
            throw new Exception("Erro ao atualizar sessão. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public void excluirSessao(int idSessao) throws Exception {
        try {
            if (objSessaoDAO.buscarSessao(idSessao) == null) {
                throw new Exception("Sessão não encontrada.");
            }

            objSessaoDAO.excluirSessao(idSessao);

        } catch (Exception e) {
            throw new Exception("Erro ao excluir sessão. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public Sessao buscarSessao(int idSessao) throws Exception {
        try {
            return objSessaoDAO.buscarSessao(idSessao);
        } catch (Exception e) {
            throw new Exception("Erro ao buscar sessão. Detalhes: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Sessao> listarSessao() throws Exception {
        try {
            return objSessaoDAO.listarSessao();
        } catch (Exception e) {
            throw new Exception("Erro ao listar sessões. Detalhes: " + e.getMessage(), e);
        }
    }

    private void validar(Sessao sessao) throws Exception {
        String erro = "";

        if (sessao.getNomeSessao() == null || sessao.getNomeSessao().isEmpty()) {
            erro += "O nome da sessão é obrigatório.\n";
        }

        if (sessao.getDataSessao() == null) {
            erro += "A data da sessão é obrigatória.\n";
        } else {
            // --- NOVA VALIDAÇÃO AQUI ---
            // Verifica se a data escolhida é anterior (Before) à data de hoje (now)
            if (sessao.getDataSessao().isBefore(java.time.LocalDate.now())) {
                erro += "A data da sessão não pode ser menor que a data atual.\n";
            }
        }

        if (sessao.getHorarioSessao() == null || sessao.getHorarioSessao().isEmpty()) {
            erro += "O horário da sessão é obrigatório.\n";
        }

        if (!erro.isEmpty()) {
            throw new Exception(erro);
        }
    }
}
