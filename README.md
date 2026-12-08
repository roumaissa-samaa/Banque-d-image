# Banque d'images - Jakarta EE

Application web permettant de visionner les images d'une banque selon deux modes :

- **Aléatoire** : 50 images choisies au hasard, toutes catégories confondues.
- **Personnalisé** : l'utilisateur choisit une catégorie et un nombre *n*, puis visualise *n* images aléatoires de cette catégorie.

## Technologies

Java 17, Jakarta EE 10 (Servlet, JSP, CDI), Maven, GlassFish 7.

## Architecture MVC

| Couche | Composants |
|---|---|
| Contrôleur | `FrontController` (servlet unique), `Command`, `RandomGalleryCommand`, `CustomGalleryCommand`, `CommandSelector` (méthode producer), qualifier `@Selected` |
| Modèle | `GalleryService`, `ImageBank`, `ImageCategory`, `Image` |
| Vue | `gallery.jsp`, `custom.jsp`, `error.jsp`, `header.jsp`, `style.css` |

Les dépendances entre composants sont gérées par CDI (`@Inject`, `@Produces`).

## Lancement

1. Compiler le projet :
   ```
   mvn clean package
   ```
2. Déployer `target/imagebank.war` sur GlassFish.
3. Ouvrir http://localhost:8080/imagebank/gallery