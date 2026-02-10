package connections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
    
    public static Connection criarConexao() throws SQLException{

    String url = "jdbc:mysql://localhost:3306/CineABC";
    String user = "root";
    String password = "03102018";
       
        Connection conexao = null;
        conexao = DriverManager.getConnection(url, user, password);
       
        return conexao;
    
    }
}
