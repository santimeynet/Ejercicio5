package dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public class PagoDTO {
 @DecimalMin("1000.00") @Digits(integer=10,fraction=2) private BigDecimal monto;
 @Pattern(regexp="^PAY-[A-Z0-9]{4}-[A-Z0-9]{4}$") private String codigoTransaccion;
 @Future private LocalDate fechaVencimiento;
 private TipoPago tipoPago;
}
