# Projet : Système de Vélos en Libre Service (VLS)

**Auteurs :** INTILE Florentin & COINON Noa  
**Formation :** Licence 3 Informatique (S5) — Université de Lille  
**UE :** Conception Orientée Objet (COO)  
**Année :** 2025–2026

---

## Présentation du Projet
Ce projet consiste en la conception et la simulation d'un système de location de vélos en libre service (type V'Lille ou Vélib). L'objectif est de modéliser un environnement urbain dynamique capable de gérer une flotte de véhicules, des stations à capacité limitée et une maintenance automatisée.

### Fonctionnalités clés :
* **Gestion des Stations :** Capacité variable (10 à 20), gestion des emplacements libres/occupés.
* **Diversité de la Flotte :** Vélos classiques, électriques, pliants, et accessoires (paniers, porte-bagages).
* **Centre de Contrôle :** Supervision en temps réel, notifications de dépôt/retrait et algorithmes de redistribution (Round Robin, Aléatoire).
* **Système de Tarification :** Coût variable selon le type de vélo et les accessoires utilisés.
* **Simulation de Vie :** Gestion de l'usure (vélos hors-service), réparations par un technicien et gestion du vol.

---

## Choix de Conception
Pour garantir l'extensibilité demandée (ajout de trottinettes, nouveaux métiers, etc.), nous avons implémenté les patrons de conception suivants :

* **Decorator Pattern :** Pour ajouter des accessoires (panier, porte-bagages) aux vélos sans multiplier les sous-classes.
* **Strategy Pattern :** Pour permettre au centre de contrôle de changer d'algorithme de redistribution dynamiquement.
* **Observer Pattern :** Les stations notifient le centre de contrôle à chaque mouvement de vélo.
* **State Pattern :** Pour gérer les différents états d'un vélo (Disponible, En réparation, Hors-service, Volé).



---

## Utilisation (HowTo)

Le projet utilise un `Makefile` pour simplifier la gestion des cycles de compilation et d'exécution.

| Commande | Description |
| :--- | :--- |
| `make compile` | Compile les sources Java vers le dossier `classes`. |
| `make test` | Compile et exécute la suite de tests unitaires (JUnit). |
| `make run` | Lance la simulation du système (tours de temps). |
| `make clean` | Supprime les fichiers compilés du répertoire `classes`. |

---

## Détails de la Simulation
La simulation fonctionne par intervalles de temps définis :
1. **Événements Aléatoires :** À chaque tour, un nombre aléatoire d'utilisateurs retirent ou déposent des vélos.
2. **Maintenance :** Après un nombre de locations défini, le vélo passe en état "Hors-service" et nécessite l'intervention d'un réparateur.
3. **Sécurité :** Un vélo immobile et seul dans une station pendant plus de deux intervalles risque d'être marqué comme "Volé".
4. **Redistribution :** Si une station est en déséquilibre (pleine ou vide trop longtemps), le centre de contrôle intervient.

---

## Tests
Une suite de tests unitaires accompagne ce projet pour valider :
* La robustesse des dépôts/retraits en limite de capacité.
* Le calcul dynamique des prix selon les accessoires.
* La logique de redistribution du centre de contrôle.
* Le cycle de vie des vélos (usure et réparation).

---

*Ce projet a été réalisé dans le cadre de l'UE Conception Orientée Objet de l'Université de Lille.*
