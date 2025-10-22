package com.multiflow.backend;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Classe principal da aplicação MultiFlow Backend.
 * 
 * Esta aplicação Spring Boot integra o motor de processos Camunda 7
 * para orquestrar fluxos de aprovação multi-instância.
 * 
 * @author MultiFlow Team
 * @version 1.0.0
 */
@SpringBootApplication
public class MultiflowBackendApplication {

    @Value("${server.port:8081}")
    private String serverPort;

    @Value("${api.server.url:http://localhost:8081}")
    private String serverUrl;
    
    @Value("${server.servlet.context-path:}")
    private String contextPath;

    @Value("${springdoc.swagger-ui.enabled:true}")
    private boolean swaggerEnabled;

    @Value("${spring.h2.console.enabled:false}")
    private boolean h2ConsoleEnabled;

    @Value("${camunda.bpm.admin-user.id:admin}")
    private String camundaAdminUser;

    @Value("${spring.profiles.active:dev}")
    private String activeProfile;

    public static void main(String[] args) {
        SpringApplication.run(MultiflowBackendApplication.class, args);
    }

    @Bean
    public CommandLineRunner displayBanner() {
        return args -> {
            StringBuilder banner = new StringBuilder();
            
            banner.append("\n");
            banner.append("========================================================\n");
            banner.append("     MultiFlow Backend v1.0.0 Iniciado!  \n");
            banner.append("========================================================\n");
            banner.append(String.format("  Perfil Ativo: %s\n", activeProfile.toUpperCase()));
            banner.append(String.format("  Porta: %s\n", serverPort));
            banner.append("--------------------------------------------------------\n");
            banner.append(String.format("  API REST: %s%s/multiflow/api/v1\n", serverUrl, contextPath));
            
            if (swaggerEnabled) {
                banner.append(String.format("  Swagger UI: %s%s/swagger-ui.html\n", serverUrl, contextPath));
            }
            
            banner.append(String.format("  Camunda Cockpit: %s%s/camunda\n", serverUrl, contextPath));
            
            if (h2ConsoleEnabled) {
                banner.append(String.format("  H2 Console: %s%s/h2-console\n", serverUrl, contextPath));
            }
            
            banner.append("--------------------------------------------------------\n");
            banner.append(String.format("  Usuário Camunda: %s\n", camundaAdminUser));
            banner.append("========================================================\n");
            
            System.out.println(banner.toString());
        };
    }
}

