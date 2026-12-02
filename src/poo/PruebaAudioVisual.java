package poo;

import uni1a.Actor;
import uni1a.Cortometraje;
import uni1a.Documental;
import uni1a.Investigador;
import uni1a.Pelicula;
import uni1a.SerieDeTV;
import uni1a.Temporada;
import uni1a.VideoPodcast;

public class PruebaAudioVisual {

    public static void main(String[] args) {
        System.out.println("=== PRUEBA DEL SISTEMA AUDIOVISUAL (POO) ===\n");

        // 1. Película + Actores
        Pelicula pelicula = new Pelicula("El viaje del sur", 125, "Drama", "Estudios Pacífico");
        Actor actor1 = new Actor("Camila Torres", "Ecuatoriana", 1996);
        Actor actor2 = new Actor("Mateo Rojas", "Chileno", 1989);
        pelicula.agregarActor(actor1);
        pelicula.agregarActor(actor2);
        pelicula.mostrarDetalles();

        // 2. Serie de TV + Temporadas
        SerieDeTV serie = new SerieDeTV("Horizonte Digital", 45, "Ciencia Ficción", 0);
        Temporada temp1 = new Temporada(1, 8, 2024);
        Temporada temp2 = new Temporada(2, 10, 2025);
        serie.agregarTemporada(temp1);
        serie.agregarTemporada(temp2);
        serie.mostrarDetalles();

        // 3. Documental + Investigadores
        Documental documental = new Documental("Bosques de Niebla", 78, "Naturaleza", "Biodiversidad andina");
        Investigador inv1 = new Investigador("Dra. Valeria Andrade", "Ecología", "Instituto Andino");
        Investigador inv2 = new Investigador("Dr. Javier Paredes", "Botánica", "Centro de Ciencias");
        documental.agregarInvestigador(inv1);
        documental.agregarInvestigador(inv2);
        documental.mostrarDetalles();

        // 4. Nueva subclase 1: Cortometraje
        Cortometraje corto = new Cortometraje("Una tarde en Guayaquil", 16, "Social", "Festival Cortos Sur", true);
        corto.mostrarDetalles();

        // 5. Nueva subclase 2: VideoPodcast
        VideoPodcast podcast = new VideoPodcast("Código y Café", 54, "Tecnología", "DevEnVivo", 14);
        podcast.mostrarDetalles();
    }
}
