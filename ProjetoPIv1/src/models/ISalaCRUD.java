/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package models;
import java.util.List;

public interface ISalaCRUD {
    public void cadastrarSala(Sala objSala) throws Exception;
    public List<Sala> listarSala() throws Exception;  
    public Sala buscarSala(int idSala) throws Exception;
    public void alterarSala(Sala objSala) throws Exception;
    public void excluirSala(int idSala) throws Exception;
}
