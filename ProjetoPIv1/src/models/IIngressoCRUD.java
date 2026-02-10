/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package models;
import java.util.List;

public interface IIngressoCRUD {
    public void cadastrarIngresso(Ingresso objIngresso) throws Exception;
    public List<Ingresso> listarIngresso() throws Exception;  
    public Ingresso buscarIngresso(int idIngresso) throws Exception;
    public void alterarIngresso(Ingresso objIngresso) throws Exception;
    public void excluirIngresso(int idIngresso) throws Exception;
}
