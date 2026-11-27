# Neural Network – Design Patterns & AOP

## Description

Application Java permettant de modéliser un réseau de neurones artificiels en utilisant les Design Patterns et la programmation orientée aspect.

## Technologies

- Java 21
- Spring Boot 4.2.0
- Spring AOP / AspectJ
- Maven
- JUnit
- Git et GitHub

## Design Patterns utilisés

| Pattern | Utilisation |
|---|---|
| Strategy | Fonctions d'activation interchangeables |
| Adapter | Adaptation des anciennes fonctions |
| State | Gestion des états du réseau |
| Observer | Notification des changements d'état |
| Decorator | Ajout dynamique de fonctionnalités |
| Factory | Création des couches |
| Builder | Construction du réseau |

## Programmation orientée aspect

- LoggingAspect : journalisation des méthodes du service.
- SecurityAspect : contrôle des accès selon les rôles ADMIN et USER.

## Architecture du réseau

- Input Layer : 3 neurones.
- Hidden Layer : 5 neurones.
- Output Layer : 2 neurones.

## Exécution des tests

```bash
mvnw.cmd clean test
```

## Exécution de la démonstration

```bash
mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=demo"
```

## Limites

L'entraînement est simulé pour démontrer le pattern State. La sécurité basée sur les rôles est pédagogique.

## Auteur

Ghizlane TOUAHRI – GLSID – ENSET Mohammedia.