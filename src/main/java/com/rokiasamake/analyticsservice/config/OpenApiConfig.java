package com.rokiasamake.analyticsservice.config;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@SecurityScheme(
        name = "Bearer Authentication",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {

        return new OpenAPI()

                .info(
                        new Info()

                                .title("🧠 API Analytics")

                                .version("1.0.0")

                                .description("""
                        
                                Plateforme intelligente d'analyse
                                du suivi gynécologique.
                        
                                Ce microservice exploite les données
                                collectées par le service de suivi afin
                                de produire des analyses avancées,
                                des prédictions et des recommandations
                                personnalisées.
                        
                                Fonctionnalités principales :
                        
                                🩸 Prédictions
                                • Date estimée des prochaines règles
                                • Date estimée d'ovulation
                                • Fenêtre fertile
                                • Score de confiance
                        
                                📊 Statistiques
                                • Analyse des cycles menstruels
                                • Régularité et variabilité
                                • Analyse des symptômes
                                • Analyse des émotions
                                • Analyse des habitudes alimentaires
                        
                                🥗 Nutrition
                                • Base de connaissances nutritionnelle
                                • Analyse de la qualité de l'alimentation
                                • Calcul du score nutritionnel
                                • Recommandations alimentaires
                                • Aliments recommandés, à limiter et à éviter
                        
                                🧠 Health Insights
                                • Synthèse personnalisée de l'état de santé
                                • Analyse globale du cycle
                                • Analyse des symptômes
                                • Analyse nutritionnelle
                                • Analyse émotionnelle
                                • Score global de santé
                                • Niveau de risque
                                • Recommandations personnalisées
                        
                                """)
                                .contact(
                                        new Contact()
                                                .name("Rokia Ba Samaké")
                                                .email("rsamake96@gmail.com")
                                )
                )

                .servers(
                        List.of(
                                new Server()
                                        .url("/")
                                        .description("API Gateway")
                        )
                );

    }

}