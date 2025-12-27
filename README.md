# 🐾 MISKAZIZ PetShop - Architecture Microservices

Bienvenue dans **MISKAZIZ PetShop**, une application e-commerce complète basée sur une architecture Microservices, dédiée à l'adoption d'animaux de compagnie.

## 🚀 Architecture

Le projet est composé de plusieurs microservices développés avec **Spring Boot** (Backend) et une interface utilisateur en **Angular** (Frontend).

### Services Backend (Spring Boot)
| Service | Port | Description |
|---------|------|-------------|
| **Service Discovery (Eureka)** | `8761` | Annuaire des services (Service Registry). |
| **Service Gateway** | `8888` | Point d'entrée unique (Routing, Load Balancing). |
| **Service Auth** | `8085` | Gestion des utilisateurs et authentification JWT. |
| **Service Produit** | `8081` | Gestion de l'inventaire des animaux (MongoDB). |
| **Service Catalogue** | `8082` | Gestion des stocks et disponibilités (MySQL). |
| **Service Commande** | `8083` | Gestion des commandes et paniers. |
| **Service Notification** | `8084` | Envoi d'emails de confirmation (Kafka + Gmail). |

### Frontend (Angular)
| Application | Port | Description |
|-------------|------|-------------|
| **Client UI** | `4200` | Interface utilisateur (Login, Catalogue, Commandes). |

### Infrastructure
- **Kafka & Zookeeper** : Pour la communication asynchrone (événements de commande) et les notifications.
- **Bases de Données** : H2/MySQL/MongoDB (selon le service).

---

## 🛠️ Pré-requis

- **Java JDK 17** ou supérieur.
- **Node.js** (v18+) et **npm**.
- **Docker** & **Docker Compose** (pour Kafka).
- **Maven**.

---

## 🏃‍♂️ Comment lancer le projet ?

### 1. Démarrer l'infrastructure (Kafka)
À la racine du projet, lancez Docker Compose pour Kafka et Zookeeper :
```bash
docker-compose up -d
```

### 2. Démarrer les Microservices (Dans l'ordre)
Lancez chaque service via votre IDE (IntelliJ/Eclipse) ou en ligne de commande (`mvn spring-boot:run`).
**Ordre recommandé :**
1.  `service-discovery` (Attendre qu'il soit prêt).
2.  `service-gateway`.
3.  `service-auth`.
4.  `service-produit`.
5.  `service-catalogue`.
6.  `service-commande`.
7.  `service-notification`.

*(Assurez-vous que vos bases de données sont accessibles si elles ne sont pas embarquées).*

### 3. Démarrer le Frontend (Angular)
Allez dans le dossier `client-ui` :
```bash
cd client-ui
npm install
ng serve
```
L'application sera accessible sur : [http://localhost:4200](http://localhost:4200)

---

## ✨ Fonctionnalités Clés

*   **Catalogue Vivant** : 50 animaux uniques (Chiens, Chats, Oiseaux, etc.) avec photos réelles.
*   **Authentification Sécurisée** : Inscription et Login avec JWT (JSON Web Tokens).
*   **Gestion des Stocks** : Décrémentation automatique du stock lors d'une commande.
*   **Notifications** : Envoi d'un email de confirmation (Gmail) après chaque commande réussie.
*   **UX Moderne** : Interface soignée, thème "Vert Nature", fenêtre de confirmation (Modal).

---

## 👨‍💻 Auteurs
Projet réalisé dans le cadre du module Architecture Microservices & DevOps.
**MISKAZIZ Team**

---
*Note : Pour recevoir les emails, assurez-vous d'avoir configuré votre "Mot de passe d'application" Gmail dans `service-notification/src/main/resources/application.properties`.*
