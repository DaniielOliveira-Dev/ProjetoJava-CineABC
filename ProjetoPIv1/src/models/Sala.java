/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.List;

public class Sala {
    //Atributos:
    private int idSala = 0;
    private String nomeSala = "";
    private int capacidade = 0;
    
    //Métodos:

    public Sala() {
    }
    
    public Sala(int idSala, String nomeSala, int capacidade) {
        this.idSala = idSala;
        this.nomeSala = nomeSala;
        this.capacidade = capacidade;
    }

    public int getIdSala() {
        return idSala;
    }

    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }

    public String getNomeSala() {
        return nomeSala;
    }

    public void setNomeSala(String nomeSala) {
        this.nomeSala = nomeSala;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    @Override
    public String toString() {
        return idSala + ";" + nomeSala + ";" + capacidade;
    }


}
