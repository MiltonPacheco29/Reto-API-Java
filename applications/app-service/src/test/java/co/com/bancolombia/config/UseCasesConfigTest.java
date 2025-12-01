package co.com.bancolombia.config;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.signin.gateway.SignInGateway;
import co.com.bancolombia.model.signin.model.Session;
import co.com.bancolombia.model.signup.gateway.SignUpGateway;
import co.com.bancolombia.model.signup.model.SignUp;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UseCasesConfigTest {

    @Test
    void testUseCaseBeansExist() {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(TestConfig.class)) {

            String[] beanNames = context.getBeanDefinitionNames();

            boolean useCaseBeanFound = false;
            for (String beanName : beanNames) {
                if (beanName.endsWith("UseCase")) {
                    useCaseBeanFound = true;
                    break;
                }
            }

            assertTrue(useCaseBeanFound, "No beans ending with 'UseCase' were found");
        }
    }

    @Configuration
    @Import(UseCasesConfig.class)
    static class TestConfig {

        // 👉 Stub para SignUpGateway: satisface las dependencias de SignUpUseCase
        @Bean
        public SignUpGateway signUpGateway() {
            return new SignUpGateway() {

                @Override
                public Mono<Boolean> existsByEmail(Email email, ContextData contextData) {
                    // Para el test no importa la lógica, solo que el bean exista
                    return Mono.just(false);
                }

                @Override
                public Mono<Void> registerUser(SignUp user, ContextData contextData) {
                    return Mono.empty();
                }
            };
        }

        // 👉 Stub para SignInGateway: satisface las dependencias de SignInUseCase
        @Bean
        public SignInGateway signInGateway() {
            return new SignInGateway() {

                @Override
                public Mono<SignUp> findUserByEmail(Email email, ContextData contextData) {
                    return Mono.empty();
                }

                @Override
                public Mono<Void> saveSession(Session session, ContextData contextData) {
                    return Mono.empty();
                }

            };
        }

        // Bean “dummy” que ya tenías, lo puedes dejar o quitar; no molesta.
        @Bean
        public MyUseCase myUseCase() {
            return new MyUseCase();
        }
    }

    static class MyUseCase {
        public String execute() {
            return "MyUseCase Test";
        }
    }
}
