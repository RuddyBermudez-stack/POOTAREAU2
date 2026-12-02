# Sistema Audiovisual - POO

Proyecto desarrollado en Java aplicando Programación Orientada a Objetos (herencia, clases abstractas, encapsulamiento, polimorfismo y relaciones entre clases) sobre la base de `poo_unidad1`.

## Estructura del proyecto

- **`src/uni1a`**:
  - `ContenidoAudiovisual`: clase abstracta base con `id` autoincremental, título, duración en minutos, género y el método abstracto `mostrarDetalles()`.
  - `Pelicula`, `SerieDeTV`, `Documental`, `Cortometraje` y `VideoPodcast`: subclases que heredan de `ContenidoAudiovisual` e implementan `mostrarDetalles()`.
  - `Actor`, `Temporada` e `Investigador`: clases de apoyo vinculadas mediante listas y métodos propios.
- **`src/poo`**:
  - `PruebaAudioVisual`: clase principal (`main`) para instanciar los objetos, enlazar sus relaciones y probar la ejecución.
- **`Diagrama_tareau2Poo.png`**: diagrama UML de clases exportado desde PlantUML.

## Ejecución en Eclipse

1. Abre el proyecto `poo_unidad1` en **Eclipse IDE**.
2. Ubica `src/poo/PruebaAudioVisual.java`.
3. Haz clic derecho sobre el archivo y selecciona **Run As > Java Application** (o presiona `Ctrl + F11`).