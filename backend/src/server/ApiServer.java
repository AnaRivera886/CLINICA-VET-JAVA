package server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import dao.MascotaDAO;
import model.Mascota;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Servidor HTTP simple usando la clase HttpServer que YA trae el JDK.
// No usamos Spring ni ningún framework: solo Java puro.
public class ApiServer {

    private final MascotaDAO dao = new MascotaDAO();

    public void iniciar(int puerto) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(puerto), 0);
        server.createContext("/api/mascotas", new MascotasHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("Servidor escuchando en http://localhost:" + puerto);
    }

    class MascotasHandler implements HttpHandler {
        // Coincide con /api/mascotas/3
        private final Pattern conId = Pattern.compile("^/api/mascotas/(\\d+)$");

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Encabezados CORS: permiten que React (otro puerto) llame a esta API
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

            String metodo = exchange.getRequestMethod();
            String ruta = exchange.getRequestURI().getPath();

            if (metodo.equals("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            Matcher m = conId.matcher(ruta);

            try {
                if (metodo.equals("GET") && ruta.equals("/api/mascotas")) {
                    listar(exchange);
                } else if (metodo.equals("GET") && m.matches()) {
                    obtenerUno(exchange, Integer.parseInt(m.group(1)));
                } else if (metodo.equals("POST") && ruta.equals("/api/mascotas")) {
                    crear(exchange);
                } else if (metodo.equals("PUT") && m.matches()) {
                    actualizar(exchange, Integer.parseInt(m.group(1)));
                } else if (metodo.equals("DELETE") && m.matches()) {
                    eliminar(exchange, Integer.parseInt(m.group(1)));
                } else {
                    responder(exchange, 404, "{\"error\":\"Ruta no encontrada\"}");
                }
            } catch (Exception e) {
                responder(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }

        private void listar(HttpExchange exchange) throws IOException {
            List<Mascota> mascotas = dao.listarTodas();
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < mascotas.size(); i++) {
                json.append(mascotas.get(i).toJson());
                if (i < mascotas.size() - 1) json.append(",");
            }
            json.append("]");
            responder(exchange, 200, json.toString());
        }

        private void obtenerUno(HttpExchange exchange, int id) throws IOException {
            Mascota m = dao.buscarPorId(id);
            if (m == null) {
                responder(exchange, 404, "{\"error\":\"Mascota no encontrada\"}");
            } else {
                responder(exchange, 200, m.toJson());
            }
        }

        private void crear(HttpExchange exchange) throws IOException {
            Map<String, String> datos = leerCuerpo(exchange);
            Mascota m = new Mascota(0,
                    datos.get("nombre"),
                    datos.get("especie"),
                    datos.get("raza"),
                    parseIntSeguro(datos.get("edad")),
                    parseIntSeguro(datos.get("duenoId")));
            dao.guardar(m);
            responder(exchange, 201, "{\"mensaje\":\"Mascota creada\"}");
        }

        private void actualizar(HttpExchange exchange, int id) throws IOException {
            Map<String, String> datos = leerCuerpo(exchange);
            Mascota m = new Mascota(id,
                    datos.get("nombre"),
                    datos.get("especie"),
                    datos.get("raza"),
                    parseIntSeguro(datos.get("edad")),
                    parseIntSeguro(datos.get("duenoId")));
            boolean ok = dao.actualizar(m);
            responder(exchange, ok ? 200 : 404, ok ? "{\"mensaje\":\"Actualizada\"}" : "{\"error\":\"No encontrada\"}");
        }

        private void eliminar(HttpExchange exchange, int id) throws IOException {
            boolean ok = dao.eliminar(id);
            responder(exchange, ok ? 200 : 404, ok ? "{\"mensaje\":\"Eliminada\"}" : "{\"error\":\"No encontrada\"}");
        }

        private int parseIntSeguro(String valor) {
            try { return Integer.parseInt(valor); } catch (Exception e) { return 0; }
        }

        // Lee el cuerpo JSON del request y lo convierte en un mapa clave-valor.
        // Es un parser MUY simple hecho a mano, solo funciona con JSON plano
        // (sin objetos anidados), que es justo lo que necesitamos aquí.
        private Map<String, String> leerCuerpo(HttpExchange exchange) throws IOException {
            String cuerpo = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            Map<String, String> datos = new HashMap<>();
            cuerpo = cuerpo.trim().replaceAll("^\\{|\\}$", "");
            for (String par : cuerpo.split(",")) {
                String[] partes = par.split(":", 2);
                if (partes.length == 2) {
                    String clave = partes[0].trim().replaceAll("^\"|\"$", "");
                    String valor = partes[1].trim().replaceAll("^\"|\"$", "");
                    datos.put(clave, valor);
                }
            }
            return datos;
        }

        private void responder(HttpExchange exchange, int codigo, String json) throws IOException {
            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");
            byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(codigo, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }
}
