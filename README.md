# AP5 — Exemples AspectJ

Ce projet Maven reproduit les premiers exemples de la partie 1 : un programme Java simple, puis un aspect écrit dans la syntaxe native AspectJ qui ajoute des traitements avant et après `Application.main`, sans modifier cette méthode.

La configuration suit les versions de la démonstration (`aspectjrt` 1.9.6 et niveau de langage Java 8) et délègue la compilation avec tissage au compilateur AspectJ via le plugin Maven.

```powershell
mvn "-Dmaven.repo.local=../maven-cache" clean compile
java -cp "target/classes;..\maven-cache\org\aspectj\aspectjrt\1.9.6\aspectjrt-1.9.6.jar" org.sid.Application
```

L’application `org.sid.Application` montre les deux écritures d’aspect sur la même méthode : syntaxe native AspectJ et annotations `@Aspect`, `@Pointcut`, `@Before`, `@After`. Les exemples isolés sous `org.sid.around` montrent le rôle de `proceed()` : sans cet appel, la méthode interceptée est court-circuitée; avec lui, elle s’exécute entre les traitements avant et après.

```powershell
java -cp "target/classes;..\maven-cache\org\aspectj\aspectjrt\1.9.6\aspectjrt-1.9.6.jar" org.sid.around.ShortCircuitApplication
java -cp "target/classes;..\maven-cache\org\aspectj\aspectjrt\1.9.6\aspectjrt-1.9.6.jar" org.sid.around.ProceedingApplication
```

Les exemples `@Around` ciblent des méthodes différentes des conseils `@Before`/`@After`, afin d’éviter le chevauchement circulaire signalé pendant le cours.
