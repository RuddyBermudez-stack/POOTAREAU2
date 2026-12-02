package uni1a;

public class Cortometraje extends ContenidoAudiovisual {
    private String festivalPremiado;
    private boolean esEstudiantil;

    public Cortometraje(String titulo, int duracionEnMinutos, String genero,
                        String festivalPremiado, boolean esEstudiantil) {
        super(titulo, duracionEnMinutos, genero);
        this.festivalPremiado = festivalPremiado;
        this.esEstudiantil = esEstudiantil;
    }

    public String getFestivalPremiado() {
        return festivalPremiado;
    }

    public void setFestivalPremiado(String festivalPremiado) {
        this.festivalPremiado = festivalPremiado;
    }

    public boolean isEsEstudiantil() {
        return esEstudiantil;
    }

    public void setEsEstudiantil(boolean esEstudiantil) {
        this.esEstudiantil = esEstudiantil;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del cortometraje:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Festival premiado: " + festivalPremiado);
        System.out.println("Producción estudiantil: " + (esEstudiantil ? "Sí" : "No"));
        System.out.println();
    }
}

