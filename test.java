

      static int borderhight = 600;
    static int borderwidth = 800;
    static int hight = 100;
    static int width = 100;
    static int rectX = 300;
    static int rectY = 100;

    public static void main(String[] args) {
        // 1. SETUP (passiert nur einmal am Anfang)
        Draw.init(borderwidth, borderhight);
        Draw.enableDoubleBuffering(true);

        while (true) {
            levelLaden(1);
            Draw.syncToFrameRate();
            Draw.clearScreen();
        }
    }

    static void levelLaden(int level) {
        Draw.setColor(200, 0, 0);
        Draw.filledRect(rectX, rectY, width, hight);

    }
