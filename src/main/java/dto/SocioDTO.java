package dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public class SocioDTO {
 @NotBlank private String nombreApellido;
 @NotBlank @Email private String email;
 @Pattern(regexp="\\d{8}") private String dni;
 @NotNull @Past private LocalDate fechaNacimiento;
 @Pattern(regexp="^\\+[1-9]\\d{1,14}$") private String telefono;
}
