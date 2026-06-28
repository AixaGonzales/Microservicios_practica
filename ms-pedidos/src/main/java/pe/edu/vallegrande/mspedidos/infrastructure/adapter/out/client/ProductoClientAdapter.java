package pe.edu.vallegrande.mspedidos.infrastructure.adapter.out.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import pe.edu.vallegrande.mspedidos.application.port.out.IProductoClientPort;
import pe.edu.vallegrande.mspedidos.domain.model.Producto;
import reactor.core.publisher.Mono;

@Component
public class ProductoClientAdapter implements IProductoClientPort {

    private final WebClient webClient;

    public ProductoClientAdapter(@Value("${servicios.productos-url:http://localhost:8081}") String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Override
    public Mono<Producto> findById(Long id) {
        return webClient.get()
                .uri("/api/productos/{id}", id)
                .retrieve()
                .bodyToMono(Producto.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener producto: " + error.getMessage());
                    return Mono.empty();
                });
    }

    @Override
    public Mono<Producto> decreaseStock(Long id, Integer quantity) {
        return webClient.patch()
                .uri("/api/productos/{id}/decreaseStock?quantity={quantity}", id, quantity)
                .retrieve()
                .bodyToMono(Producto.class)
                .onErrorResume(error -> {
                    System.err.println("Error al disminuir stock: " + error.getMessage());
                    return Mono.empty();
                });
    }
}
