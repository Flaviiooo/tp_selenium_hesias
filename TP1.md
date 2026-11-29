# TP Moment Jeux


## Sommaire


- [Jour 1 : premiers tests Selenium](#jour-1--premiers-tests-selenium)
  - [Partie 1 : Premiers pas](#partie-1--premiers-pas)
  - [Partie 2 : Localiser les éléments](#partie-2--localiser-les-éléments)
  - [Partie 3 : Interagir avec la page](#partie-3--interagir-avec-la-page)
  - [Partie 4 : Les attentes](#partie-4--les-attentes)
  - [Partie 5 : Erreurs et debug](#partie-5--erreurs-et-debug)
  - [Partie 6 : Pour aller plus loin](#partie-6--pour-aller-plus-loin)


## Jour 1 : premiers tests Selenium


### Contexte


Vous allez écrire vos premiers tests Selenium sur l'application Moment Jeux. Toute la journée, vous écrivez les tests directement dans les classes de test : l'objectif est de prendre en main WebDriver, les locators, les interactions et les attentes.

Avant de commencer :
- lancez l'application en suivant le `README.md`
- connectez-vous une première fois à la main avec `admin` / `123`, puis avec `jacklynhyde` / `123`, et faites le tour des pages
- gardez les DevTools (F12) ouverts : vous en aurez besoin pour trouver vos sélecteurs

À créer dans `src/test/` :
- Dossier `fr.kevin.moment_jeux.selenium`
- C'est ici que vous écrirez votre code Selenium

Certains tests ajoutent des données (comptes, commentaires). Si la base devient incohérente, `make db` la remet dans son état d'origine.

Lancez vos tests depuis IntelliJ ou avec `mvn test`


###  Partie 1 : Premiers pas


#### Exercice 1.1 : Créer `BaseTest.java`


- **Consigne** : Créer une classe abstraite `BaseTest`
- **Rôle** : Classe parente de toutes les classes de test, elle gère l'ouverture et la fermeture du navigateur

| Méthode      | Annotation    | Rôle                                                       |
|--------------|---------------|------------------------------------------------------------|
| `setUp()`    | `@BeforeEach` | Ouvre un Chrome neuf, maximise la fenêtre et configure une attente implicite de 5 secondes |
| `tearDown()` | `@AfterEach`  | Ferme le navigateur (attention au cas où le driver est null) |

- Attributs de la classe :
  - `protected static final String BASE_URL` : `http://localhost:8081`
  - `protected WebDriver driver`

L'attente implicite s'applique à chaque `findElement()` : si l'élément n'est pas encore dans la page, Selenium réessaie jusqu'à 5 secondes avant de lever une `NoSuchElementException`.


#### Exercice 1.2 : Premier test


- **Consigne** : Créer une classe `LoginTest` qui hérite de `BaseTest`, et un test `testLoginPageIsDisplayed()`

Ce que doit faire le test :
- Ouvrir la page `/login`
- Vérifier que le titre de la page est "Se connecter"


#### Exercice 1.3 : Page protégée


- **Consigne** : Créer un test `testGamesPageRedirectsToLogin()` dans `LoginTest`

Ce que doit faire le test :
- Ouvrir la page `/jeu` sans être connecté
- Vérifier que l'URL courante se termine par `/login`


#### Exercice 1.4 : Naviguer dans l'historique


- **Consigne** : Créer un test `testNavigateBackToLogin()` dans `LoginTest`

Ce que doit faire le test :
- Ouvrir `/login`, puis `/inscription`
- Revenir en arrière et vérifier qu'on est de nouveau sur `/login`
- Avancer et vérifier qu'on est sur `/inscription`


###  Partie 2 : Localiser les éléments


Vous pouvez tester vos selecteurs dans la console des DevTools (`$$()` pour le CSS, `$x()` pour le XPath) et vérifiez qu'il ne trouve qu'un seul élément, et qu'il soit le bon.


#### Exercice 2.1 : Les éléments de la page de connexion


- **Consigne** : Créer un test `testLoginFormElements()` dans `LoginTest`

Ce que doit faire le test :
- Ouvrir `/login`
- Vérifier que le champ pseudo est affiché, et que son placeholder est "Pseudo ou email"
- Vérifier que le champ mot de passe est de type `password`
- Vérifier que le `h1` contient "Se connecter"
- Vérifier la présence du lien "S'inscrire"


#### Exercice 2.2 : Un sélecteur par élément


- **Consigne** : Sans écrire de test, trouvez un sélecteur CSS **et** un sélecteur XPath pour chacun des éléments suivants, conservez ces sélecteurs dans un fichier à part.

Connecté avec `admin` :
- le lien du pseudo de l'utilisateur connecté, en haut à droite
- le bouton de déconnexion
- la barre de recherche
- le lien "Les jeux" du fil d'Ariane, sur la page d'accueil
- le lien "Télécharger export Excel"

Sur la page `/jeu` :
- toutes les cartes de jeu
- le nom du premier jeu affiché
- l'icône "+" pour ajouter un jeu
- le texte "page 1 sur 4"

Sur la fiche d'un jeu :
- l'éditeur du jeu
- le titre "Commentaires"
- la liste des plateformes


###  Partie 3 : Interagir avec la page


#### Exercice 3.1 : Passer à l'attente explicite


L'attente implicite ne sait attendre qu'une chose : qu'un élément existe dans la page. Elle ne sait pas attendre qu'il soit visible, cliquable, qu'un texte change ou que l'URL soit la bonne, et c'est précisément ce dont vous allez avoir besoin en interagissant avec la page.

Il ne faut pas mélanger les deux types d'attentes : leurs délais se cumulent de façon imprévisible.

- **Consigne** : Supprimer l'attente implicite de `setUp()`
- **Consigne** : Ajouter un attribut `protected WebDriverWait wait` dans `BaseTest`, initialisé dans `setUp()` avec un délai de 10 secondes

À partir de maintenant : pas d'attente implicite. Dès qu'un test dépend d'un changement de la page (chargement, redirection, apparition d'un message), il passe par `wait`.


#### Exercice 3.2 : Se connecter


- **Consigne** : Créer un test `testLoginAsGamer()` dans `LoginTest`

Ce que doit faire le test :
- Se connecter avec `jacklynhyde` / `123`
- Vérifier qu'on arrive sur la page d'accueil (titre "Avis")
- Vérifier que le pseudo affiché en haut à droite est "jacklynhyde"


#### Exercice 3.3 : Se connecter avec son email


- **Consigne** : Créer un test `testLoginWithEmail()` dans `LoginTest`

Ce que doit faire le test :
- Se connecter avec `admin@gmail.com` / `123`, en validant cette fois avec `Keys.ENTER`
- Vérifier que le pseudo affiché est "admin"


#### Exercice 3.4 : Mauvais identifiants 


- **Consigne** : Créer un test `testLoginWithWrongPassword()` dans `LoginTest`

Ce que doit faire le test :
- Se connecter avec `admin` et un mauvais mot de passe
- Vérifier que l'URL contient `error`
- Vérifier que le message "Identifiants sont incorrects !" s'affiche


#### Exercice 3.5 : Factoriser la connexion


Vous avez écrit trois fois le même code de connexion.

- **Consigne** : Ajouter une méthode `protected void login(String username, String password)` dans `BaseTest`, puis l'utiliser dans les tests précédents


#### Exercice 3.6 : Se déconnecter


- **Consigne** : Créer un test `testLogout()` dans `LoginTest`

Ce que doit faire le test :
- Se connecter avec `admin`
- Cliquer sur le bouton de déconnexion
- Vérifier qu'on revient sur `/login`
- Ouvrir `/jeu` et vérifier qu'on est redirigé vers `/login`


#### Exercice 3.7 : Créer un compte


- **Consigne** : Créer une classe `RegisterTest` et un test `testRegisterNewGamer()`

Ce que doit faire le test :
- Ouvrir `/inscription`
- Remplir le formulaire avec un pseudo, un email, une date de naissance et un mot de passe (penser à l'unicité du pseudo et de l'email !)
- Vérifier qu'on est redirigé vers `/login` avec le message "Votre compte a été créé avec succès !"
- Se connecter avec le nouveau compte et vérifier le pseudo affiché


#### Exercice 3.8 : Formulaire d'inscription vide


- **Consigne** : Créer un test `testRegisterWithEmptyForm()` dans `RegisterTest`

Ce que doit faire le test :
- Envoyer le formulaire d'inscription sans rien remplir
- Vérifier qu'on reste sur `/inscription`
- Vérifier que 4 messages d'erreur sont affichés
- Vérifier que l'un d'eux est "Le pseudo est obligatoire"


#### Exercice 3.9 : Pseudo invalide


- **Consigne** : Créer un test `testRegisterWithInvalidNickname()` dans `RegisterTest`

Ce que doit faire le test :
- Remplir le formulaire correctement, sauf le pseudo : "é"
- Vérifier que le message d'erreur du pseudo commence par "Le pseudo doit contenir entre 3 et 30 caractères"


#### Exercice 3.10 : Les listes déroulantes


- **Consigne** : Créer une classe `NewGameTest` et un test `testSelectGameFields()`

Ce que doit faire le test :
- Se connecter avec `admin` et ouvrir `/jeu/nouveau`
- Choisir le genre "RPG" par son texte, la classification "PEGI 16" et l'éditeur "Nintendo"
- Vérifier, pour chacune des listes, que l'option sélectionnée est la bonne


#### Exercice 3.11 : La sélection multiple


- **Consigne** : Créer un test `testSelectPlatforms()` dans `NewGameTest`

Ce que doit faire le test :
- Sur `/jeu/nouveau`, sélectionner les plateformes "PC", "PS5" et "Switch"
- Vérifier que 3 plateformes sont sélectionnées
- Désélectionner "PS5" et vérifier qu'il en reste 2
- Vérifier que le champ texte au-dessus de la liste affiche les plateformes choisies


#### Exercice 3.12 : Formulaire de jeu incomplet


- **Consigne** : Créer un test `testCreateGameWithoutPlatform()` dans `NewGameTest`

Ce que doit faire le test :
- Remplir le nom, la date de sortie et la description, sans choisir de plateforme
- Valider le formulaire
- Vérifier que le message "Choisissez au moins une plateforme" s'affiche


#### Exercice 3.13 : Une pop-up JavaScript


- **Consigne** : Créer une classe `ModerationTest` et un test `testCancelReviewDeletion()`

Ce que doit faire le test :
- Se connecter avec `admin`
- Afficher uniquement les commentaires "À modérer" grâce à la liste déroulante de la page d'accueil
- Retenir le nombre de commentaires affichés
- Cliquer sur le bouton "Refuser" du premier commentaire
- Vérifier le texte de la pop-up : "Supprimer définitivement ce commentaire ?"
- Cliquer sur "Annuler", puis vérifier que le nombre de commentaires n'a pas changé


#### Exercice 3.14 : Défiler jusqu'au footer


- **Consigne** : Créer une classe `FooterTest` et un test `testScrollToFooter()`

Ce que doit faire le test :
- Se connecter, faire défiler la page jusqu'au titre "Les genres les plus représentés" avec `Actions`
- Vérifier que les trois listes du footer contiennent chacune au moins un lien


###  Partie 4 : Les attentes


Les pages suivantes changent sans être rechargées : résultats de recherche chargés en arrière-plan, formulaires qui s'ouvrent, messages qui disparaissent. Choisissez à chaque fois la bonne condition d'attente avec `ExpectedConditions`.


#### Exercice 4.1 : La recherche


La barre de recherche interroge le serveur à partir de 2 caractères, 300 ms après la dernière frappe. Elle affiche au maximum 5 jeux, dont le nom **ou** le genre contient le texte saisi.

- **Consigne** : Créer une classe `SearchTest` et un test `testSearchCraft()`

Ce que doit faire le test :
- Se connecter et taper "craft" dans la barre de recherche
- Attendre que les résultats s'affichent et vérifier qu'il y en a 4
- Vérifier que le premier résultat est "Minecraft"


#### Exercice 4.2 : Aucun résultat


- **Consigne** : Créer un test `testSearchWithoutResult()` dans `SearchTest`

Ce que doit faire le test :
- Rechercher "zzz"
- Vérifier que le message "Aucun jeu trouvé" s'affiche


#### Exercice 4.3 : Recherche par genre


- **Consigne** : Créer un test `testSearchByGenre()` dans `SearchTest`

Ce que doit faire le test :
- Rechercher "fps" et vérifier que les 4 résultats affichent bien le genre "FPS"
- Rechercher "rpg" et vérifier que 5 résultats seulement sont affichés


#### Exercice 4.4 : Moins de 2 caractères


- **Consigne** : Créer un test `testSearchTooShort()` dans `SearchTest`

Ce que doit faire le test :
- Taper "w" dans la barre de recherche
- Vérifier qu'aucune liste de résultats n'est affichée


#### Exercice 4.5 : Fermer et cliquer


- **Consigne** : Créer un test `testSearchEscapeAndClick()` dans `SearchTest`

Ce que doit faire le test :
- Rechercher "pok", attendre les résultats, puis appuyer sur Échap
- Vérifier que la liste a disparu et que le champ est vide
- Rechercher "zelda" et cliquer sur le résultat
- Vérifier qu'on arrive sur la fiche de "Zelda : Tears of the Kingdom"


#### Exercice 4.6 : Ajouter un commentaire


- **Consigne** : Créer une classe `ReviewTest` et un test `testAddReview()`

Ce que doit faire le test :
- Se connecter avec `jacklynhyde` et ouvrir la fiche de "Portal 2"
- Cliquer sur le "+" à côté de "Commentaires" et attendre que le formulaire soit visible
- Remplir la description et la note (15.5), puis valider
- Vérifier le message "Votre commentaire a bien été enregistré, il est actuellement en attente de modération !"


#### Exercice 4.7 : Le message disparaît


Les messages de confirmation disparaissent tout seuls au bout de 8 secondes.

- **Consigne** : Créer un test `testFlashMessageDisappears()` dans `ReviewTest`

Ce que doit faire le test :
- Ajouter un commentaire comme dans l'exercice précédent
- Vérifier que le message est visible, puis attendre qu'il disparaisse


#### Exercice 4.8 : Note invalide


- **Consigne** : Créer un test `testAddReviewWithInvalidRating()` dans `ReviewTest`

Ce que doit faire le test :
- Envoyer un commentaire avec la note 25
- Vérifier que le formulaire est toujours ouvert et qu'il affiche "La note doit être au maximum de 20"


#### Exercice 4.9 : Lire un commentaire en entier


Sur les cartes de commentaire, seul un extrait est affiché. Un clic sur l'extrait affiche le texte complet.

- **Consigne** : Créer un test `testReadFullReview()` dans `ReviewTest`

Ce que doit faire le test :
- Se connecter et ouvrir la fiche d'un jeu
- Sur le premier commentaire, vérifier que le texte complet n'est pas affiché, et noter ce que renvoie son `getText()`
- Cliquer sur l'extrait, attendre que le texte complet soit visible
- Vérifier que le texte complet est plus long que l'extrait


###  Partie 5 : Erreurs et debug


#### Exercice 5.1 : Lire une erreur


- **Consigne** : Dans `SearchTest`, modifiez volontairement les tests pour provoquer chacune de ces exceptions, une par une :
  - `NoSuchElementException`
  - `TimeoutException`
  - `StaleElementReferenceException`

Pour chacune, repérez dans la trace : le type, le détail, et la première ligne de **votre** code. Notez dans le fichier de l'exercice 2.2 comment vous l'avez provoquée, puis remettez les tests en état.


#### Exercice 5.2 : Un onglet de plus


Les liens du footer s'ouvrent dans un nouvel onglet.

- **Consigne** : Créer un test `testMostReviewedGameOpensInNewTab()` dans `FooterTest`

Ce que doit faire le test :
- Se connecter et cliquer sur le premier jeu de la liste "Les jeux les plus commentés"
- Basculer sur le nouvel onglet et vérifier que l'URL contient `/jeu/`
- Vérifier que le titre de l'onglet est le nom du jeu cliqué
- Fermer l'onglet et revenir sur l'onglet d'origine


#### Exercice 5.3 : Filtrer par genre depuis le footer


- **Consigne** : Créer un test `testTopGenreLink()` dans `FooterTest`

Ce que doit faire le test :
- Se connecter et cliquer sur le premier genre de la liste "Les genres les plus représentés"
- Basculer sur le nouvel onglet et vérifier que le titre `h1` contient le nom du genre
- Vérifier que toutes les cartes affichées sont de ce genre


#### Exercice 5.4 : Debug pas à pas


- **Consigne** : Placez un point d'arrêt dans `testAddReview()`, lancez le test en mode Debug et profitez-en pour inspecter la page dans le navigateur piloté par Selenium


###  Partie 6 : Pour aller plus loin


#### Exercice 6.1 : Liste des jeux


- **Consigne** : Créer une classe `GameListTest` et un test `testGamesFirstPage()`

Ce que doit faire le test :
- Ouvrir `/jeu`
- Vérifier que 6 jeux sont affichés et que le texte de pagination est "page 1 sur 4"
- Vérifier que le premier jeu est le plus récent : "Counter Strike 2"


#### Exercice 6.2 : Pagination


- **Consigne** : Créer un test `testGamesPagination()` dans `GameListTest`

Ce que doit faire le test :
- Cliquer sur la page suivante et vérifier "page 2 sur 4"
- Aller sur la dernière page, vérifier "page 4 sur 4" et qu'il ne reste que 3 jeux
- Vérifier que les liens "suivant" et "dernière page" n'existent plus


#### Exercice 6.3 : Tri


- **Consigne** : Créer un test `testSortGamesByName()` dans `GameListTest`

Ce que doit faire le test :
- Trier les jeux par nom, ordre croissant
- Vérifier que le premier jeu est "Anno 1800"
- Vérifier que les 6 noms affichés sont bien dans l'ordre alphabétique
- Cliquer sur l'icône de réinitialisation des filtres et vérifier qu'on retrouve "Counter Strike 2" en premier


#### Exercice 6.4 : Fiche d'un jeu


- **Consigne** : Créer une classe `GameTest` et un test `testGameDetails()`

Ce que doit faire le test :
- Ouvrir la fiche de "The witcher III" depuis la liste des jeux (pas avec `driver.get()`)
- Vérifier l'éditeur ("CD Projekt Red"), le genre ("RPG") et la date de sortie ("18/01/2017")
- Vérifier qu'au moins une plateforme est listée


#### Exercice 6.5 : Profil d'un joueur


- **Consigne** : Créer un test `testGamerProfile()` dans `GameTest`

Ce que doit faire le test :
- Se connecter avec `jacklynhyde` et cliquer sur son pseudo en haut à droite
- Vérifier que le `h1` est "jacklynhyde" et que l'âge est affiché
- Vérifier que tous les commentaires affichés sont rédigés par "jacklynhyde"


#### Exercice 6.6 : Accepter un commentaire


- **Consigne** : Créer un test `testAcceptReview()` dans `ModerationTest`

Ce que doit faire le test :
- Se connecter avec `admin` et afficher les commentaires "À modérer"
- Accepter le premier commentaire
- Vérifier le message "Le commentaire a bien été modéré !"


#### Exercice 6.7 : Ce que voit chaque rôle


- **Consigne** : Créer un test `testGamerCannotModerate()` dans `ModerationTest`

Ce que doit faire le test :
- Se connecter avec `jacklynhyde`
- Vérifier que la liste déroulante de modération et le lien d'export Excel n'existent pas sur la page d'accueil
- Ouvrir `/jeu/nouveau` et vérifier que l'accès est refusé
