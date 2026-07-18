Projet EduPlus - Système de Gestion ScolaireBienvenue sur le dépôt officiel
du projet EduPlus, une API REST développée avec Spring Boot 3.x dans le cadre du cours 
de Développement Web Avancé (L3 Informatique - IPD).  📋 Description du ProjetLe système 
permet la gestion centralisée des étudiants, enseignants, cours et inscriptions.
Il intègre une sécurité robuste basée sur les jetons JWT et une architecture 
en couches pour garantir la maintenabilité et l'évolutivité du système.
🛠 Technologies utiliséesJava 17   Spring Boot 3.x   Spring Data JPA / Hibernate  
PostgreSQL (Base de données)   JWT (JSON Web Token) pour l'authentification stateless 
Swagger UI (OpenAPI 3) pour la documentation de l'API   🚀 Installation et 
DémarragePrérequisJDK 17 ou supérieur installé.PostgreSQL installé et configuré.
Maven installé.Étapes de lancementCloner le dépôt :Bashgit clone <URL_DE_TON_REPO>
Configuration de la base de données :Modifie le fichier src/main/resources/application.
properties avec tes accès 
:Propertiesspring.datasource.url=jdbc:postgresql://localhost:5432/nom_de_ta_base
spring.datasource.username=ton_utilisateur
spring.datasource.password=ton_mot_de_passe
spring.jpa.hibernate.ddl-auto=update
Lancer le projet :Bashmvn spring-boot:run
📚 Documentation APIUne fois l'application lancée, tu peux accéder à la documentation 
interactive Swagger UI pour tester tous les endpoints ici :
👉 http://localhost:8080/swagger-ui.html   📝 Structure du ProjetLe projet suit
une architecture standard en couches pour assurer la séparation des responsabilités: 
Controller : Expose les endpoints REST.  Service : Contient la logique métier 
(calculs, validation).  Repository : Gère l'accès aux données avec JPA. 
Exception : Gestion centralisée des erreurs avec @ControllerAdvice.  👥
Équipe de développement:MOUSSA DIOUF -
                        MOMODOU DIAN DIALLO
                        MAME TIERNO DIOP
                        MOUHAMED ALY TOURE

                                2025-2026.  