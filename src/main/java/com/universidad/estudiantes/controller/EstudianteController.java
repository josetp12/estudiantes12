
package com.universidad.estudiantes.controller;

import com.universidad.estudiantes.entity.Estudiante;
import com.universidad.estudiantes.exception.RecursoDuplicadoException;
import com.universidad.estudiantes.exception.RecursoNoEncontradoException;
import com.universidad.estudiantes.repository.EstudianteRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = {
    "http://localhost",
    "http://127.0.0.1",
    "http://localhost:5500",
    "http://127.0.0.1:5500"
})
@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteRepository repository;

    public EstudianteController(EstudianteRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Estudiante> registrar(
            @Valid @RequestBody Estudiante estudiante) {

        estudiante.setId(null);

        if (repository.existsByDni(estudiante.getDni())) {
            throw new RecursoDuplicadoException(
                    "El DNI ya se encuentra registrado."
            );
        }

        if (repository.existsByCorreo(estudiante.getCorreo())) {
            throw new RecursoDuplicadoException(
                    "El correo electrónico ya se encuentra registrado."
            );
        }

        Estudiante guardado = repository.save(estudiante);

        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @GetMapping
    public List<Estudiante> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> buscarPorId(@PathVariable Long id) {

        Estudiante estudiante = repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el estudiante con ID: " + id
                ));

        return ResponseEntity.ok(estudiante);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Estudiante datos) {

        Estudiante estudiante = repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el estudiante con ID: " + id
                ));

        if (repository.existsByDniAndIdNot(datos.getDni(), id)) {
            throw new RecursoDuplicadoException(
                    "El DNI ya está registrado en otro estudiante."
            );
        }

        if (repository.existsByCorreoAndIdNot(datos.getCorreo(), id)) {
            throw new RecursoDuplicadoException(
                    "El correo electrónico ya está registrado en otro estudiante."
            );
        }

        estudiante.setNombres(datos.getNombres());
        estudiante.setApellidos(datos.getApellidos());
        estudiante.setDni(datos.getDni());
        estudiante.setCorreo(datos.getCorreo());
        estudiante.setCarrera(datos.getCarrera());

        Estudiante actualizado = repository.save(estudiante);

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            throw new RecursoNoEncontradoException(
                    "No se encontró el estudiante con ID: " + id
            );
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
