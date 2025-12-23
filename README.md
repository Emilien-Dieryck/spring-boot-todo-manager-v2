# Spring Boot Todo Manager — V2

Version améliorée d'un petit service REST pour gérer des todos, orientée bonne pratique : utilisation de DTOs, validation, gestion globale des erreurs et API JSON.

---

## Points clés

- Création, lecture, mise à jour (marquer comme complété) et suppression de todos
- Requêtes/Responses JSON via DTOs (`CreateTodoRequest`, `TodoResponse`)
- Validation des entrées avec `@NotBlank` et gestion centralisée des erreurs
- Stockage en mémoire (liste Java) — pas de base de données pour l'instant

---

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web (REST)
- Jakarta Validation
- Maven (wrapper inclus)
- Lombok

---

## Structure du projet

```
src/main/java/com/example/todomanager
├── controller
│   └── TodoController.java
├── service
│   └── TodoService.java
├── model
│   └── Todo.java
├── dto
│   ├── CreateTodoRequest.java
│   └── TodoResponse.java
└── exception
    └── GlobalExceptionHandler.java
```

Les principaux fichiers : [TodoController.java](src/main/java/com/example/todomanager/controller/TodoController.java), [TodoService.java](src/main/java/com/example/todomanager/service/TodoService.java), et les DTOs dans `dto`.

---

## Exécution

### Prérequis

- Java 17+ installé

### Lancer l'application

Sur Windows (mvn wrapper) :

```powershell
mvnw.cmd spring-boot:run
```

Ou (Linux / macOS) :

```bash
./mvnw spring-boot:run
```

L'application démarre par défaut sur :

http://localhost:8080

---

## Endpoints API

Méthode | Endpoint | Description | Corps de la requête
:--|:--|:--|:--
POST | /todos | Créer un todo | JSON: `{ "title": "Ma tâche" }`
GET | /todos | Lister tous les todos | —
GET | /todos/{id} | Récupérer un todo par id | —
PUT | /todos/{id}/complete | Marquer comme complété | —
DELETE | /todos/{id} | Supprimer un todo | —

Exemple curl pour créer un todo :

```bash
curl -X POST http://localhost:8080/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Apprendre Spring Boot"}'
```

Exemple pour lister :

```bash
curl http://localhost:8080/todos
```

---

## Gestion des erreurs

- Les erreurs de validation (`@NotBlank`) renvoient un JSON de champs->messages (400 Bad Request).
- Les erreurs côté service (ex. todo introuvable) renvoient un message (400 Bad Request) géré par `GlobalExceptionHandler`.

---

## Test avec Postman

Créez une variable `baseUrl = http://localhost:8080` puis utilisez `{{baseUrl}}/todos`.

---

## Améliorations possibles

- Persistance avec Spring Data JPA (H2, PostgreSQL, etc.)
- Tests unitaires et d'intégration
- Ajout d'API de mise à jour partielle (PATCH)
- Pagination et filtres (ex. par état `completed`)
- Sécurité (Spring Security) et authentification

---

## Auteur

Emilien Dieryck

---

## Licence

Projet à but pédagogique.
