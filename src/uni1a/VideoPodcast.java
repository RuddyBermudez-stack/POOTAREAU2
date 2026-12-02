package uni1a;

public class VideoPodcast extends ContenidoAudiovisual {
    private String canal;
    private int numeroEpisodio;

    public VideoPodcast(String titulo, int duracionEnMinutos, String genero,
                        String canal, int numeroEpisodio) {
        super(titulo, duracionEnMinutos, genero);
        this.canal = canal;
        this.numeroEpisodio = numeroEpisodio;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public int getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public void setNumeroEpisodio(int numeroEpisodio) {
        this.numeroEpisodio = numeroEpisodio;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del video podcast:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Canal: " + canal);
        System.out.println("Número de episodio: " + numeroEpisodio);
        System.out.println();
    }
}
