# ImageBank — Banque d'images (Jakarta EE)

**Auteur :** [Ton Prénom] [Ton Nom]  
**Formation :** Master SIME — Université de Rouen Normandie  
**UE :** Web Dynamique côté Serveur

---

## Présentation du projet

**ImageBank** est une application web dynamique développée en **Jakarta EE 10** (Java 17) permettant de parcourir et visualiser des images classées par catégories. L'application propose deux modes de fonctionnement :
* **Mode aléatoire :** affiche une sélection aléatoire de 50 images parmi l'ensemble de la banque d'images.
* **Mode personnalisé :** permet à l'utilisateur de choisir une catégorie et un nombre précis $n$ d'images à afficher via un formulaire, avec gestion des erreurs de saisie.

---

## Architecture technique

L'application repose sur une **architecture MVC (Modèle-Vue-Contrôleur)** couplée aux patrons de conception **Front Controller** et **Command**, ainsi qu'à l'injection de dépendances via **Jakarta CDI** :

### 1. Contrôleur (`fr.urn.mastersime.controller` & `fr.urn.mastersime.command`)
* **`FrontController`** : Servlet unique (`@WebServlet`) interceptant les requêtes HTTP (`GET` et `POST`). Elle charge les images en mémoire au démarrage (`init()`) via `ServletContext.getRealPath("/images")` et délègue le traitement à la commande appropriée avant de transférer la requête (`RequestDispatcher.forward`) vers la vue.
* **`Command` (Patron Command)** : Classe abstraite définissant le contrat de traitement (`process()`).
  * `RandomGalleryCommand` : gère l'affichage de la galerie aléatoire.
  * `CustomGalleryCommand` : gère l'affichage du formulaire personnalisé (`GET`) et le traitement des paramètres (`POST`).
* **`CommandProducer`** : Bean CDI (`@ApplicationScoped`) utilisant `@Produces` et `@Named` pour instancier et injecter les commandes dans le `FrontController`.

### 2. Modèle (`fr.urn.mastersime.model`)
* **`Image`** : Représente une image (nom et chemin relatif).
* **`ImageCategory`** : Représente une catégorie d'images (correspondant aux sous-dossiers de `webapp/images`).
* **`ImageBank`** : Bean `@ApplicationScoped` stockant les catégories et fournissant les méthodes de tirage aléatoire.
* **`GalleryService`** : Service métier (`@ApplicationScoped`) servant d'interface entre les commandes et `ImageBank`.

### 3. Vues (`src/main/webapp/WEB-INF/views/`)
Les vues JSP sont placées dans `WEB-INF` afin d'empêcher tout accès direct et de garantir le passage par le contrôleur :
* **`gallery.jsp`** : Affiche la grille d'images sélectionnées.
* **`custom.jsp`** : Affiche le formulaire de sélection de la catégorie et du nombre d'images.
* **`error.jsp`** : Affiche un message explicite en cas d'erreur utilisateur ou serveur.