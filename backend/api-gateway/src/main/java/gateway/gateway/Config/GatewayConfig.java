package gateway.gateway.Config;

import gateway.gateway.filters.JwtGatewayFilter;
import gateway.gateway.security.JwtUtil;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class GatewayConfig {

    @Bean
    public JwtUtil jwtUtil() {
        return new JwtUtil();
    }

    @Bean
    public JwtGatewayFilter jwtGatewayFilter(JwtUtil jwtUtil) {
        return new JwtGatewayFilter(jwtUtil);
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder, JwtGatewayFilter jwtGatewayFilter) {
        return builder.routes()
                .route("usuarios", r -> r.path("/api/usuarios/**")
                        .filters(f -> f.filter(jwtGatewayFilter))
                        .uri("lb://microservicio-usuarios"))
                .route("materias", r -> r.path("/api/materias/**")
                    .filters(f -> f.filter(jwtGatewayFilter))
                    .uri("lb://microservicio-materias"))
                .route("grupos", r -> r.path("/api/grupos/**")
                    .filters(f -> f.filter(jwtGatewayFilter))
                    .uri("lb://microservicio-grupos"))
                .route("profesores", r -> r.path("/api/profesores/**")
                    .filters(f -> f.filter(jwtGatewayFilter))
                    .uri("lb://microservicio-profesores"))
                .route("programas", r -> r.path("/api/programas/**")
                    .filters(f -> f.filter(jwtGatewayFilter))
                    .uri("lb://microservicio-programas"))
                .route("alumnos", r -> r.path("/api/alumnos/**")
                    .filters(f -> f.filter(jwtGatewayFilter))
                    .uri("lb://microservicio-alumnos"))
                .build();
    }
}
