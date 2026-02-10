/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import models.Ingresso;
import models.Relatorio;
import models.Sessao;
import java.util.List;
import dao.IngressoDAO;
import dao.SessaoDAO;
import dao.FilmeDAO;
import dao.SalaDAO;
import models.Filme;
import models.Sala;
        
public class RelatorioService {
    
    private final IngressoDAO objIngressoDAO = new IngressoDAO();
    private final SessaoDAO objSessaoDAO = new SessaoDAO();
    private final FilmeDAO objFilmeDAO = new FilmeDAO();
    private final SalaDAO objSalaDAO = new SalaDAO();

    public Relatorio gerarRelatorioEstatistica() throws Exception {

        List<Ingresso> ingressos = objIngressoDAO.listarIngresso();
        List<Sessao> sessoes = objSessaoDAO.listarSessao();

        if (ingressos.isEmpty()) {
            throw new Exception("Não há ingressos cadastrados no sistema.");
        }

        // -------------------------------
        // FILME MAIS VENDIDO
        // -------------------------------
        int totalGeral = 0;
        String filmeMaisVendido = "";
        int maxVendido = 0;

        for (Sessao sessao : sessoes) {

            int totalFilme = 0;

            for (Ingresso ing : ingressos) {
                if (ing.getIdSessaoFK() == sessao.getIdSessao()) {

                    int qtd = ing.getPoltrona().split(", ").length;
                    totalFilme += qtd;
                    totalGeral += qtd;
                }
            }

            if (totalFilme > maxVendido) {
                maxVendido = totalFilme;

                Filme filme = objFilmeDAO.buscarFilme(sessao.getIdFilmeFK());
                filmeMaisVendido = filme.getTituloFilme();
            }
        }

        float percentualFilme = (maxVendido * 100f) / totalGeral;

        // -------------------------------
        // SESSÃO MAIOR E MENOR OCUPAÇÃO
        // -------------------------------

        String sessaoMaior = "";
        String sessaoMenor = "";
        float maior = -1;
        float menor = 101;

        for (Sessao sessao : sessoes) {

            Sala sala = objSalaDAO.buscarSala(sessao.getIdSalaFK());
            int capacidade = sala.getCapacidade();

            int ocupadas = 0;

            for (Ingresso ing : ingressos) {
                if (ing.getIdSessaoFK() == sessao.getIdSessao()) {
                    ocupadas += ing.getPoltrona().split(", ").length;
                }
            }

            float percentual = (ocupadas * 100f) / capacidade;

            Filme filme = objFilmeDAO.buscarFilme(sessao.getIdFilmeFK());
            String nomeSessao = sessao.getIdSessao() + " - " + filme.getTituloFilme();

            if (percentual > maior) {
                maior = percentual;
                sessaoMaior = nomeSessao;
            }

            if (percentual < menor) {
                menor = percentual;
                sessaoMenor = nomeSessao;
            }
        }

        // -----------------------------------
        // PREENCHER OBJETO RELATÓRIO
        // -----------------------------------

        Relatorio objRelatorio = new Relatorio();
        objRelatorio.setFilmeMaisVendido(filmeMaisVendido);
        objRelatorio.setQuantidadeIngressosFilme(maxVendido);
        objRelatorio.setPercentualFilme(percentualFilme);

        objRelatorio.setSessaoMaiorOcupacao(sessaoMaior);
        objRelatorio.setPercentualMaiorOcupacao(maior);

        objRelatorio.setSessaoMenorOcupacao(sessaoMenor);
        objRelatorio.setPercentualMenorOcupacao(menor);

        return objRelatorio;
    }
    
}
