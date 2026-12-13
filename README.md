# AP5 — Exemples AspectJ

Ce projet Maven reproduit les premiers exemples de la partie 1 : un programme Java simple, puis un aspect écrit dans la syntaxe native AspectJ qui ajoute des traitements avant et après `Application.main`, sans modifier cette méthode.

La configuration suit les versions de la démonstration (`aspectjrt` 1.9.6 et niveau de langage Java 8) et délègue la compilation avec tissage au compilateur AspectJ via le plugin Maven.

```powershell
mvn "-Dmaven.repo.local=../maven-cache" clean compile
java -cp "target/classes;..\maven-cache\org\aspectj\aspectjrt\1.9.6\aspectjrt-1.9.6.jar" org.sid.Application
```

L’exécution attendue affiche le message de l’aspect avant celui de l’application, puis le message après. Les exemples en syntaxe annotée et autour (`@Around`) seront ajoutés dans des sous-étapes distinctes.
