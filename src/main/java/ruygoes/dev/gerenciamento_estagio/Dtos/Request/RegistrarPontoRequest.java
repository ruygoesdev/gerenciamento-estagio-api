package ruygoes.dev.gerenciamento_estagio.Dtos.Request;

import jakarta.validation.constraints.*;

import java.sql.Time;
import java.util.Date;

public record RegistrarPontoRequest(
        @NotEmpty Long estagiario_id,
        @NotEmpty @Past Date data,
        @NotEmpty @Size(min = 1 , max = 24) byte total_horas_diarias,
        @NotBlank String descricao,
        @NotEmpty Time hora_entrada,
        @NotEmpty Time hora_saida
        ) {
}
