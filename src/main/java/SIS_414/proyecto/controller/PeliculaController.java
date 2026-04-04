package SIS_414.proyecto.controller;

import SIS_414.proyecto.model.*;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class PeliculaController {

    private final List<Pelicula> listaPeliculas = new ArrayList<>(Arrays.asList(
        new Pelicula("Barbie", "Greta Gerwig", 2023, 114, "Comedia", "Barbie descubre el mundo real y su identidad."),
        new Pelicula("Five Nights at Freddy's", "Emma Tammi", 2023, 110, "Terror", "Un guardia enfrenta animatronicos peligrosos."),
        new Pelicula("Avengers: Age of Ultron", "Joss Whedon", 2015, 141, "Accion", "Los Vengadores luchan contra Ultron."),
        new Pelicula("Spider-Man: No Way Home", "Jon Watts", 2021, 148, "Accion", "El multiverso se abre y aparecen enemigos."),
        new Pelicula("Carrie", "Kimberly Peirce", 2013, 100, "Terror", "Una joven con poderes telequineticos busca venganza."),
        new Pelicula("Oppenheimer", "Christopher Nolan", 2023, 180, "Drama", "La historia del creador de la bomba atomica."),
        new Pelicula("The Batman", "Matt Reeves", 2022, 176, "Accion", "Batman investiga crimenes en Gotham."),
        new Pelicula("Coco", "Lee Unkrich", 2017, 105, "Animacion", "Un niño viaja al mundo de los muertos."),
        new Pelicula("Joker", "Todd Phillips", 2019, 122, "Drama", "Un comediante cae en la locura."),
        new Pelicula("Doctor Strange", "Scott Derrickson", 2016, 115, "Fantasia", "Un cirujano descubre la magia."),
        new Pelicula("Interstellar", "Christopher Nolan", 2014, 169, "Ciencia Ficcion", "Viaje espacial para salvar a la humanidad."),
        new Pelicula("The Matrix", "Lana Wachowski", 1999, 136, "Accion", "Un hacker descubre la verdad."),
        new Pelicula("Titanic", "James Cameron", 1997, 195, "Romance", "Historia de amor en el naufragio."),
        new Pelicula("La La Land", "Damien Chazelle", 2016, 128, "Musical", "Dos artistas persiguen sus sueños."),
        new Pelicula("Gladiator", "Ridley Scott", 2000, 155, "Accion", "Un general romano busca venganza.")
    ));

    // ✅ GET (con filtros)
    @GetMapping("/peliculas")
    public List<Pelicula> obtenerPeliculas(
        @RequestParam(name = "anio", required = false) Integer anio,
        @RequestParam(name = "genero", required = false) String genero,
        @RequestParam(name = "titulo", required = false) String titulo) {

        return listaPeliculas.stream()
            .filter(p -> (anio == null || p.getAnio() == anio))
            .filter(p -> (genero == null || p.getGenero().equalsIgnoreCase(genero)))
            .filter(p -> (titulo == null || p.getTitulo().toLowerCase().contains(titulo.toLowerCase())))
            .collect(Collectors.toList());
    }

    // ✅ POST (CREAR)
    @PostMapping("/peliculas")
    public Pelicula agregarPelicula(@RequestBody Pelicula nuevaPelicula) {
        listaPeliculas.add(nuevaPelicula);
        return nuevaPelicula;
    }
}