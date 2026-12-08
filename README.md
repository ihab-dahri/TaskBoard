# TaskBoard

Application de gestion de tâches réalisée avec Jakarta Faces.

**Auteur :** Ihab Dahri

## Fonctionnalités

- Afficher les tâches en trois colonnes : à faire, en cours, terminées.
- Créer, modifier et supprimer une tâche.
- Vérifier les saisies (nom et description obligatoires).
- Ajouter une date d'échéance des tâches.
## Technologies

- Java 17, Jakarta EE 10
- Jakarta Faces (Facelets), CDI
- GlassFish 7, Maven

## Architecture (MVC avec Faces)

- **Contrôleur** : `FacesServlet`, fournie par le framework. Il n'y a aucune servlet à écrire.
- **Modèle** : `Task` et `TaskRepository`, qui stocke les tâches en mémoire (bean CDI `@ApplicationScoped`).
- **Vues et backing beans** :
  - `tasks.xhtml` avec `TaskListBean` : liste des tâches
  - `form.xhtml` avec `NewTaskBean` : création d'une tâche
  - `details.xhtml` avec `DetailTaskBean` : modification et suppression

## Fonctionement

1. Au démarrage, `TaskRepository` charge les tâches depuis `WEB-INF/tasks.txt`.
2. Chaque page est liée à un backing bean grâce aux expressions `#{...}`.
3. Quand on soumet un formulaire, Faces vérifie les champs. En cas d'erreur, le message s'affiche à côté du champ.
4. Si tout est valide, la méthode du bean est appelée (créer, modifier ou supprimer), puis on revient à l'accueil.
5. Sur la page de détail, l'`id` passé dans l'URL sert à charger la bonne tâche.

## Lancement

```bash
mvn clean package
asadmin deploy --force=true target/taskboard.war
```

Puis ouvrir : http://localhost:8080/taskboard/
