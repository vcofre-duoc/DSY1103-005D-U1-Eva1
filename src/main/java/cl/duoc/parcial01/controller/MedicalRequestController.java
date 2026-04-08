package cl.duoc.parcial01.controller;

import cl.duoc.parcial01.model.MedicalRequest;
import cl.duoc.parcial01.service.MedicalRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/requests")
public class MedicalRequestController {

    private final MedicalRequestService service;

    public MedicalRequestController(MedicalRequestService service) {
        this.service = service;
    }

    // Helper method for uniform responses
    private Map<String, Object> buildResponse(int code, String message, Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", code);
        response.put("message", message);
        response.put("data", data);
        return response;
    }

    // Crear
    @PostMapping
    public ResponseEntity<Map<String, Object>> createRequest(@Valid @RequestBody MedicalRequest request) {
        MedicalRequest saved = service.save(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse(201, "Elemento creado exitosamente", saved));
    }

    // Mostrar todos
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllRequests() {
        List<MedicalRequest> requests = service.findAll();
        return ResponseEntity.ok(buildResponse(200, "Consulta Correcta", requests));
    }

    // Buscar por Id
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getRequestById(@PathVariable Long id) {
        return service.findById(id)
                .map(request -> ResponseEntity.ok(buildResponse(200, "Consulta Correcta", request)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(buildResponse(404, "Error en la consulta", null)));
    }

    // Buscar por Rut
    @GetMapping("/rut/{rut}")
    public ResponseEntity<Map<String, Object>> getRequestByRut(@PathVariable String rut) {
        return service.findByRut(rut)
                .map(request -> ResponseEntity.ok(buildResponse(200, "Consulta Correcta por Rut", request)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(buildResponse(404, "Error en la consulta por Rut", null)));
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateRequest(
            @PathVariable Long id,
            @Valid @RequestBody MedicalRequest request) {
        if (!service.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(buildResponse(404, "Error en la actualización", null));
        }
        MedicalRequest updated = service.update(id, request);
        return ResponseEntity.ok(buildResponse(200, "Actualización correcta", updated));
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteRequest(@PathVariable Long id) {
        if (!service.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(buildResponse(404, "Error en la eliminación", null));
        }
        service.deleteById(id);
        return ResponseEntity.ok(buildResponse(204, "Elemento eliminado exitosamente", null));
    }

    // Control Errores Globales
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(Exception ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildResponse(400, "Error: " + ex.getMessage(), null));
    }
}