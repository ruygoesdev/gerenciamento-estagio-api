package ruygoes.dev.gerenciamento_estagio.Dtos.Response;

public record EstagiarioResponse(
        String matricula,
        String nome,
        String telefone,
        String cpf,
        String rg,
        String email,
        Integer total_horas,
        boolean ativo
) {
}
