package retro_ritmo;

public class ListaCanciones {
    private String cancion; //cancion
    private String nombreArchivo; //Notas
    private int tiempoCancion; //duracion de cancion

    public ListaCanciones(String cancion,String nombreArchivo, int tiempoCancion){
        this.cancion = cancion;
        this.nombreArchivo = nombreArchivo;
        this.tiempoCancion = tiempoCancion;
    }

    public void setCancion(String cancion){ this.cancion = cancion;}
    public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }
    public void setTiempoCancion(int tiempoCancion){ this.tiempoCancion = tiempoCancion;}
    public String getCancion(){return this.cancion;}
    public String getNombreArchivo(){return this.nombreArchivo;}
    public int getTiempoCancion(){return this.tiempoCancion;}
}
