# Application Spring Boot - Salaire aide ménagère (Suisse)

Cette application permet de :

- saisir les jours de travail d'une aide ménagère,
- calculer une fiche de paie mensuelle,
- générer un récapitulatif annuel type certificat de salaire.

## Fonctionnalités

- Saisie d'une date, des heures travaillées et des frais de transport.
- Calcul mensuel :
  - salaire brut,
  - indemnité vacances (8.33%),
  - assurance accident employeur (1.2%),
  - net à payer.
- Récapitulatif annuel consolidé (totaux).

## Lancer en local

```bash
mvn spring-boot:run
```

Puis ouvrir :

- http://localhost:8080

## Remarque importante (Suisse)

Le certificat de salaire officiel suisse dépend de nombreux paramètres (canton, AVS/AI/APG, AC, LPP, IJM, allocations, barèmes, situation personnelle, etc.).

Ce projet fournit une base fonctionnelle et pédagogique. Pour une utilisation légale/production, il faut intégrer les règles complètes et valider avec une fiduciaire ou un spécialiste RH suisse.
