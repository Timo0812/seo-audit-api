# Audit SEO API

API REST déterministe qui analyse une page web et produit un rapport d'audit SEO on-page : liste de constats avec un niveau de gravité, plus un score global sur 100.

Projet écrit en apprenant Kotlin et Spring Boot — l'analyse est volontairement 100% basée sur des règles (pas d'IA/LLM), pour rester testable et prévisible.

## Stack

- [Kotlin](https://kotlinlang.org/)
- [Spring Boot 4](https://spring.io/projects/spring-boot) (Spring Web, Spring Security)
- [Jsoup](https://jsoup.org/) pour le parsing HTML
- Gradle (Kotlin DSL)
- JUnit 5

## Règles vérifiées

| Règle | Vérifie |
|---|---|
| `TitleRule` | présence et longueur de `<title>` (30-60 caractères) |
| `MetaDescriptionRule` | présence et longueur de la meta-description (120-160 caractères) |
| `HeadingStructureRule` | un seul `<h1>`, hiérarchie des titres cohérente |
| `ImageAltRule` | images avec attribut `alt` manquant ou vide |
| `HttpsRule` | la page est servie en HTTPS |
| `CanonicalRule` | présence d'une balise `<link rel="canonical">` |
| `LangAttributeRule` | présence de l'attribut `lang` sur `<html>` |
| `OpenGraphRule` | présence de `og:title`, `og:description`, `og:image` |

Chaque règle est une classe indépendante implémentant l'interface `SeoRule`, testée unitairement sans dépendance réseau (`src/test/kotlin/.../rule/`).

## Lancer le projet

```bash
./gradlew bootRun
```

```bash
curl -X POST localhost:8080/audit \
  -H "Content-Type: application/json" \
  -d '{"url":"https://example.com"}'
```

Réponse :

```json
{
  "url": "https://example.com",
  "score": 55,
  "findings": [
    {
      "rule": "META_DESCRIPTION_MISSING",
      "severity": "CRITIQUE",
      "message": "La meta-description est absente ou vide."
    }
  ]
}
```

`severity` vaut `CRITIQUE`, `IMPORTANT` ou `MOYEN`.

## Tests

```bash
./gradlew test
```

## Gestion d'erreurs

- URL invalide → `400`
- Site injoignable ou timeout → `502`
- Corps de requête invalide (champ `url` manquant) → `400`

## Sécurité

L'application est ouverte par défaut (pas d'authentification), pratique pour un usage local. Pour exiger une authentification Basic Auth (utile en cas de déploiement sur un serveur accessible depuis l'extérieur), activer le profil `secured` :

```bash
SPRING_PROFILES_ACTIVE=secured AUDIT_USERNAME=... AUDIT_PASSWORD=... ./gradlew bootRun
```

## Architecture

```
controller/  couche HTTP (routes, gestion d'erreurs)
service/     orchestration (récupération HTML, calcul du score)
rule/        les règles SEO, une classe par règle
model/       structures de données du rapport
config/      configuration Spring (sécurité)
```

`AuditService` reçoit par injection la liste de toutes les règles (`List<SeoRule>`) : Spring assemble automatiquement tous les beans qui implémentent l'interface, sans registre manuel — ajouter une règle ne nécessite de modifier aucun fichier existant, juste d'ajouter une nouvelle classe annotée `@Component`.
