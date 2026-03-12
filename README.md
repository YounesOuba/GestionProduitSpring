# 🛒 Spring Boot — Gestion des Produits

Application Web MVC CRUD complète avec Spring Boot, Spring Data JPA, Thymeleaf et Bootstrap 5.

---

## 📋 Prérequis

| Outil | Version |
|-------|---------|
| JDK | >= 8 |
| Spring Tool Suite (STS) | 4.x |
| XAMPP (MySQL + Apache) | Latest |
| Postman (optionnel) | Latest |

---

## 🗂️ Structure du projet

```
produits/
├── pom.xml                                         ← Dépendances Maven
└── src/
    ├── main/
    │   ├── java/com/gt/produits/
    │   │   ├── ProduitsApplication.java             ← Point d'entrée @SpringBootApplication
    │   │   ├── entities/
    │   │   │   └── Produit.java                     ← Entité JPA (@Entity)
    │   │   ├── repos/
    │   │   │   └── ProduitRepository.java           ← Couche Persistance (JpaRepository)
    │   │   ├── service/
    │   │   │   ├── ProduitService.java              ← Interface Service
    │   │   │   └── ProduitServiceImpl.java          ← Implémentation (@Service)
    │   │   └── controllers/
    │   │       └── ProduitController.java           ← Couche Présentation (@Controller)
    │   └── resources/
    │       ├── application.properties               ← Config DB + JPA + Thymeleaf
    │       └── templates/produits/
    │           ├── list.html                        ← Vue liste + recherche
    │           ├── form.html                        ← Vue formulaire (create + edit)
    │           └── detail.html                      ← Vue détail
    └── test/
        └── java/com/gt/produits/
            └── ProduitsApplicationTests.java        ← Tests CRUD JUnit
```

---

## ⚙️ Architecture en couches (selon le cours)

```
┌─────────────────────────────────────────────┐
│  Presentation Layer  → ProduitController     │  (Thymeleaf + Bootstrap)
├─────────────────────────────────────────────┤
│  Business Layer      → ProduitService        │  (logique métier, validation)
├─────────────────────────────────────────────┤
│  Persistence Layer   → ProduitRepository     │  (JpaRepository, SQL auto)
├─────────────────────────────────────────────┤
│  Database            → MySQL (spring_DB)     │  (table: produit)
└─────────────────────────────────────────────┘
```

---

## 🚀 Étapes pour lancer le projet

### 1. Lancer XAMPP
- Démarrer **Apache** et **MySQL**
- Ouvrir **phpMyAdmin** → vérifier que MySQL fonctionne

### 2. Importer dans STS
- File → Import → Existing Maven Projects → sélectionner ce dossier
- Maven téléchargera automatiquement les dépendances

### 3. Vérifier application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/spring_DB?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
> La base de données `spring_DB` et la table `produit` seront créées **automatiquement**.

### 4. Lancer l'application
- Clic droit sur le projet → Run As → **Spring Boot App**
- Console: attendre `Tomcat started on port(s): 8080`

### 5. Accéder à l'application
```
http://localhost:8080/produits
```

---

## 🧪 Tester les opérations CRUD (JUnit)

Ouvrir `ProduitsApplicationTests.java` → clic droit sur une méthode → **Run As → JUnit Test**

| Méthode | Description |
|---------|-------------|
| `testCreateProduit()` | INSERT un produit |
| `testFindProduit()` | SELECT par id=1 |
| `testUpdateProduit()` | UPDATE prix du produit id=1 |
| `testDeleteProduit()` | DELETE produit id=1 |
| `testListerTousProduits()` | SELECT tous les produits |
| `testSearchProduit()` | SELECT par nom contenant "Dell" |

---

## 🌐 URLs disponibles

| Méthode | URL | Description |
|---------|-----|-------------|
| GET | `/produits` | Liste de tous les produits |
| GET | `/produits/new` | Formulaire de création |
| POST | `/produits/save` | Enregistrer un nouveau produit |
| GET | `/produits/edit/{id}` | Formulaire de modification |
| POST | `/produits/update` | Mettre à jour un produit |
| GET | `/produits/delete/{id}` | Supprimer un produit |
| GET | `/produits/{id}` | Voir le détail d'un produit |
| GET | `/produits/search?keyword=xxx` | Rechercher par nom |

---

## 📦 Dépendances Maven (pom.xml)

| Dépendance | Rôle |
|-----------|------|
| `spring-boot-starter-web` | Spring MVC, Tomcat embarqué |
| `spring-boot-starter-thymeleaf` | Moteur de templates HTML |
| `spring-boot-starter-data-jpa` | JPA, Hibernate, Repository |
| `spring-boot-starter-validation` | Validation des formulaires |
| `mysql-connector-java` | Driver MySQL |
| `spring-boot-devtools` | Rechargement automatique |

---

## 💡 Annotations clés utilisées

| Annotation | Rôle |
|-----------|------|
| `@Entity` | Marque une classe comme entité JPA (table en BD) |
| `@Id` / `@GeneratedValue` | Clé primaire auto-incrémentée |
| `@Repository` | Couche persistance (implicite via JpaRepository) |
| `@Service` | Couche service, Bean Spring |
| `@Controller` | Contrôleur MVC, retourne des vues |
| `@Autowired` | Injection de dépendance (Spring IoC) |
| `@SpringBootApplication` | Point d'entrée de l'application |
