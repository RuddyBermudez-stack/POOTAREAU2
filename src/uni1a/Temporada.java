package uni1a;

public class Temporada {
    private int numeroTemporada;
    private int cantidadEpisodios;
    private int anioEstreno;

    public Temporada(int numeroTemporada, int cantidadEpisodios, int anioEstreno) {
        this.numeroTemporada = numeroTemporada;
        this.cantidadEpisodios = cantidadEpisodios;
        this.anioEstreno = anioEstreno;
    }

    public int getNumeroTemporada() {
        return numeroTemporada;
    }

    public void setNumeroTemporada(int numeroTemporada) {
        this.numeroTemporada = numeroTemporada;
    }

    public int getCantidadEpisodios() {
        return cantidadEpisodios;
    }

    public void setCantidadEpisodios(int cantidadEpisodios) {
        this.cantidadEpisodios = cantidadEpisodios;
    }

    public int getAnioEstreno() {
        return anioEstreno;
    }

    public void setAnioEstreno(int anioEstreno) {
        this.anioEstreno = anioEstreno;
    }

    public void mostrarInfo() {
        System.out.println("Temporada " + numeroTemporada
                + " | Episodios: " + cantidadEpisodios
                + " | Año: " + anioEstreno);
    }
}
