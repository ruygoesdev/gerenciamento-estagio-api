package ruygoes.dev.gerenciamento_estagio.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ruygoes.dev.gerenciamento_estagio.Model.Estagiario;

import java.util.Optional;

@Repository
public interface EstagiarioRepository extends JpaRepository<Estagiario, Long> {

    Optional<Estagiario> findByMatricula(String matricula);

    boolean existsByCpf(String cpf);
    boolean existsByTelefone(String telefone);
    boolean existsByRg(String rg);
    boolean existsByEmail(String email);
    boolean existsByMatricula(String matricula);
}
