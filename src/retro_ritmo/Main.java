package retro_ritmo;

public class Main {
    public static void main(String[] args) {
        new Thread(new GameLoop(new Juego(1024,768))).start();
    }
}
