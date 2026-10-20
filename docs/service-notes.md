# Atelier 4 — IoC, injection de dépendances et couche Service

**Projet :** AutoLoc  
**Étudiant :** Wael Bennoamen  
**Atelier :** Atelier 4 — IoC, injection de dépendances et couche Service

---

## A. Modes d'injection comparés

| Critère | Injection par constructeur | Injection par attribut (`@Autowired`) |
|---|---|---|
| Champ `final` possible | Oui, la dépendance est obligatoire et immuable | Non, le champ ne peut pas être `final` dans le cas habituel de l'injection par attribut |
| Dépendance visible | Oui, dans le constructeur, généré par Lombok avec `@RequiredArgsConstructor` | Non, elle est déclarée directement dans la classe |
| Utilisation hors du conteneur Spring | La dépendance doit être fournie au constructeur | Le champ reste non initialisé si Spring n'effectue pas l'injection |
| Signalement par SonarQube for IDE | Bonne pratique recommandée | Règle `java:S6813` observée lors du test |
| Avantage principal | Dépendances obligatoires et objet correctement construit | Écriture plus courte |
| Inconvénient principal | Le constructeur peut devenir long si trop de dépendances sont nécessaires | Dépendance moins visible et champ non `final` |

**Conclusion :** dans le projet AutoLoc, l'injection par constructeur est utilisée dans les services. L'annotation Lombok `@RequiredArgsConstructor` génère un constructeur pour les attributs `final`, que Spring utilise automatiquement lorsque le constructeur est unique. Le service reçoit ainsi ses dépendances obligatoires dès sa création.

## B. Services et dépendances injectées

| Service | Dépendance injectée | Mode d'injection | Justification |
|---|---|---|---|
| `AgenceServiceImpl` | `IAgenceRepository` | Constructeur | Dépendance obligatoire, champ `final` et faible couplage |
| `ClientServiceImpl` | `IClientRepository` | Constructeur | Dépendance obligatoire, champ `final` et faible couplage |
| `ContratServiceImpl` | `IContratRepository` | Constructeur | Dépendance obligatoire, champ `final` et faible couplage |
| `EmployeServiceImpl` | `IEmployeRepository` | Constructeur | Dépendance obligatoire, champ `final` et faible couplage |
| `EquipementServiceImpl` | `IEquipementRepository` | Constructeur | Dépendance obligatoire, champ `final` et faible couplage |
| `MaintenanceServiceImpl` | `IMaintenanceRepository` | Constructeur | Dépendance obligatoire, champ `final` et faible couplage |
| `PaiementServiceImpl` | `IPaiementRepository` | Constructeur | Dépendance obligatoire, service en lecture seule |
| `ReservationServiceImpl` | `IReservationRepository` | Constructeur | Dépendance obligatoire, champ `final` et faible couplage |
| `VehiculeServiceImpl` | `IVehiculeRepository` | Constructeur | Dépendance obligatoire, champ `final` et faible couplage |

**Remarque :** `@RequiredArgsConstructor` de Lombok génère le constructeur à partir des champs `final`. Spring injecte les repositories correspondants. Chaque service dépend d'une interface plutôt que d'une implémentation concrète, ce qui facilite les tests et réduit le couplage. Les services ne conservent pas de données métier modifiables dans des attributs d'instance.

## C. Messages d'erreur du conteneur Spring

### Message 1 — Bean `IContratService` introuvable

**Exception :** `NoSuchBeanDefinitionException`, généralement signalée au démarrage à travers une `UnsatisfiedDependencyException`.

**Bean concerné :** `IContratService`, demandé par le constructeur de `ContratController`.

**Causes possibles :**
- L'annotation `@Service` est absente de `ContratServiceImpl`.
- La classe se trouve en dehors du package couvert par le scan Spring.

**Corrections possibles :**
- Ajouter `@Service` sur `ContratServiceImpl`.
- Vérifier que la classe se trouve dans le package racine de l'application ou dans l'un de ses sous-packages.

### Message 2 — Plusieurs beans `Notificateur`

**Exception :** `NoUniqueBeanDefinitionException`.

**Cause :** les beans `emailNotificateur` et `smsNotificateur` ont un type compatible. Spring ne sait pas lequel injecter dans `NotificationController`.

**Deux corrections possibles :**
- Ajouter `@Primary` sur la classe du bean à privilégier par défaut.
- Ajouter `@Qualifier("emailNotificateur")` au paramètre du constructeur correspondant.

### Message 3 — Dépendance circulaire

**Exception :** `BeanCurrentlyInCreationException` dans le cas d'un cycle de création de beans.

**Cause :** `clientServiceImpl` et `reservationServiceImpl` dépendent mutuellement l'un de l'autre. Avec l'injection par constructeur, chaque bean doit être construit avant d'être injecté dans l'autre. Le cycle empêche donc leur création normale.

**Piste de conception :** extraire la responsabilité commune dans un troisième composant dont les deux services dépendent, ou supprimer l'une des deux dépendances.

