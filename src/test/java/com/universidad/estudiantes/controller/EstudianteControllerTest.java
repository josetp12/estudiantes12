
package com.universidad.estudiantes.controller;

import com.universidad.estudiantes.entity.Estudiante;
import com.universidad.estudiantes.exception.GlobalExceptionHandler;
import com.universidad.estudiantes.repository.EstudianteRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EstudianteController.class)
@Import(GlobalExceptionHandler.class)
class EstudianteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EstudianteRepository repository;

    // PRUEBA 1: Listar estudiantes correctamente
    @Test
    void listarEstudiantes() throws Exception {

        Estudiante estudiante = new Estudiante();
        estudiante.setId(1L);
        estudiante.setNombres("Jose");
        estudiante.setApellidos("Ticona Paja");
        estudiante.setDni("60234567");
        estudiante.setCorreo("jose@correo.com");
        estudiante.setCarrera("APSTI");

        when(repository.findAll()).thenReturn(List.of(estudiante));

        mockMvc.perform(get("/api/estudiantes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombres").value("Jose"));
    }

    // PRUEBA 2: Buscar estudiante inexistente
    @Test
    void buscarEstudianteInexistente() throws Exception {

        when(repository.findById(9999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/estudiantes/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    // PRUEBA 3: Registrar estudiante con datos inválidos
    @Test
    void registrarEstudianteConDatosInvalidos() throws Exception {

        String json = """
                {
                    "nombres": "",
                    "apellidos": "",
                    "dni": "123",
                    "correo": "correo-invalido",
                    "carrera": ""
                }
                """;

        mockMvc.perform(post("/api/estudiantes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    // PRUEBA 4: Registrar estudiante con DNI duplicado
    @Test
    void registrarEstudianteConDniDuplicado() throws Exception {

        String json = """
                {
                    "nombres": "Estudiante Prueba",
                    "apellidos": "Apellido Demo",
                    "dni": "60234567",
                    "correo": "prueba2026@gmail.com",
                    "carrera": "APSTI"
                }
                """;

        when(repository.existsByDni("60234567")).thenReturn(true);

        mockMvc.perform(post("/api/estudiantes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }
}
