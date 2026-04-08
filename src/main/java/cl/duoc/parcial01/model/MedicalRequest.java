package cl.duoc.parcial01.model;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicalRequest {

    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    private String firstName;

    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(min = 2, max = 50, message = "El apellido debe tener entre 2 y 50 caracteres")
    private String lastName;

    @NotBlank(message = "El RUT no puede estar vacío")
    @Size(min = 8, max = 12, message = "El RUT debe tener entre 8 y 12 caracteres")
    private String rut;

    @NotNull(message = "La edad no puede ser nula")
    @Min(value = 0, message = "La edad debe ser mayor o igual a 0")
    @Max(value = 120, message = "La edad debe ser menor o igual a 120")
    private Integer age;

    @NotBlank(message = "La especialidad no puede estar vacía")
    private String specialty;

    @NotNull(message = "El estado no puede ser nulo")
    private RequestStatus status;

    @NotNull(message = "La fecha de registro no puede ser nula")
    private LocalDateTime registrationDate;

    @NotNull(message = "La prioridad no puede ser nula")
    @Min(value = 1, message = "La prioridad debe ser al menos 1")
    @Max(value = 5, message = "La prioridad debe ser como máximo 5")
    private Integer priority;

     public enum RequestStatus {
        PENDING,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED
    } 
}
