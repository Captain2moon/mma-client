# Mma.Admin

## Description

`Mma.Admin` est une application console pour administrer les occupations de salles de réunion. Elle permet, entre autres choses, de réserver des créneaux et de chercher des disponibilités.

L'application est à déployer sur les postes des membres du personnel responsables d'administrer les salles de réunion.

## Développer le projet

### Prérequis

Vous devez avoir le JDK 21 installé sur votre machine. Pour récupérer le projet, il est préférable d'avoir un client `git` installé. Enfin, nous vous recommandons d'utiliser un EDI comme IntelliJ ou Eclipse.

> **NOTE**
> 
> calendar.ics, room.csv, user.csv pour utiliser l'application avec les fichiers (app/src/main/resources)
> 
> mma.ics pour l'importation (app/src/main/resources)
### Construction


```bash
# Clonez le dépôt
> git clone https://git.helmo.be/students/info/q230182/mma.admin.git

> ./gradlew run --args="-db=q230182:192.168.132.200:13306;user=q230182;pwd=0182" //BD

> ./gradlew run --args="-d 'src/main/resources/'" //Fichier

```

## Utilisation

pour lancer l'application vous avez besoin de deux argument 

-db pour lancé avec la bd

-d pour lancé avec les fichier

pour l'import vous pouvez utiliser le fichier fournit ou le faire avec votre propre fichier (attention veuillez avoir un fichier avec une seul salle)

1) Lancé l'application
2) choisissez 6 pour l'import
3) noté :
   - votre_chemin_absolue\mma.admin\app\src\main\resources\mma.ics (window) par exemple C:\User\votre_nom\mma.admin\app\src\main\resources\mma.ics
   - /votre_chemin_absolu/mma.admin/app/src/main/resources/mma.ics (linux) par exemple /home/monuser/mma.admin/app/src/main/resources/mma.ics