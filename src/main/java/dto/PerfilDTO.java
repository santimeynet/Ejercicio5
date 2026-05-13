package dto;
import dto.validation.*;
import jakarta.validation.constraints.*;
public class PerfilDTO {
 @Null(groups=OnCreate.class) @NotNull(groups=OnUpdate.class) private Long idSocio;
 @Pattern(regexp="^(https?|ftp)://.*$") private String urlFoto;
 @Size(min=3,max=15) @Pattern(regexp="^\\S+$") private String alias;
}
