# Historique des versions de Zynora

Le numéro de version affiché dans l'appli est `0.1.N`, où `N` est le
numéro du build GitHub Actions qui a produit l'APK. Les builds des pull
requests et les builds en échec ne donnent pas de version publiée, d'où les
numéros qui sautent.

Depuis la 0.1.37, chaque version a aussi sa page dans les
[Releases GitHub](https://github.com/misterwhite44/iptv_smart/releases)
(tag `v0.1.N`), créée automatiquement à chaque mise à jour de `main` avec
l'APK et la liste des changements. Les versions plus anciennes ne sont
décrites qu'ici.

Pour une modification de l'appli, ajouter ses lignes sous un titre
`## Prochaine version` en haut de la liste : au build de `main`, ce titre est
remplacé tout seul par le numéro de la version et sa date.

Le lien de téléchargement habituel ne change pas :
https://github.com/misterwhite44/iptv_smart/releases/download/latest/Zynora.apk

## 0.1.79 — 01/01/2027
- Profil > Langue : l'appli peut s'afficher en anglais, français, espagnol ou
  portugais. Le choix est gardé au redémarrage. Tant que rien n'est choisi,
  l'appli suit la langue du téléphone (anglais si elle n'est pas proposée).
  Les noms de chaînes, films et séries restent ceux du fournisseur.

## 0.1.78 — 11/11/2026
- « En cours » et l'historique du Profil : un appui long ouvre la fiche du
  film ou de la série (pour choisir un autre épisode, par exemple). Le tap
  reprend toujours la lecture.
- « En cours » : une petite croix sur la carte retire la lecture (avant,
  c'était l'appui long).

## 0.1.75 — 08/11/2026
- Séries : les doublons restants disparaissent aussi quand le serveur donne
  deux numéros différents au même épisode (même « S01E01 » dans le titre,
  même titre ou même résumé), comme sur Malcolm.

