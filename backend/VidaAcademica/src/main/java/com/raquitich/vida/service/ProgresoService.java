package com.raquitich.vida.service;

import com.raquitich.vida.client.AcademicaServiceClient;
import com.raquitich.vida.client.EstudianteServiceClient;
import com.raquitich.vida.dto.AsignaturaProgresoDTO;
import com.raquitich.vida.dto.ProgresoEstudianteResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ProgresoService {

    private final AcademicaServiceClient academicaClient;
    private final EstudianteServiceClient estudianteClient;

    public ProgresoService(AcademicaServiceClient academicaClient,
                           EstudianteServiceClient estudianteClient) {
        this.academicaClient = academicaClient;
        this.estudianteClient = estudianteClient;
    }

    /**
     * Construye el progreso académico completo de un estudiante.
     */
    public ProgresoEstudianteResponse obtenerProgreso(String username, String token) {
        // 1. Obtener matrículas del estudiante desde GestionAcademica
        List<Map<String, Object>> matriculas = academicaClient.obtenerMatriculasPorEstudiante(username, token);

        // 2. Para cada matrícula, obtener calificaciones y datos de sección
        List<AsignaturaProgresoDTO> asignaturas = new ArrayList<>();
        List<BigDecimal> promediosPorAsignatura = new ArrayList<>();

        for (Map<String, Object> matricula : matriculas) {
            AsignaturaProgresoDTO dto = new AsignaturaProgresoDTO();

            // Datos de la matrícula (vienen del response de GestionAcademica)
            dto.setAsignaturaNombre(getString(matricula, "asignaturaNombre"));
            dto.setSeccionCodigo(getString(matricula, "seccionCodigo"));

            // Obtener detalle de la sección para el docente
            Long seccionId = getLong(matricula, "seccionId");
            if (seccionId != null) {
                Map<String, Object> seccion = academicaClient.obtenerSeccion(seccionId, token);
                dto.setDocenteUsername(getString(seccion, "docenteUsername"));
                dto.setAsignaturaCodigo(getString(seccion, "asignaturaCodigo"));
            }

            // Obtener calificaciones de esta matrícula
            Long matriculaId = getLong(matricula, "id");
            if (matriculaId != null) {
                List<Map<String, Object>> calificaciones =
                        academicaClient.obtenerCalificacionesPorMatricula(matriculaId, token);
                dto.setCalificaciones(calificaciones);

                // Calcular promedio de esta asignatura
                BigDecimal promedio = calcularPromedio(calificaciones);
                dto.setPromedioAsignatura(promedio);
                if (promedio != null) {
                    promediosPorAsignatura.add(promedio);
                }
            }

            asignaturas.add(dto);
        }

        // 3. Armar el response
        ProgresoEstudianteResponse response = new ProgresoEstudianteResponse();
        response.setUsername(username);
        response.setAsignaturas(asignaturas);
        response.setTotalAsignaturas(asignaturas.size());

        // Calcular promedio general
        if (!promediosPorAsignatura.isEmpty()) {
            BigDecimal suma = promediosPorAsignatura.stream()
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            response.setPromedioGeneral(
                    suma.divide(BigDecimal.valueOf(promediosPorAsignatura.size()), 2, RoundingMode.HALF_UP)
            );
        }

        return response;
    }

    /**
     * Obtiene el progreso de todos los estudiantes (para docentes y directivos).
     */
    public List<ProgresoEstudianteResponse> obtenerProgresoTodos(String token) {
        List<Map<String, Object>> estudiantes = estudianteClient.obtenerTodosLosEstudiantes(token);

        List<ProgresoEstudianteResponse> progresos = new ArrayList<>();
        for (Map<String, Object> est : estudiantes) {
            String username = getString(est, "username");
            if (username != null) {
                ProgresoEstudianteResponse progreso = obtenerProgreso(username, token);
                progreso.setNombre(getString(est, "nombre"));
                progreso.setEmail(getString(est, "email"));
                progreso.setCarrera(getString(est, "carrera"));

                Object anio = est.get("anioIngreso");
                if (anio instanceof Number) {
                    progreso.setAnioIngreso(((Number) anio).intValue());
                }

                progresos.add(progreso);
            }
        }

        return progresos;
    }

    // --- Utilidades ---

    private BigDecimal calcularPromedio(List<Map<String, Object>> calificaciones) {
        if (calificaciones == null || calificaciones.isEmpty()) return null;

        List<BigDecimal> notas = new ArrayList<>();
        for (Map<String, Object> cal : calificaciones) {
            Object nota = cal.get("nota");
            if (nota instanceof Number) {
                notas.add(BigDecimal.valueOf(((Number) nota).doubleValue()));
            }
        }

        if (notas.isEmpty()) return null;

        BigDecimal suma = notas.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return suma.divide(BigDecimal.valueOf(notas.size()), 2, RoundingMode.HALF_UP);
    }

    private String getString(Map<String, Object> map, String key) {
        Object val = map.get(key);
        return val != null ? val.toString() : null;
    }

    private Long getLong(Map<String, Object> map, String key) {
        Object val = map.get(key);
        if (val instanceof Number) return ((Number) val).longValue();
        return null;
    }
}
