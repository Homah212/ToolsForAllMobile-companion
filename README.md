# ToolsForAllMobile — app compagnon « position fictive » (Android)
# ToolsForAllMobile — companion "mock location" app (Android)

**FR —** Petite application Android **open-source et gratuite**, compagnon de
**ToolsForAllMobile** (Mac / PC). Elle reçoit par câble USB (adb) les coordonnées
envoyées depuis l'ordinateur et les applique au téléphone comme **position fictive**.
Elle est **obligatoire** pour changer la position GPS d'un téléphone Android avec
ToolsForAllMobile — l'application de bureau ne peut pas déplacer un Android sans elle.

**EN —** A small **free and open-source** Android app, companion of
**ToolsForAllMobile** (Mac / PC). It receives coordinates sent from the computer over
USB (adb) and applies them to the phone as a **mock location**. It is **required** to
change an Android phone's GPS position with ToolsForAllMobile.

---

## Installation (FR)
1. Installez le fichier **`ToolsForAllMobile-companion.apk`** sur le téléphone.
2. Activez les **options développeur** (Réglages › À propos › toucher 7× « Numéro de build »).
3. Options développeur › **Débogage USB** : activé.
4. Options développeur › **Application de position fictive** › choisissez **ToolsForAllMobile**.
5. Branchez le téléphone au PC/Mac, lancez ToolsForAllMobile, choisissez un lieu, téléportez.

## Install (EN)
1. Install **`ToolsForAllMobile-companion.apk`** on the phone.
2. Enable **Developer options** (Settings › About › tap "Build number" 7×).
3. Developer options › **USB debugging**: on.
4. Developer options › **Select mock location app** › choose **ToolsForAllMobile**.
5. Plug the phone into the PC/Mac, open ToolsForAllMobile, pick a place, teleport.

---

## Comment ça marche / How it works
L'app de bureau envoie / the desktop app sends:

```
adb shell appops set com.otman.toolsforallmobile.mock android:mock_location allow
adb shell am broadcast -a com.otman.toolsforallmobile.mock.SET \
    -n com.otman.toolsforallmobile.mock/.SetReceiver \
    --es lat "48.8584" --es lon "2.2945"
```

`SetReceiver` enregistre un *test provider* GPS et applique la position.
Retour à la vraie position / back to real GPS: `adb shell am force-stop com.otman.toolsforallmobile.mock`.

## Compiler / Build
Projet Android Studio standard (Java). Ouvrez le dossier dans Android Studio et
lancez *Build › Build APK*, ou en ligne de commande : `./gradlew assembleDebug`.

## Licence / License
MIT — © 2026 HomaH212.

## Soutenir mon travail

Je suis développeur indépendant. Derrière chaque application, il y a des nuits de travail, des essais ratés, et l'envie de faire des outils simples et utiles.

Si l'un d'eux vous a rendu service, vous pouvez m'aider à continuer. Chaque don, même petit, m'aide à entretenir mes logiciels et à en créer de nouveaux.

Rien n'est obligatoire. Utiliser mes applications ou en parler autour de vous, c'est déjà un vrai soutien.

Merci du fond du cœur.  
**HomaH212**

USDT (réseau TRC20) ou TRX :

```
TVg2iudXL1F5Zij4o15eN6CY9GixWNC8TM
```

Uniquement sur le réseau Tron : un envoi sur un autre réseau serait perdu. Un don ne donne pas de clé de licence.
