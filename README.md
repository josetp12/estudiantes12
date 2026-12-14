# Sistema de Gestión de Estudiantes

## 1. Descripción del proyecto

Proyecto de una API REST desarrollada con Spring Boot para gestionar el registro, consulta, actualización y eliminación de estudiantes.

## 2. Tecnologías utilizadas

- Java 17
- Spring Boot 3.5.7
- Spring Data JPA
- MySQL
- Maven
- Jakarta Validation
- JUnit 5
- Mockito
- MockMvc

## 3. Funcionalidades

- Registrar estudiantes.
- Listar estudiantes.
- Buscar estudiantes por ID.
- Actualizar información de estudiantes.
- Eliminar estudiantes.
- Validar los datos ingresados.
- Controlar registros duplicados.
- Gestionar errores mediante excepciones globales.

## 4. Validaciones implementadas

- Nombres y apellidos obligatorios.
- DNI de exactamente 8 números.
- Correo electrónico con formato válido.
- Carrera obligatoria.
- No se permiten DNI ni correos duplicados.

## 5. Manejo de excepciones

Se implementó un controlador global mediante @RestControllerAdvice.

- 400: Solicitud incorrecta.
- 404: Recurso no encontrado.
- 409: Datos duplicados.
- 500: Error interno del servidor.

## 6. Endpoints de la API

| Método | Endpoint | Función |
|---|---|---|
| GET | /api/estudiantes | Listar estudiantes |
| GET | /api/estudiantes/{id} | Buscar estudiante |
| POST | /api/estudiantes | Registrar estudiante |
| PUT | /api/estudiantes/{id} | Actualizar estudiante |
| DELETE | /api/estudiantes/{id} | Eliminar estudiante |

## 7. Base de datos

- Base de datos: bd_estudiantes
- Motor: MySQL
- Configuración: application.properties

## 8. Ejecución del proyecto

mvn spring-boot:run

API: http://localhost:8080/api/estudiantes

## 9. Pruebas automatizadas

Se implementaron cuatro pruebas con JUnit 5, Mockito y MockMvc.

- Listar estudiantes.
- Buscar estudiante inexistente.
- Registrar estudiante con datos inválidos.
- Registrar estudiante con DNI duplicado.

Resultado comprobado:

- Pruebas ejecutadas: 4.
- Fallos: 0.
- Errores: 0.
- Estado: BUILD SUCCESS.

Para ejecutar las pruebas:

mvn test

## 10. Seguridad y calidad

- Validación de datos en el backend.
- Validación de formularios en el frontend.
- Control de registros duplicados.
- Manejo centralizado de excepciones.
- Configuración CORS.
- Uso de textContent en el frontend.
- Exclusión de archivos temporales y credenciales mediante .gitignore.