package retro_ritmo;

import java.util.ArrayList;
import java.util.List;

public class Tablero {
    private Jugador ElMejor;
    private Jugador ElPeor;
    private List<Jugador> jugadores;

    public Tablero() {
        jugadores = new ArrayList<>();
    }

    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
        if (ElMejor == null || jugador.getPuntuaje() > ElMejor.getPuntuaje()) {
            ElMejor = jugador;
        }
        if(jugadores.size() > 5){
            ElPeor = null;
            for(int i = 0; i < jugadores.size() ;i++){
                if (ElPeor == null || jugador.getPuntuaje() < ElPeor.getPuntuaje()) {
                    ElPeor = jugador;
                }
            }
            jugadores.remove(ElPeor);
        }
    }

    public Jugador getElMejor() { return ElMejor; }
    public List<Jugador> getJugadores() { return jugadores;}
}
