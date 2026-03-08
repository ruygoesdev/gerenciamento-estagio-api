package ruygoes.dev.gerenciamento_estagio.Dtos.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.Length;

public record RegistrarEstagiarioRequest(
    @NotBlank String matricula,
    @NotBlank String nome,
    @NotBlank @Length(min = 11, max = 11) String telefone,
    @NotBlank @Length(min = 11, max = 11) String cpf,
    @NotBlank @Length(min = 9, max = 9) String rg,
    @Email String email

){
}
