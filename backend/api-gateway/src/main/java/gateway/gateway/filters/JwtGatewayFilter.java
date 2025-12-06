package gateway.gateway.filters;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.server.ServerWebExchange;

import gateway.gateway.security.JwtUtil;
import reactor.core.publisher.Mono;

public class JwtGatewayFilter implements GatewayFilter {

    private final JwtUtil jwtUtil;

    public JwtGatewayFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");

        try {
            ServerHttpRequest.Builder requestBuilder = exchange.getRequest().mutate();

            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);

                // Validar token y extraer datos
                String userId = jwtUtil.getIdFromToken(token);
                String userRole = jwtUtil.getRolFromToken(token);
                String userEmail = jwtUtil.validateToken(token);

                // Agregar headers con información del usuario
                requestBuilder
                        .header("X-User-Id", userId)
                        .header("X-User-Role", userRole)
                        .header("X-User-Email", userEmail);
            } else {
                // Sin token, agregar headers vacíos (temporal)
                requestBuilder
                        .header("X-User-Id", "")
                        .header("X-User-Role", "")
                        .header("X-User-Email", "");
            }

            ServerHttpRequest mutatedRequest = requestBuilder.build();
            ServerWebExchange mutatedExchange = exchange.mutate()
                    .request(mutatedRequest)
                    .build();

            return chain.filter(mutatedExchange);

        } catch (Exception e) {
            // En caso de error, pasar la petición sin headers (temporal para debugging)
            ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                    .header("X-User-Id", "")
                    .header("X-User-Role", "")
                    .header("X-User-Email", "")
                    .build();

            ServerWebExchange mutatedExchange = exchange.mutate()
                    .request(mutatedRequest)
                    .build();

            return chain.filter(mutatedExchange);
        }
    }
}