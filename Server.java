import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.util.ArrayList;

public class Server {
    public static void main(String[] args) throws Exception {
        var server = HttpServer.create(new InetSocketAddress("localhost", 8080), 0);

        server.createContext("/api/build", exchange -> {
            try (exchange) {
                ArrayList<Cube> cubes = RubixCube.buildRubixCube();
                byte[] body = cubes.stream()
                        .map(Cube::toString)
                        .collect(java.util.stream.Collectors.joining(";"))
                        .getBytes(java.nio.charset.StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
                exchange.sendResponseHeaders(200, body.length);
                exchange.getResponseBody().write(body);
            } catch (Throwable t) {
                t.printStackTrace(); 
                throw t;
            }
        });

        server.createContext("/api/scramble", exchange -> {
            try (exchange) {
                ArrayList<Cube> cubes = RubixCube.scramble(RubixCube.buildRubixCube());

                byte[] body = cubes.stream()
                        .map(Cube::toString)
                        .collect(java.util.stream.Collectors.joining(";"))
                        .getBytes(java.nio.charset.StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
                exchange.sendResponseHeaders(200, body.length);
                exchange.getResponseBody().write(body);
            } catch (Throwable t) {
                t.printStackTrace(); 
                throw t;
            }
        });

        server.createContext("/", exchange -> {
            try (exchange) {
                String file = switch (exchange.getRequestURI().getPath()) {
                    case "/" -> "index.html";
                    case "/app.js" -> "app.js";
                    default -> null;
                };
                if (file == null) {
                    exchange.sendResponseHeaders(404, -1);
                    return;
                }
                byte[] body = java.nio.file.Files.readAllBytes(java.nio.file.Path.of("web", file));
                String type = file.endsWith(".js") ? "text/javascript" : "text/html";
                exchange.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
                exchange.sendResponseHeaders(200, body.length);
                exchange.getResponseBody().write(body);
            }
        });

        server.start();
    }
}