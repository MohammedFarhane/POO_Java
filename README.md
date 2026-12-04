# Labos POO Java

Exercices de programmation orientée objet en Java.

## Labos

- [Labo 01](labo01/README.md)
- [Labo 02](labo02/README.md)
- [Labo 03](labo03/README.md)
- [Labo 04](labo04/README.md)
- [Labo 05](labo05/README.md)
- [Labo 06](labo06/README.md)
- [Labo 07](labo07/README.md)
- [Labo 08](labo08/README.md)
- [Labo 09](labo09/README.md)
- [Labo 10](labo10/README.md)

## Compiler et lancer un labo

Depuis le dossier du labo (ex. `labo01`), dans PowerShell :

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out be.mohammed.labo01.Main
```
