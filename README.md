# Application Hello CORBA

## Prerequis

Le projet utilise CORBA et doit etre compile avec JDK 8. Dans PowerShell, definir le chemin du JDK :

```powershell
$JAVA8 = "C:\Program Files\Java\jdk1.8.0_202\bin"
```

Java 9 et les versions suivantes ne contiennent plus CORBA.

## 1. Generer les classes CORBA

Executer ces commandes depuis la racine du projet :

```powershell
& "$JAVA8\idlj.exe" -fall hello.idl
```

Le fichier `hello.idl` genere le package `HelloApp` et ses classes dans le repertoire `HelloApp`.

## 2. Compiler le serveur et le client

```powershell
& "$JAVA8\javac.exe" (Get-ChildItem .\HelloApp\*.java).FullName
```

## 3. Connexion locale client-serveur

Ouvrir trois terminaux PowerShell dans la racine du projet.

### Terminal 1 : service de noms

```powershell
& "$JAVA8\tnameserv.exe" -ORBInitialPort 1050
```

Garder ce terminal ouvert.

### Terminal 2 : serveur Hello

```powershell
& "$JAVA8\java.exe" HelloApp.Server -ORBInitialHost localhost -ORBInitialPort 1050
```

Le serveur doit afficher qu'il est pret et attendre les clients.

### Terminal 3 : client Hello

```powershell
& "$JAVA8\java.exe" HelloApp.Client -ORBInitialHost localhost -ORBInitialPort 1050
```

Resultat attendu :

```text
Hello world !!
```

## 4. Connexion depuis une autre machine

Les deux machines doivent etre connectees au meme reseau. Sur la machine serveur, trouver l'adresse IPv4 avec :

```powershell
ipconfig
```

Dans les commandes suivantes, remplacer `192.168.1.20` par l'adresse IPv4 de la machine serveur.

### Sur la machine serveur

Demarrer le service de noms :

```powershell
& "$JAVA8\tnameserv.exe" -ORBInitialPort 1050
```

Puis, dans un autre terminal, demarrer le serveur :

```powershell
& "$JAVA8\java.exe" HelloApp.Server -ORBInitialHost 192.168.1.20 -ORBInitialPort 1050
```

### Sur la machine cliente

Copier le projet compile ou au minimum le repertoire `HelloApp` contenant les fichiers `.class`, puis executer :

```powershell
& "$JAVA8\java.exe" HelloApp.Client -ORBInitialHost 192.168.1.20 -ORBInitialPort 1050
```

Le client doit afficher :

```text
Hello world !!
```

## Pare-feu Windows

Autoriser Java sur le reseau prive et ouvrir le port TCP `1050` sur la machine serveur. Pour un reseau filtre, l'ORB peut aussi utiliser un port supplementaire pour l'objet distant ; autoriser alors Java ou le port ORB configure dans le pare-feu.
