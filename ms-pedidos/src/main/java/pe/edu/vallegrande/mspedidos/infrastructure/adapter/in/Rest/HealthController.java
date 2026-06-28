package pe.edu.vallegrande.mspedidos.infrastructure.adapter.in.Rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @Value("${server.port}")
    private String port;

    @Value("${servicios.productos-url:http://localhost:8081}")
    private String productosUrl;

    @GetMapping
    public Mono<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "ms-pedidos");
        response.put("port", port);
        response.put("status", "UP");
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("productosUrl", productosUrl);
        return Mono.just(response);
    }

    @GetMapping("/info")
    public Mono<Map<String, Object>> info() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "ms-pedidos");
        response.put("port", port);
        response.put("version", "1.0.0");
        response.put("status", "OK");
        return Mono.just(response);
    }
}
