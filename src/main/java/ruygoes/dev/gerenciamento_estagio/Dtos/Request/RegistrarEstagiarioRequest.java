package ruygoes.dev.gerenciamento_estagio.Dtos.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.Length;

public record RegistrarEstagiarioRequest(
    String matricula,
    String nome,
    String telefone,
    String cpf,
    String rg,
    String email
){
}
