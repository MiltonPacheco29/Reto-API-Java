package co.com.bancolombia.api.signin.infra;

import co.com.bancolombia.api.signin.application.SignInHandler;
import co.com.bancolombia.api.shared.domain.Paths;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class SignInRouter {

    @Bean(name = "signInRouterFunction")
    public RouterFunction<ServerResponse> routerFunction(SignInHandler handler) {
        return route(POST(Paths.SIGN_IN), handler::signIn);
    }
}
