
package models;

import java.util.List;


public class Filme {
    //Atributos:
    private int idFilme = 0;
    private String tituloFilme = "";

    public Filme() {
    }
    
    public Filme(int idFilme, String tituloFilme) {
        this.idFilme = idFilme;
        this.tituloFilme = tituloFilme;
    }

    public int getIdFilme() {
        return idFilme;
    }

    public void setIdFilme(int idFilme) {
        this.idFilme = idFilme;
    }

    public String getTituloFilme() {
        return tituloFilme;
    }

    public void setTituloFilme(String tituloFilme) {
        this.tituloFilme = tituloFilme;
    }


    @Override
    public String toString() {
        return idFilme + ";" + tituloFilme;
    }
  
}
