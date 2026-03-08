package ruygoes.dev.gerenciamento_estagio.Dtos.Response;

import java.sql.Time;
import java.util.Date;

public record PontoResponse(
    Long estagiario_id,
    Date data,
    byte total_horas_diarias,
    String descricao,
    Time hora_entrada,
    Time hora_saida
) {
}
