package dto;
import jakarta.validation.constraints.*;
import java.util.List;
public class PlanEntrenamientoDTO {
 @Size(min=10,max=200) private String objetivo;
 @Min(1) @Max(7) private Integer frecuenciaSemanal;
 @DecimalMin("30.0") @DecimalMax("250.0") private Double pesoInicial;
 @DecimalMin("1.0") @DecimalMax("2.5") private Double altura;
 @Size(min=3) private List<String> ejercicios;
}
