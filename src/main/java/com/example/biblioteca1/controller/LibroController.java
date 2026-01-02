package com.example.biblioteca1.controller;
import com.example.biblioteca1.model.Libro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/libros")

public class LibroController {
    private List<Libro> libros = new ArrayList<>();
    public LibroController() {
        libros.add(new Libro(1L, "978-142", "Orgullo y Prejuicio", "Jane Austen", 1813, true));
        libros.add(new Libro(2L, "978-345", "It", "Stephen King", 1986, true));
        libros.add(new Libro(3L, "978-024", "El mundo de Avatar", "James Cameron", 2009, false));
    }
    // GET /libros
    @GetMapping
    public ResponseEntity<List<Libro>> obtenerTodos(){
        return ResponseEntity.ok(libros);
    }
    //  GET /libros/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id){
        return libros.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    // GET /libros/buscar?autor=...&anio=...
    @GetMapping("/buscar/{autor}/{anio}")
    public ResponseEntity<List<Libro>> buscarPorAutorYAnio(
            @RequestParam String autor,@RequestParam(required = false)Integer anio
    ){
        List<Libro> resultado = libros.stream()
                .filter(l -> l.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());

        if(anio != null){
            resultado = resultado.stream()
                    .filter(l -> l.getAnioPublicacion() == anio)
                    .collect(Collectors.toList());
        }
        return ResponseEntity.ok(resultado);
    }
    // POST /libros
    @PostMapping
    public ResponseEntity<Libro> crearLibro(@RequestBody Libro libro){
        libro.setId((long)(libros.size()+1));
        libros.add(libro);
        return ResponseEntity.status(HttpStatus.CREATED).body(libro);
    }


}
