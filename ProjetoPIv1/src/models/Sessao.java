/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;

public class Sessao {
    //Atributos:
    private int idSessao;
    private int idFilmeFK;
    private int idSalaFK;
    private String nomeSessao;
    private LocalDate dataSessao;
    private String horarioSessao;

    public Sessao() {
    }

    public Sessao(int idFilmeFK, int idSalaFK, String nomeSessao, LocalDate dataSessao, String horarioSessao) {
        this.idFilmeFK = idFilmeFK;
        this.idSalaFK = idSalaFK;
        this.nomeSessao = nomeSessao;
        this.dataSessao = dataSessao;
        this.horarioSessao = horarioSessao;
    }

    // GETTERS E SETTERS
    public int getIdSessao() {
        return idSessao;
    }

    public void setIdSessao(int idSessao) {
        this.idSessao = idSessao;
    }

    public int getIdFilmeFK() {
        return idFilmeFK;
    }

    public void setIdFilmeFK(int idFilmeFK) {
        this.idFilmeFK = idFilmeFK;
    }

    public int getIdSalaFK() {
        return idSalaFK;
    }

    public void setIdSalaFK(int idSalaFK) {
        this.idSalaFK = idSalaFK;
    }

    public String getNomeSessao() {
        return nomeSessao;
    }

    public void setNomeSessao(String nomeSessao) {
        this.nomeSessao = nomeSessao;
    }

    public LocalDate getDataSessao() {
        return dataSessao;
    }

    public void setDataSessao(LocalDate dataSessao) {
        this.dataSessao = dataSessao;
    }

    public String getHorarioSessao() {
        return horarioSessao;
    }

    public void setHorarioSessao(String horarioSessao) {
        this.horarioSessao = horarioSessao;
    }
    
    @Override
    public String toString() {
        return idSessao + " - Sessão: " + nomeSessao 
            + " | Data: " + dataSessao 
            + " | Horário: " + horarioSessao;
    }
    
    

    
}