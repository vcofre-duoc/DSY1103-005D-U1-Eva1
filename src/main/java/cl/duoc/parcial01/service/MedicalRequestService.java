package cl.duoc.parcial01.service;

import cl.duoc.parcial01.model.MedicalRequest;
import cl.duoc.parcial01.repository.MedicalRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class MedicalRequestService {

    private final MedicalRequestRepository repository;

    public MedicalRequestService(MedicalRequestRepository repository) {
        this.repository = repository;
    }

    // Crear con id autoincremental
    public MedicalRequest save(MedicalRequest request) {
        return repository.save(request);
    }

    // Buscar por Id
    public Optional<MedicalRequest> findById(Long id) {
        return repository.findById(id);
    }

    // Mostrar Todo
    public List<MedicalRequest> findAll() {
        return repository.findAll();
    }

    //Actualizar
    public MedicalRequest update(Long id, MedicalRequest request) {
        return repository.update(id, request);
    }

    // DEliminar
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    // Virificar si existe un registro
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    // Buscar por Rut
    public Optional<MedicalRequest> findByRut(String rut) {
        return repository.findByRut(rut);
    }
}
