# 📋 UNCHK — Gestion de Tâches

Mini-projet fullstack réalisé dans le cadre du rattrapage UFC / UNCHK.
Le frontend (HTML / CSS / JS) est servi directement par Spring Boot
depuis `src/main/resources/static/`.

---

## 🚀 Démarrage rapide

### 1. Prérequis
- Java 17+
- Maven 3.8+
- PostgreSQL 13+ (ou MySQL 8+)

### 2. Créer la base de données
```sql
CREATE DATABASE unchk_db;
```

### 3. Configurer `application.properties`
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/unchk_db
spring.datasource.username=VOTRE_USER
spring.datasource.password=VOTRE_MOT_DE_PASSE
```

### 4. Lancer l'application
```bash
cd backend
mvn spring-boot:run
```

### 5. Ouvrir dans le navigateur
```
http://localhost:8080
```

---

## 📡 Endpoints de l'API REST

| Méthode | URL                          | Description                    |
|---------|------------------------------|--------------------------------|
| GET     | `/api/taches`                | Lister toutes les tâches       |
| GET     | `/api/taches/{id}`           | Obtenir une tâche par ID       |
| POST    | `/api/taches`                | Créer une nouvelle tâche       |
| PUT     | `/api/taches/{id}`           | Modifier une tâche             |
| DELETE  | `/api/taches/{id}`           | Supprimer une tâche            |
| PATCH   | `/api/taches/{id}/terminer`  | Marquer une tâche comme terminée |

---

## 🏛️ Architecture en couches

```
Présentation  →  TacheController   (HTTP / JSON)
Métier        →  ITacheService     (interface)
                 TacheServiceImpl  (logique)
Données       →  TacheRepository   (Spring Data JPA)
Persistance   →  PostgreSQL
Transverse    →  DTO, Mapper, GlobalExceptionHandler
```

## 🔑 Principes SOLID appliqués

| Principe | Application |
|----------|-------------|
| **S** | Chaque classe a une seule responsabilité |
| **O** | Service extensible via interface sans modification |
| **L** | `TacheServiceImpl` substituable partout où `ITacheService` est attendu |
| **I** | Interface focalisée sur les seules opérations nécessaires |
| **D** | Le Controller dépend de l'abstraction, pas de l'implémentation |
