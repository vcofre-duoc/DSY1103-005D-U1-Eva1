package cl.duoc.parcial01.repository;

import cl.duoc.parcial01.model.MedicalRequest;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@Repository
public class MedicalRequestRepository {

    // Map en memoria
    private Map<Long, MedicalRequest> medicalRegister = new HashMap<>();
    private long currentId = 0; // ID Auto-incremental

    // Guardar o actualizar
    public MedicalRequest save(MedicalRequest request) {
        currentId++;
        request.setId(currentId);
        medicalRegister.put(currentId, request);
        return request;
    }

    // buscar por ID
    public Optional<MedicalRequest> findById(Long id) {
        return Optional.ofNullable(medicalRegister.get(id));
    }

    // buscar todos
    public List<MedicalRequest> findAll() {
        return new ArrayList<>(medicalRegister.values());
    }

    //Actualizar
    public MedicalRequest update(Long id, MedicalRequest request) {
        request.setId(id); // asigna el id recibido en la URL
        medicalRegister.put(id, request);
        return request;
    }

    // eliminar por ID
    public void deleteById(Long id) {
        medicalRegister.remove(id);
    }

    // Verificar existencia por ID
    public boolean existsById(Long id) {
        return medicalRegister.containsKey(id);
    }

    // Buscar por RUT
    public Optional<MedicalRequest> findByRut(String rut) {
        return medicalRegister.values()
                .stream()
                .filter(request -> request.getRut().equalsIgnoreCase(rut))
                .findFirst();
    }

}
