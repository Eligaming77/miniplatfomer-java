

      public static void main(String[] args) {
        // 1. SETUP (passiert nur einmal am Anfang)
        Draw.init(800, 600);
        Draw.enableDoubleBuffering(true);// Bilder EINMALIG laden (niemals in der while-Schleife!)

        int[][] spielerBild = Draw.loadImage("spieler.png");
        int[][] echoBild = Draw.loadImage("echo.png");

        levelLaden(
                1); // Startpositionen und Wände setzen

        // 2. GAME LOOP (läuft in jedem Frame einmal durch)
        while (true) {
            // --- A: LOGIK & EINGABEN ---
            eingabenVerarbeiten();   // nutzt Draw.isKeyDown(...)
            spielerBewegen();        // Schwerkraft + Kollision mit Wänden
            torPruefen();            // Aufnahme starten?
            echoVerwalten();         // Position speichern oder Echo abspielen
            druckplattenPruefen();   // Steht Spieler oder Echo drauf?
            zielPruefen();           // Level geschafft?

            // --- B: ZEICHNEN ---
            Draw.clearScreen();      // Altes Bild wegwischen

            levelZeichnen();         // Wände, Tor, Platten, Türen (Draw.filledRect / blendImage)
            if (zustand == ABSPIELEN) {
                Draw.blendImage(echoX, echoY, echoBild, echoSchautLinks);
            }
            Draw.blendImage(spielerX, spielerY, spielerBild, spielerSchautLinks);
            hudZeichnen();           // z.B. Aufnahme-Timer mit Draw.text(...)

            // --- C: TAKT HALTEN ---
            Draw.syncToFrameRate();  // Zeigt das fertige Bild an und wartet kurz
        }
    }

    public static void spielerbewegen() {
        // Schwerkraft anwenden
        if (!aufBoden) {
            spielerY += fallGeschwindigkeit;
            fallGeschwindigkeit += 1; // Beschleunigung durch Schwerkraft
        } else {
            fallGeschwindigkeit = 0; // Reset der Fallgeschwindigkeit, wenn auf Boden
        }

        // Kollision mit Wänden prüfen
        if (kollisionMitWand(spielerX, spielerY)) {
            // Spieler zurücksetzen oder anpassen, um Kollision zu vermeiden
            spielerY -= fallGeschwindigkeit; // Beispiel: Spieler nach oben bewegen
            aufBoden = true; // Spieler steht auf dem Boden
        } else {
            aufBoden = false; // Spieler ist in der Luft
        }

    }

    public static void eingabenVerarbeiten() {
        // Beispielhafte Eingaben-Verarbeitung
        if (Draw.isKeyDown(Draw.KEY_LEFT)) {
            spielerX -= 5; // Spieler nach links bewegen
            spielerSchautLinks = true;
        }
        if (Draw.isKeyDown(Draw.KEY_RIGHT)) {
            spielerX += 5; // Spieler nach rechts bewegen
            spielerSchautLinks = false;
        }
        if (Draw.isKeyDown(Draw.KEY_UP) && aufBoden) {
            fallGeschwindigkeit = -15; // Spieler springt
            aufBoden = false;
        }
    
}
