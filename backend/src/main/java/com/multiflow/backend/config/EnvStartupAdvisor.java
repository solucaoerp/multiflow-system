package com.multiflow.backend.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class EnvStartupAdvisor implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(EnvStartupAdvisor.class);

    @Value("${spring.profiles.active:dev}")
    private String activeProfile;

    @Value("${api.server.url:http://localhost:8081}")
    private String apiServerUrl;

    @Value("${server.servlet.context-path:}")
    private String serverContextPath;

    @Value("${springdoc.swagger-ui.enabled:true}")
    private boolean swaggerEnabled;

    @Value("${spring.h2.console.enabled:false}")
    private boolean h2ConsoleEnabled;

    @Value("${camunda.bpm.admin-user.id:admin}")
    private String camundaAdminUser;

    @Value("${camunda.bpm.admin-user.password:admin}")
    private String camundaAdminPassword;

    @Value("${SERVER_ENV_FILE_LOCATION:backend/.env}")
    private String envFileLocationHint;

    @Override
    public void run(String... args) {
        // Friendly startup notice about environment configuration and access URLs
        String base = apiServerUrl + serverContextPath;

        StringBuilder info = new StringBuilder();
        info.append("\n");
        info.append("[MultiFlow] Dicas de execução e configuração por ambiente\n");
        info.append("Perfil ativo: ").append(activeProfile.toUpperCase()).append("\n");
        info.append("Arquivo .env esperado em: ").append(envFileLocationHint).append("\n");
        info.append("URLs de acesso (derivadas de API_SERVER_URL):\n");
        info.append("  • API REST:        ").append(base).append("/multiflow/api/v1\n");
        info.append("  • Swagger UI:      ").append(base).append("/swagger-ui.html");
        if (!swaggerEnabled) {
            info.append(" (desabilitado)\n");
        } else {
            info.append("\n");
        }
        info.append("  • Camunda Cockpit: ").append(base).append("/camunda\n");
        info.append("  • H2 Console:      ").append(base).append("/h2-console");
        if (!h2ConsoleEnabled) {
            info.append(" (desabilitado)\n");
        } else {
            info.append("\n");
        }

        // Guiding messages for minimal config per environment
        if ("prod".equalsIgnoreCase(activeProfile)) {
            info.append("\nConfiguração mínima recomendada para PRODUÇÃO (.env):\n");
            info.append("  SERVER_PORT=8080\n");
            info.append("  API_SERVER_URL=http://seven.com:8080\n");
            info.append("  CAMUNDA_ADMIN_USER=admin_prod\n");
            info.append("  CAMUNDA_ADMIN_PASSWORD=<senha_forte>\n");
            info.append("  DB_URL=jdbc:postgresql://<host>:5432/multiflow_db\n");
            info.append("  DB_USERNAME=<usuario>\n");
            info.append("  DB_PASSWORD=<senha>\n");
        } else {
            // dev
            info.append("\nConfiguração mínima para DESENVOLVIMENTO (.env):\n");
            info.append("  SERVER_PORT=8081\n");
            info.append("  API_SERVER_URL=http://localhost:8081\n");
            info.append("  CAMUNDA_ADMIN_USER=admin\n");
            info.append("  CAMUNDA_ADMIN_PASSWORD=admin\n");
        }

        // Simple warnings for common pitfalls
        if ("admin".equals(camundaAdminUser) && "admin".equals(camundaAdminPassword) && "prod".equalsIgnoreCase(activeProfile)) {
            info.append("\nAVISO: Credenciais padrão do Camunda detectadas em PRODUÇÃO. Altere CAMUNDA_ADMIN_USER e CAMUNDA_ADMIN_PASSWORD no arquivo .env.\n");
        }

        logger.info(info.toString());
    }
}


