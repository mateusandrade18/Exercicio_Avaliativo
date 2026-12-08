import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class Conexao {

    public static Connection conectar() throws SQLException {

        Properties dados = new Properties();

        try (FileInputStream arquivo =
                new FileInputStream("conexao.properties")) {

            dados.load(arquivo);

        } catch (IOException e) {

            throw new SQLException("Erro ao carregar configuração.", e);
        }

        return DriverManager.getConnection(
            dados.getProperty("url"),
            dados.getProperty("usuario"),
            dados.getProperty("senha")
        );
    }
}