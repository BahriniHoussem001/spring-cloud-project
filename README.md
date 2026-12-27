
# Spring Cloud — Sujet 6 : Anomalies et workflow d'intervention

## 1. Présentation

Ce mini-projet met en œuvre une architecture microservices avec Spring Cloud pour gérer la surveillance d'anomalies et le workflow des interventions de maintenance.

Lorsqu'une alerte est créée dans le service Surveillance, un événement est publié dans RabbitMQ. Le service Maintenance consomme cet événement pour créer une intervention correspondante.

L'application dispose d'une interface Angular permettant de consulter et gérer les mesures, alertes, interventions et techniciens.

## 2. Architecture technique

Technologies utilisées :

- Java 17 et Spring Boot
- Spring Cloud Config Server
- Netflix Eureka Server
- Spring Cloud Gateway
- Spring Data JPA / MySQL
- Spring AMQP / RabbitMQ
- OpenFeign
- Resilience4j
- Angular
- Docker et Docker Compose
- Kubernetes sur Google Kubernetes Engine (GKE)
- Google Artifact Registry
- Git et GitHub

## 3. Microservices

| Service | Port interne | Rôle |
|---|---|---|
| ConfigServer | 8888 | Gestion centralisée des configurations |
| EurekaServer | 9095 | Découverte des microservices |
| Surveillance | 8081 | Gestion des mesures et alertes |
| Maintenance | 8082 | Gestion des interventions et techniciens |
| Gateway | 9999 | Routage des requêtes HTTP |
| Angular / Nginx | 80 | Interface utilisateur |
| MySQL | 3306 | Bases surveillance_db et maintenance_db |
| RabbitMQ | 5672 | Communication asynchrone |

## 4. Fonctionnement de l'application

1. L'utilisateur interagit avec l'interface Angular.
2. Les requêtes HTTP transitent par Spring Cloud Gateway.
3. Surveillance gère les mesures et les alertes.
4. Lorsqu'une alerte est créée, Surveillance publie un événement RabbitMQ.
5. Maintenance consomme l'événement et crée une intervention.
6. L'intervention peut être planifiée, démarrée et clôturée.
7. Maintenance peut également appeler Surveillance avec OpenFeign pour effectuer un rattrapage.

Eureka assure la découverte des services.

ConfigServer distribue les configurations centralisées dans un dépôt Git distinct.

## 5. Organisation du dépôt

- `ConfigServer/` : serveur de configuration Spring Cloud.
- `EurekaServer/` : serveur de découverte.
- `Surveillance/` : microservice de surveillance.
- `Maintenance/` : microservice de maintenance.
- `Gateway/` : passerelle API.
- `spring-cloud-frontend/` : application Angular et configuration Nginx.
- `spring-cloud-deployment/` : fichiers Docker Compose et Kubernetes.

## 6. Gestion des configurations Git

Le code source est conservé dans ce dépôt principal :

https://github.com/BahriniHoussem001/spring-cloud-project

Les configurations centralisées sont conservées dans un dépôt Git séparé :

spring-cloud-project-config

Ce second dépôt contient notamment :

- EurekaServer.properties
- Surveillance.properties
- Maintenance.properties
- Gateway.yml

ConfigServer consulte ce dépôt au démarrage pour fournir les configurations aux microservices.

## 7. Exécution avec Docker Compose

### Prérequis

- Docker Desktop
- Docker Compose
- Un fichier `.env` local contenant les variables nécessaires

Variables attendues :

- MYSQL_ROOT_PASSWORD
- RABBITMQ_USER
- RABBITMQ_PASSWORD

Ne jamais publier les valeurs de ces variables dans Git.

### Démarrage

Ouvrir un terminal dans le dossier :

`spring-cloud-deployment`

Exécuter :

    docker compose up -d

### Vérification

    docker compose ps

Accès aux services depuis la machine locale :

- Angular : http://localhost:4201
- Gateway : http://localhost:19999
- Eureka : http://localhost:19095
- ConfigServer : http://localhost:18888
- RabbitMQ Management : http://localhost:15673

### Arrêt

    docker compose down

Cette commande arrête les conteneurs sans supprimer les volumes de données.

## 8. Déploiement Kubernetes

Les manifests sont disponibles dans :

`spring-cloud-deployment/k8s/`

Ils définissent notamment :

- Namespace `microservices`
- Deployments
- Services
- PersistentVolumeClaims
- ConfigMap
- Références aux Secrets Kubernetes

Les applications sont destinées à être exécutées sur Google Kubernetes Engine (GKE).

Les images Docker applicatives sont destinées au dépôt Google Artifact Registry :

`europe-west1-docker.pkg.dev/servicelocal-463521/spring-cloud-images`

Le déploiement Kubernetes doit être réalisé dans l'ordre approprié, après création des Secrets, configuration du stockage et publication des images.

Les services internes utilisent principalement le type `ClusterIP`.

## 9. Tests fonctionnels

Les scénarios à vérifier comprennent :

1. Création et consultation des mesures.
2. Création et consultation des alertes.
3. Publication d'un événement dans RabbitMQ.
4. Création automatique d'une intervention.
5. Gestion des techniciens.
6. Planification d'une intervention.
7. Démarrage et clôture d'une intervention.
8. Rattrapage des alertes avec OpenFeign.
9. Gestion des erreurs avec Resilience4j.
10. Vérification de la communication via Gateway.

## 10. État du projet

- Développement des microservices : validé.
- Interface Angular : validée.
- Intégration Docker Compose : validée.
- Manifests Kubernetes : préparés et validés syntaxiquement.
- Déploiement GKE : en préparation.

## 11. Sécurité

Les identifiants, mots de passe, clés privées et fichiers `.env` ne doivent pas être publiés dans le dépôt Git.

Les fichiers générés par Maven et Angular sont également exclus au moyen du fichier `.gitignore`.
# spring-cloud-project