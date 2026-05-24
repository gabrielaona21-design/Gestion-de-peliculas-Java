import java.util.Objects;

public class Pelicula {
    private String nombre;
    private String director;
    private String genero;
    private int duracion; // minutos
    private int anioEstreno;
    private double rating;


    public Pelicula(String nombre, String director, String genero, int duracion, int anioEstreno, double rating) {
        this.nombre = nombre;
        this.director = director;
        this.genero = genero;
        this.duracion = duracion;
        this.anioEstreno = anioEstreno;
        this.rating = rating;
    }
    public int getDuracion() {
        return duracion;
    }


    public Pelicula(String nombre, String director, String genero, int duracion) {
        this(nombre, director, genero, duracion, 0, 0.0);
    }

    public Pelicula(String nombre, String director) {
        this(nombre, director, "Desconocido", 0, 0, 0.0);
    }


    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public void setDuracion(int duracion) { this.duracion = duracion; }

    public int getAnioEstreno() { return anioEstreno; }
    public void setAnioEstreno(int anioEstreno) { this.anioEstreno = anioEstreno; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pelicula pelicula = (Pelicula) o;
        return Objects.equals(nombre, pelicula.nombre);
    }

    @Override
    public int hashCode() {

        return Objects.hash(nombre);
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "nombre='" + nombre + '\'' +
                ", director='" + director + '\'' +
                ", genero='" + genero + '\'' +
                ", duracion=" + duracion + " min" +
                ", año=" + anioEstreno +
                ", rating=" + rating +
                '}';
    }
}