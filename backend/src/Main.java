import dao.ConexionBD;
import server.ApiServer;

public class Main {
    public static void main(String[] args) throws Exception {
        ConexionBD.inicializarBD();
        ApiServer server = new ApiServer();
        server.iniciar(8080);
    }
}
