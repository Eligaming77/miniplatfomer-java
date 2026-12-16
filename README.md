# miniplatfomer-java

Java-Miniplatformer (**Echo Run Game**).

**Repository-URL:**  
`https://github.com/Eligaming77/miniplatfomer-java.git`

---

## Git-Anleitung fürs Team

Diese Anleitung erklärt Schritt für Schritt, wie du das Projekt auf deinem Computer einrichtest und gemeinsam mit dem Team über Git & GitHub daran arbeitest.

### 1. Einmalige Einrichtung (nur beim allerersten Mal)

1. **Git installieren** (falls noch nicht vorhanden):
   - **macOS:** Im Terminal `git --version` eingeben (installiert bei Bedarf die Xcode Command Line Tools).
   - **Windows:** Git von [git-scm.com](https://git-scm.com/) herunterladen und installieren.
2. **Deinen Namen & deine E-Mail für Commits setzen** (im Terminal / Git Bash):
   ```bash
   git config --global user.name "Dein Name"
   git config --global user.email "deine-email@beispiel.de"
   git config --global pull.rebase false
   ```
3. **Zugriff auf das GitHub-Repository:**
   - Stelle sicher, dass du auf GitHub als **Collaborator** zum Repository eingeladen wurdest und die Einladung angenommen hast.
   - Beim ersten `git push` öffnet sich in der Regel ein Browser-Fenster zur Anmeldung bei GitHub (alternativ über die GitHub CLI mit `gh auth login`).

---

### 2. Projekt herunterladen (Initialisieren / Klonen)

> **Wichtig:** Wenn du das Projekt neu auf deinen Rechner holst, musst du **kein** `git init` ausführen. Benutze einfach `git clone` – das lädt alle Dateien herunter und richtet Git automatisch fertig ein.

1. Öffne das Terminal (macOS) bzw. Git Bash / VS Code Terminal (Windows).
2. Wechsle in den Ordner, in dem das Projekt gespeichert werden soll (z. B. `Documents`):
   ```bash
   cd ~/Documents
   ```
3. Klone das Repository:
   ```bash
   git clone https://github.com/Eligaming77/miniplatfomer-java.git
   ```
4. Wechsle in den neuen Projektordner:
   ```bash
   cd miniplatfomer-java
   ```

*(Nur falls du bereits einen eigenen lokalen Ordner ohne Git hast und ihn nachträglich verbinden willst:)*
```bash
git init
git remote add origin https://github.com/Eligaming77/miniplatfomer-java.git
git pull origin main --allow-unrelated-histories --no-rebase --no-edit
```
---
### ablauf
Klickt links in der Leiste auf das Source Control Symbol (die verzweigten Linien, oder Strg + Shift + G).

1. Vor dem Starten: Aktuellen Stand holen
Oben neben „Source Control“ auf die drei Punkte (...) klicken und Pull wählen. So habt ihr immer das, was die anderen zuletzt gebaut haben.

2. Nach dem Coden: Spielstand speichern
Oben ins Textfeld kurz schreiben, was ihr geändert habt (z. B. „Sprungphysik gefixt“), und auf den blauen Button Commit klicken. Falls VS Code fragt, ob alle Änderungen automatisch übernommen werden sollen, einfach mit Ja oder Immer bestätigen.

3. Hochladen
Der blaue Button ändert sich jetzt zu Sync Changes. Einmal draufklicken und fertig, euer Stand ist auf GitHub.
---

### 3. Täglicher Ablauf über das terminal: Pull → Arbeiten → Commit → Push

#### Schritt 1: Immer zuerst den neuesten Stand holen (`pull`)
Bevor du anfängst zu programmieren, hole dir die neuesten Änderungen der anderen:
```bash
git pull origin main
```

#### Schritt 2: Am Spiel arbeiten
Bearbeite den Code (z. B. `echospiel.java`), kompiliere und teste deine Änderungen wie gewohnt.

#### Schritt 3: Prüfen, was geändert wurde (`status` / `diff`)
```bash
git status
```
Optional kannst du dir genau anzeigen lassen, welche Zeilen geändert wurden:
```bash
git diff
```

#### Schritt 4: Änderungen für den Commit vormerken (`add`)
Alle geänderten und neuen Dateien hinzufügen:
```bash
git add .
```
*(Oder nur bestimmte Dateien, z. B. `git add echospiel.java`.)*

#### Schritt 5: Änderungen lokal speichern (`commit`)
```bash
git commit -m "Kurze Beschreibung, was du gemacht hast"
```
**Gute Beispiele:**
- `"Sprungphysik für den Spieler hinzugefügt"`
- `"Kollision mit Plattformen repariert"`
- `"Neues Spieler-Sprite eingefügt"`

#### Schritt 6: Auf GitHub hochladen (`push`)
```bash
git push origin main
```

---

### 4. Wichtige Team-Regeln

- **Immer erst `git pull`, bevor du loslegst** – so arbeitest du nie auf einem veralteten Stand.
- **Kurz absprechen**, wer gerade an welcher Datei arbeitet, damit es möglichst keine Konflikte gibt.
- **Kleine, funktionierende Schritte committen** – pushe möglichst keinen Code, der gar nicht mehr kompiliert.
- **Keine unnötigen Dateien pushen:** Kompilierte `.class`-Dateien, VS-Code-Einstellungen und `.DS_Store` werden durch `.gitignore` automatisch ignoriert.

---

### 5. Häufige Probleme & Lösungen

#### Problem: `Updates were rejected` / `fetch first` beim `git push`
**Grund:** Jemand aus dem Team hat in der Zwischenzeit etwas gepusht.  
**Lösung:** Erst die neuen Änderungen holen und dann erneut pushen:
```bash
git pull origin main
git push origin main
```

#### Problem: `Need to specify how to reconcile divergent branches`
**Lösung:** Einmalig die Standard-Methode setzen und erneut pullen:
```bash
git config --global pull.rebase false
git pull origin main
```

#### Problem: Merge-Konflikt (`CONFLICT`)
**Grund:** Zwei Personen haben dieselbe Stelle in derselben Datei unterschiedlich geändert.  
**Lösung:**
1. Öffne die betroffene Datei (z. B. in VS Code). Du siehst dort Markierungen wie:
   ```text
   <<<<<<< HEAD
   dein Code
   =======
   Code von jemand anderem
   >>>>>>> ...
   ```
2. Entscheide, welcher Code bleiben soll (oder kombiniere beides) und entferne die `<<<<<<<`, `=======`, `>>>>>>>`-Zeilen.
3. Speichere die Datei und schließe den Merge ab:
   ```bash
   git add .
   git commit -m "Merge-Konflikt gelöst"
   git push origin main
   ```

---

### 6. Kurzübersicht (Spickzettel)

```bash
# Einmalig Projekt herunterladen
git clone https://github.com/Eligaming77/miniplatfomer-java.git
cd miniplatfomer-java

# Vor dem Arbeiten: neuesten Stand holen
git pull origin main

# Nach dem Arbeiten: speichern & hochladen
git status
git add .
git commit -m "Beschreibung deiner Änderung"
git push origin main
```
