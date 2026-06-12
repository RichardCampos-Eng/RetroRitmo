package retro_ritmo;

public class Jugador {
    private int puntuaje = 0;
    private int combo = 0;

    public Jugador(int puntuaje){
        this.puntuaje = 0;
    }

    public int getCombo(){return this.combo;}
    public void resetCombo(){this.combo = 0;}
    public void addCombo(){this.combo += 1;}
    public int getPuntuaje(){return this.puntuaje;}
    public void sumaBasica(){
        if(this.combo < 11){
            this.puntuaje += 50 * 1;
        }else if(this.combo < 21 && this.combo >= 11){
            this.puntuaje += 50 * 2;
        }else if(this.combo < 31 && this.combo >= 21){
            this.puntuaje += 50 * 3;
        }else if(this.combo >= 31 ){
            this.puntuaje += 50 * 4;
        }
    }
    //public void sumaPerfecta(){this.puntuaje += 75;} MAYBE, JUST MAYBE
}
