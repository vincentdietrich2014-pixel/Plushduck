# PlushDuck – Fabric für Minecraft Java 26.3

Eine kleine, pixelige Stoffente in Lavendelgrau mit gelbem Schnabel/Füßen und schwarzen Augen.

## Bedienung
- Starte eine Welt mit Cheats oder im Kreativmodus.
- Gib **`/duck`** ein: Die Ente sitzt auf deinem Kopf.
- Gib **`/duck`** erneut ein: Die Ente steigt ab.
- Die Ente wird oberhalb des Spielerkopfes positioniert; ein ausgerüsteter Helm bleibt darunter sichtbar.

## Bauen
Voraussetzungen: JDK 25 und Gradle 9.6 oder neuer.
Im Projektordner:
```bash
gradle build
```
Die fertige Mod-JAR liegt danach in `build/libs/`.

## Installieren
1. Fabric Loader für Minecraft 26.3 installieren.
2. Fabric API für 26.3 herunterladen.
3. Die gebaute `plushduck-1.0.0.jar` und die Fabric API in den `mods`-Ordner legen.
4. Minecraft mit dem Fabric-Profil starten.

## Hinweis zum Entwicklungsstand
Dies ist ein **Quellprojekt**, noch keine fertig kompilierte JAR. Die Minecraft-26.3-APIs ändern sich; bitte mit JDK 25 und der angegebenen Fabric-Toolchain bauen. Falls Gradle beim Kompilieren einen API-Namen beanstandet, muss dieser an die lokal aufgelösten 26.3-Mappings angepasst werden.
