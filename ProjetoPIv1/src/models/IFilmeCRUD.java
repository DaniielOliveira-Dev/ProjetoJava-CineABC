    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package models;
import java.util.List;

public interface IFilmeCRUD {
    public void cadastrarFilme(Filme objFilme) throws Exception;
    public List<Filme> listarFilme() throws Exception;  
    public Filme buscarFilme(int idFilme) throws Exception;
    public void alterarFilme(Filme objFilme) throws Exception;
    public void excluirFilme(int idFilme) throws Exception;
    
}
