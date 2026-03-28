package SIS_414.practica.model;

public class Pelicula {

    private String titulo;
    private int duracion;
    private String sinopsis;
    private String genero;
    private int anio;

    public Pelicula(String titulo, int duracion, String sinopsis, String genero, int anio) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.sinopsis = sinopsis;
        this.genero = genero;
        this.anio = anio;
    }

    public String getTitulo() { return titulo; }
    public int getDuracion() { return duracion; }
    public String getSinopsis() { return sinopsis; }
    public String getGenero() { return genero; }
    public int getAnio() { return anio; }
}