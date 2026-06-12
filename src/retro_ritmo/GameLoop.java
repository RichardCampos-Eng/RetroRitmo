package retro_ritmo;

//El game loop es el bucle principal que hace posible todo, actualiza el estado del juego
public class GameLoop implements Runnable {
    private Juego juego;
    private boolean running;
    private final double updateRate = 1.0d/60.0d;

    private long nextStatTime;
    private int fps, ups;

    public GameLoop(Juego juego) { //constructor de juego
        this.juego = juego;
    }

    @Override
    public void run() {
        running = true;
        double cont = 0; //contador del tiempo que toma en actualizarse
        long currentTime, lastUpdate = System.currentTimeMillis(); //ver el tiempo actual y ultima act.
        nextStatTime = System.currentTimeMillis() + 1000;

        while(running) {
            currentTime = System.currentTimeMillis();
            double lastRenderTimeSeconds = (currentTime - lastUpdate) / 1000d;
            cont += lastRenderTimeSeconds;
            lastUpdate = currentTime;

            while(cont > updateRate) {
                update();
                cont -= updateRate;
            }
            render();
            printStats();
        }
    }

    private void printStats() {
        if(System.currentTimeMillis() > nextStatTime) {
            System.out.println(String.format("FPS: %d, UPS: %d", fps, ups));
            fps = 0;
            ups = 0;
            nextStatTime = System.currentTimeMillis() + 1000;
        }
    }
    private void update() {
        juego.update();
        ups++;
    }

    private void render() {
        juego.render();
        fps++;
    }
}
