
package br.com.mi81.gestao_documentacao.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;

@OpenAPIDefinition(
        info = @Info(
                title = "API - Gestão de Documentação",
                version = "1.0",
                description = "API REST para gerenciamento de produtos, certificados e documentos técnicos.",
                contact = @Contact(
                        name = "Gestão de Documentação",
                        email = "suporte@exemplo.com"
                )
        )
)
public class OpenApiConfig {
}
