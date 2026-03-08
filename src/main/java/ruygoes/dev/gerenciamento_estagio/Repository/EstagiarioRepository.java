package ruygoes.dev.gerenciamento_estagio.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ruygoes.dev.gerenciamento_estagio.Model.Estagiario;

public interface EstagiarioRepository extends JpaRepository<Estagiario, Long> {
}
