/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package models;
import java.util.List;
        
public interface ISessaoCRUD {
    public void cadastrarSessao(Sessao objSessao) throws Exception;
    public List<Sessao> listarSessao() throws Exception;  
    public Sessao buscarSessao(int idSessao) throws Exception;
    public void alterarSessao(Sessao objSessao) throws Exception;
    public void excluirSessao(int idSessao) throws Exception;
}
