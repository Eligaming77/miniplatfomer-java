

      public class test_lauf {

        public static void main(String[] args) {
            // 1. Fenster initialisieren
            int fensterBreite = 800;
            int fensterHoehe = 600;
            Draw.init(fensterBreite, fensterHoehe, "Test Lauf-Animation");
            Draw.enableDoubleBuffering(true);

            // 2. Lauf-Bilder einmalig in ein Array laden
            int[][][] laufBilder = {
                Draw.loadImage("lauf_export/lauf_1.png"),
                Draw.loadImage("lauf_export/lauf_2.png"),
                Draw.loadImage("lauf_export/lauf_3.png"),
                Draw.loadImage("lauf_export/lauf_4.png")
            };

            int bildIndex = 0;      // aktuelles Bild im Array (0 bis 3)
            int frameZaehler = 0;   // zählt die Frames bis zum nächsten Bildwechsel
            int framesProBild = 8;  // Geschwindigkeit der Animation (kleiner = schneller)

            // Position in der Mitte des Fensters
            int x = (fensterBreite - laufBilder[0][0].length) / 2;
            int y = (fensterHoehe - laufBilder[0].length) / 2;

            // 3. Animations-Schleife
            while (true) {
                Draw.clearScreen();

                // Aktuelles Bild aus dem Array zeichnen
                Draw.blendImage(x, y, laufBilder[bildIndex], false);

                // Nach jeweils 'framesProBild' Frames zum nächsten Bild wechseln
                frameZaehler++;
                if (frameZaehler >= framesProBild) {
                    frameZaehler = 0;
                    bildIndex = (bildIndex + 1) % laufBilder.length;
                }

                Draw.syncToFrameRate();
            }
        }
    }

    public static void spielerBewegen() {

    }