## 0.1.72 — 07/11/2026
- Démo cachée (codes « demo ») : les films et leurs images s'affichent et se
  lisent de nouveau (l'ancien serveur de vidéos de Google répondait 403).
- Politique de confidentialité : mention d'OpenSubtitles, qui reçoit le titre
  du film pour trouver les sous-titres français.

## 0.1.70 — 02/11/2026
- Chromecast : les chaînes en direct se lancent enfin sur la télé. Le
  téléphone relaie le flux sur le Wi-Fi (la Chromecast refusait le flux HLS
  du fournisseur, faute d'en-têtes CORS). Une notification « Direct diffusé
  sur la TV » reste affichée pendant la diffusion pour que le relais
  continue écran éteint ; elle disparaît toute seule à l'arrêt.

## 0.1.68 — 29/10/2026
- Séries : les épisodes que le serveur envoie en double ne s'affichent
  plus qu'une fois dans la liste (un seul épisode par numéro et par saison).

## 0.1.64 — 28/10/2026
- Sous-titres français automatiques sur les films et séries en VO : quand
  le fichier contient une piste de sous-titres en français et que le son
  n'est pas en français, elle s'active toute seule. Rien ne change en VF.
- Nouveau bouton « CC » dans le lecteur pour choisir ou couper les
  sous-titres du fichier. Un choix fait à la main n'est plus modifié
  jusqu'à la fermeture du lecteur.
- Profil > Lecture : interrupteur pour désactiver les sous-titres français
  automatiques.

## 0.1.62 — 28/10/2026
- Chromecast : nouvelle télécommande façon Disney+ sur le téléphone, en
  portrait. Grande image, titre, « Lecture sur <ta télé> », barre de
  lecture avec temps écoulé et restant, gros bouton lecture/pause, ±10
  secondes, épisode ou chaîne précédent/suivant, volume de la télé et bouton
  « Arrêter la diffusion » (la lecture revient alors sur le téléphone).
- Mini-lecteur Chromecast en bas de l'appli : quand tu quittes la
  télécommande, la télé continue et tu gardes lecture/pause ; un appui
  rouvre la télécommande sans relancer le flux.

## 0.1.58 — 27/10/2026
- Démo cachée pour les vérificateurs du Play Store : en saisissant « demo »
  comme serveur, identifiant et mot de passe, l'appli ouvre le catalogue de
  démonstration. Aucun bouton visible, rien ne change pour les autres.

## 0.1.57 — 27/10/2026
- Nouvel APK à part « Zynora IPTV Démo » (release `demo` sur GitHub) : il
  s'installe à côté de l'appli normale et ouvre un petit catalogue de vidéos
  libres de droits (films Blender, flux de test) pour montrer l'appli sans
  abonnement IPTV. L'appli normale ne change pas.

## 0.1.53 — 27/10/2026
- Achats Premium : passage à la version 8 de Google Play Billing, exigée par
  le Play Store.

## 0.1.47 — 26/10/2026
- Ton compte Zynora garde maintenant ton historique, tes reprises « En
  cours » et ton service IPTV (adresse, identifiant, mot de passe) en plus de
  ta liste : après une déconnexion, une réinstallation ou sur un autre
  téléphone, tout revient dès que tu te reconnectes, sans ressaisir ton
  service. Une case sur l'écran du fournisseur permet de ne pas garder le
  service sur le compte. Les positions de lecture partent au plus une fois par
  minute pendant la lecture, et tout de suite quand tu quittes le lecteur.
- « Changer de fournisseur » efface aussi l'ancien service et son historique
  du compte. Politique de confidentialité mise à jour en conséquence.

## 0.1.43 — 26/10/2026
- Nouveau logo Zynora : le Z violet lumineux remplace l'ancienne télé, sur
  l'icône de l'appli (toutes les formes d'icônes Android), l'écran de
  démarrage, les écrans de connexion et en haut de l'accueil.
- Icône 512 px pour la fiche Play Store dans `play-store/icone-512.png`.

## 0.1.41 — 26/10/2026
- « En cours » ne montre plus que les films et les séries : les chaînes en
  direct restent dans « Chaînes récentes ».
- Zapper entre beaucoup de chaînes ne fait plus disparaître de l'historique
  les films et épisodes en cours.

## 0.1.39 — 26/10/2026
- Accueil : nouvelle rangée « En cours » juste sous l'affiche, avec les films
  et épisodes entamés (barre de progression, temps restant) et les chaînes
  regardées dans les dernières 24 h (badge DIRECT). Elle apparaît aussi,
  filtrée, dans les onglets Films, Séries et Direct.
- Un épisode en cours reprend directement à la bonne minute, sans repasser
  par la fiche de la série ; les épisodes suivants s'enchaînent.
- Appui long sur une carte « En cours » pour la retirer.
- La position est aussi gardée pour les films dont le serveur n'annonce pas
  la durée.

## 0.1.35 — 25/10/2026
- Corrige l'erreur 429 (« trop de requêtes ») au lancement : les requêtes vers
  le serveur Xtream partent deux par deux, celles refusées (429/503) sont
  réessayées après une pause, et l'abonnement n'est vérifié qu'à l'ouverture
  du Profil.

## 0.1.34 — 25/10/2026
- Le nom affiché sous l'icône devient « Zynora IPTV ».

## 0.1.32 — 25/10/2026
- Identifiant définitif de l'appli : `com.zynora.app`, avec sa configuration
  Firebase. ⚠️ Cette version s'installe à côté de l'ancienne appli au lieu de
  la remplacer.
- Textes de la fiche Play Store (dossier `play-store/`).

## 0.1.30 — 25/10/2026
- Profil : détail de l'abonnement Premium (formule mensuelle ou à vie,
  renouvellement ou résiliation, date d'achat) et bouton « Gérer mon
  abonnement » vers Google Play.

## 0.1.28 — 25/10/2026
- Premium : abonnement à 4 €/mois et achat à vie à 30 € via Google Play,
  restauration des achats, accès VIP posé à la main dans Firebase.
- Chromecast réservé à Premium ; en gratuit, le bouton ouvre l'offre.
- Profil : statut Premium et bouton « Passer à Premium ».

## 0.1.26 — 25/10/2026
- Pages légales : nom du responsable et email de contact.

## 0.1.24 — 25/10/2026
- Politique de confidentialité et page de suppression de compte (GitHub
  Pages), liées depuis l'écran de compte et le Profil.

## 0.1.22 — 25/10/2026
- Comptes Zynora : connexion par email/mot de passe ou Google, création de
  compte, mot de passe oublié.
- Favoris sauvegardés sur le compte et restaurés à la connexion.
- Profil : déconnexion, suppression du compte et de ses données,
  « Changer de fournisseur » séparé.

## 0.1.18 — 25/10/2026
- Préparation au Play Store : Canal+ / Eurosport FR retirés des favoris par
  défaut (les favoris existants restent, et passent en tête du Direct).
- Avertissement au premier lancement : Zynora ne fournit aucun contenu.
- Build AAB signé pour le Play Store ; cible Android 16 (API 36).

## 0.1.15 — 24/10/2026
- Cast : les chaînes sont envoyées à la Chromecast comme du direct (HLS en
  MPEG-TS) pour qu'elle démarre la lecture ; message si la télé ne démarre
  rien au bout de 25 s.

## 0.1.12 — 24/10/2026
- Cast : corrige le plantage de la fenêtre de choix de la Chromecast.

## 0.1.11 — 24/10/2026
- Cast : le téléphone coupe son flux avant de caster et la Chromecast reçoit
  un seul élément à la fois, pour éviter l'erreur 429 avec les abonnements
  limités à une connexion ; la lecture réessaie si le serveur n'a pas encore
  libéré la connexion.

## 0.1.10 — 24/10/2026
- Nouvel accueil : grande affiche plein écran, sections Pour toi / Films /
  Séries / Direct, menu à gauche sur écran large et barre du bas sur
  téléphone.
- Canal+ FR et Eurosport FR ajoutés aux favoris et en tête du Direct.

## 0.1.9 — 24/10/2026
- Recherche fluide : elle tourne en arrière-plan au lieu de bloquer l'appli
  avec les gros catalogues.
- Nouvelle page Profil.

## 0.1.8 — 24/10/2026
- L'appli devient Zynora, avec un thème violet.
- Corrige la fermeture de l'appli après la connexion : les gros catalogues
  sont lus en flux au lieu d'être chargés entiers en mémoire.
- Rapport de plantage affiché au lancement suivant en cas de problème.

## 0.1.6 — 24/10/2026
- README : fonctions et limites connues.

## 0.1.5 — 24/10/2026
- Cast vers Chromecast depuis le lecteur et l'accueil.

## 0.1.4 — 24/10/2026
- Lecteur vidéo, historique « Reprendre la lecture » et favoris.

## 0.1.3 — 24/10/2026
- Catalogue : accueil, onglets Direct / Films / Séries, fiches et recherche.

## 0.1.1 — 24/10/2026
- Première version : connexion à un compte Xtream Codes (URL, identifiant,
  mot de passe).
