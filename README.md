# TaskBoard

Auteur:Ihab Dahri

Une to-do list faite avec Jakarta Faces. Les tâches sont rangées en trois colonnes
(à faire, en cours, terminées). On peut en créer, les modifier et les supprimer.
J'ai aussi ajouté une date d'échéance : les tâches en retard s'affichent en rouge.

Il n'y a pas de servlet à écrire, c'est FacesServlet qui fait le contrôleur. Chaque page
a son backing bean (TaskListBean, NewTaskBean, DetailTaskBean) et les tâches sont gérées
par TaskRepository. Au démarrage elles sont lues depuis WEB-INF/tasks.txt, et elles y
sont sauvegardées quand l'application s'arrête.

Pour lancer le projet (Java 17, Maven, GlassFish 7) :

    mvn clean package
    asadmin deploy --force=true target/taskboard.war

Puis aller sur http://localhost:8080/taskboard/
