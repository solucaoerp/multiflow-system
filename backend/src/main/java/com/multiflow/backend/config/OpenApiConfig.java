package com.multiflow.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuração do OpenAPI (Swagger) para documentação da API REST.
 * 
 * A URL do servidor é configurável via variável de ambiente.
 */
@Configuration
public class OpenApiConfig {

    @Value("${api.server.url:http://localhost:8081}")
    private String serverUrl;

    @Value("${api.server.description:Servidor de Desenvolvimento}")
    private String serverDescription;

    @Bean
    public OpenAPI multiFlowOpenAPI() {
        Server server = new Server();
        server.setUrl(serverUrl);
        server.setDescription(serverDescription);

        Contact contact = new Contact();
        contact.setName("MultiFlow Team");
        contact.setEmail("contato@multiflow.com");
        contact.setUrl("https://github.com/multiflow");

        License license = new License()
                .name("MIT License")
                .url("https://opensource.org/licenses/MIT");

        Info info = new Info()
                .title("MultiFlow API - Sistema de Aprovação Multi-Instância")
                .version("1.0.0")
                .contact(contact)
                .description("API REST para gerenciamento de processos de aprovação com fluxo multi-instância utilizando Camunda 7. " +
                        "Este sistema permite iniciar processos de aprovação, onde um iniciador prepara um envio e múltiplos aprovadores " +
                        "podem aprovar ou rejeitar em paralelo.")
                .termsOfService("https://multiflow.com/terms")
                .license(license);

        return new OpenAPI()
                .info(info)
                .servers(List.of(server));
    }
}

