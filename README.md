Ihab Dahri

# TaskBoard

Application de gestion de tâches réalisée avec Jakarta Faces.

Les tâches sont affichées en trois colonnes selon leur statut : à faire, en cours et
terminées. On peut créer une tâche, l'ouvrir pour la modifier ou la supprimer.
Les saisies sont vérifiées, et les erreurs s'affichent à côté du champ concerné.

Chaque page est liée à un backing bean, et les tâches sont gérées en mémoire par un
bean CDI. Elles sont chargées depuis un fichier texte au démarrage de l'application.
