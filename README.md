# AP5 — Exemples AspectJ

Ce projet Maven reproduit les premiers exemples de la partie 1 : un programme Java simple, puis un aspect écrit dans la syntaxe native AspectJ qui ajoute des traitements avant et après `Application.main`, sans modifier cette méthode.

La configuration suit les versions de la démonstration (`aspectjrt` 1.9.6 et niveau de langage Java 8) et délègue la compilation avec tissage au compilateur AspectJ via le plugin Maven.

```powershell
mvn "-Dmaven.repo.local=../maven-cache" clean compile
java -cp "target/classes;..\maven-cache\org\aspectj\aspectjrt\1.9.6\aspectjrt-1.9.6.jar" org.sid.Application
```

L’application bancaire `org.sid.Application` reprend l’exemple de la partie 2 : créer un compte, verser, retirer et consulter son solde. La règle de solde suffisant est ajoutée par `WithdrawalGuardAspect`; la validation se fait dans l’aspect avant l’appel métier. `SecurityAspect` demande les identifiants avant le démarrage, et `LoggingAspect` journalise les méthodes métier et leur durée dans `ap5.log`.

Pour cette démonstration locale, les identifiants sont `admin` et `1234`. Ils sont codés en dur uniquement pour reproduire le cours; ce mécanisme n’est pas une authentification adaptée à un vrai service.

`CallSiteAspect` complète l’exemple en distinguant l’événement `call` (au site d’appel, avec le contexte de l’appelant) de `execution` (dans la méthode métier). La création de `BankServiceImpl` est également journalisée après son initialisation; un conseil autour ne peut pas empêcher la construction déjà engagée.

L’application `org.sid.Application` conserve aussi les deux écritures d’aspect sur `main` : syntaxe native AspectJ et annotations `@Aspect`, `@Pointcut`, `@Before`, `@After`. Les exemples isolés sous `org.sid.around` montrent le rôle de `proceed()` : sans cet appel, la méthode interceptée est court-circuitée; avec lui, elle s’exécute entre les traitements avant et après.

```powershell
java -cp "target/classes;..\maven-cache\org\aspectj\aspectjrt\1.9.6\aspectjrt-1.9.6.jar" org.sid.around.ShortCircuitApplication
java -cp "target/classes;..\maven-cache\org\aspectj\aspectjrt\1.9.6\aspectjrt-1.9.6.jar" org.sid.around.ProceedingApplication
```

Les exemples `@Around` ciblent des méthodes différentes des conseils `@Before`/`@After`, afin d’éviter le chevauchement circulaire signalé pendant le cours.
