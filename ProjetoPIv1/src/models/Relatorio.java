/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
    

public class Relatorio {
    //Atributos:
    private String filmeMaisVendido;
    private int quantidadeIngressosFilme;
    private float percentualFilme;

    private String sessaoMaiorOcupacao;
    private float percentualMaiorOcupacao;

    private String sessaoMenorOcupacao;
    private float percentualMenorOcupacao;

    public Relatorio() {
    }

    public String getFilmeMaisVendido() {
        return filmeMaisVendido;
    }

    public void setFilmeMaisVendido(String filmeMaisVendido) {
        this.filmeMaisVendido = filmeMaisVendido;
    }

    public int getQuantidadeIngressosFilme() {
        return quantidadeIngressosFilme;
    }

    public void setQuantidadeIngressosFilme(int quantidadeIngressosFilme) {
        this.quantidadeIngressosFilme = quantidadeIngressosFilme;
    }

    public float getPercentualFilme() {
        return percentualFilme;
    }

    public void setPercentualFilme(float percentualFilme) {
        this.percentualFilme = percentualFilme;
    }

    public String getSessaoMaiorOcupacao() {
        return sessaoMaiorOcupacao;
    }

    public void setSessaoMaiorOcupacao(String sessaoMaiorOcupacao) {
        this.sessaoMaiorOcupacao = sessaoMaiorOcupacao;
    }

    public float getPercentualMaiorOcupacao() {
        return percentualMaiorOcupacao;
    }

    public void setPercentualMaiorOcupacao(float percentualMaiorOcupacao) {
        this.percentualMaiorOcupacao = percentualMaiorOcupacao;
    }

    public String getSessaoMenorOcupacao() {
        return sessaoMenorOcupacao;
    }

    public void setSessaoMenorOcupacao(String sessaoMenorOcupacao) {
        this.sessaoMenorOcupacao = sessaoMenorOcupacao;
    }

    public float getPercentualMenorOcupacao() {
        return percentualMenorOcupacao;
    }

    public void setPercentualMenorOcupacao(float percentualMenorOcupacao) {
        this.percentualMenorOcupacao = percentualMenorOcupacao;
    }
        
}