**Méthode de lecture :** dans une longue trace, examiner la description de l'erreur et les lignes `Caused by` afin d'identifier la cause initiale.

## D. Anomalies SonarQube for IDE

### 1. Règle `java:S6813` — Injection par attribut

**Problème :** une version temporaire de `ClientServiceImpl` injectait le repository directement dans un attribut avec `@Autowired`. SonarQube for IDE a signalé la règle *Field dependency injection should be avoided*.

**Correction appliquée :** remplacer l'injection par attribut par l'injection par constructeur, avec `@RequiredArgsConstructor` et le champ `private final IClientRepository clientRepository;`.

**Résultat :** après correction, SonarQube for IDE affiche `No Issues` pour `ClientServiceImpl.java`.

### 2. Règle `java:S1192` — Littéral de chaîne répété

**Problème :** le littéral `"Contrat"` était répété trois fois dans `ContratServiceImpl`, notamment dans les appels à `ResourceNotFoundException`.

**Correction appliquée :** déclarer la constante `private static final String NOM_RESSOURCE = "Contrat";` puis la réutiliser dans les méthodes concernées.

**Résultat :** la chaîne n'est plus répétée dans ces appels. Après correction, SonarQube for IDE affiche `No Issues` pour `ContratServiceImpl.java`.

### 3. Règle `java:S6809` — Appel interne d'une méthode transactionnelle

**Problème :** dans `ContratServiceImpl`, certaines méthodes appelaient `findById(id)` depuis une autre méthode de la même classe. Un appel interne de ce type peut contourner le proxy Spring et empêcher l'application des conseils transactionnels associés à la méthode appelée.

**Correction appliquée :** utiliser directement `contratRepository.findById(id).orElseThrow(...)` dans les méthodes concernées, avec `ResourceNotFoundException` lorsque le contrat n'existe pas.

**Résultat :** après correction, SonarQube for IDE affiche `No Issues` pour `ContratServiceImpl.java`.

### Remarque — Expérience avec `java:S112`

L'expérience a consisté à remplacer temporairement `ResourceNotFoundException` par `RuntimeException` dans `findById`. Le panneau SonarQube for IDE affichait alors `No findings to display`. La règle S112 n'est donc pas comptée parmi les anomalies détectées dans ce travail. Le code d'origine a ensuite été restauré.

**Conclusion :** trois anomalies ont été étudiées et corrigées : S6813, S1192 et S6809. Les résultats indiqués concernent les fichiers analysés après correction.

## E. Questions de compréhension

### 1. Où est le `new` de `ContratServiceImpl` et qui l'exécute ?

Le code applicatif ne contient pas explicitement de `new ContratServiceImpl()`. Spring détecte la classe annotée `@Service` pendant le scan des composants, crée le bean, lui fournit ses dépendances par constructeur et gère son cycle de vie. C'est un exemple d'Inversion de Contrôle.

### 2. Pourquoi un contrôleur dépend-il de `IContratService` plutôt que de `ContratServiceImpl` ?

Une interface réduit le couplage entre les couches. Le contrôleur dépend d'un contrat stable plutôt que d'une implémentation concrète. Cela facilite les tests et permet de changer l'implémentation sans modifier le contrôleur.

### 3. Pourquoi un service singleton doit-il rester sans état ? Donnez un exemple de bug.

Un service singleton est partagé entre plusieurs requêtes. Si le service conserve un attribut modifiable comme `contratCourant`, la requête de l'utilisateur A peut être écrasée par celle de l'utilisateur B. L'utilisateur A risque alors de lire ou de modifier le contrat de B. Les données propres à une requête doivent rester dans des variables locales ou des paramètres de méthode.

### 4. Pourquoi `update()` charge-t-il l'entité existante avant d'appeler `save()` ?

Cette approche permet de vérifier que l'entité existe et de ne modifier que les champs autorisés, sans remplacer involontairement son identifiant ou ses associations. Pour un `Contrat`, remplacer directement l'entité reçue pourrait également avoir des conséquences sur la collection des paiements si `orphanRemoval=true` et que cette collection est vide ou incomplète.

### 5. Quelle est la différence entre `@Component` et `@Bean`, puis entre `@Primary` et `@Qualifier` ? Pourquoi `IPaiementService` est-il en lecture seule ?

- `@Component` : annotation placée sur une classe que Spring détecte automatiquement pendant le scan.
- `@Bean` : annotation placée sur une méthode d'une classe `@Configuration` qui retourne un objet géré par Spring.
- `@Primary` : désigne le bean à privilégier par défaut lorsqu'il existe plusieurs candidats compatibles.
- `@Qualifier` : permet de sélectionner explicitement un bean au point d'injection.
- `IPaiementService` n'expose que `findById()` et `findAll()`. Dans la conception du projet, les paiements sont gérés par l'intermédiaire du contrat et de la relation de cascade avec `orphanRemoval`. Cette organisation centralise la gestion des paiements dans le service du contrat.
