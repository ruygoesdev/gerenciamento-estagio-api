package ruygoes.dev.gerenciamento_estagio.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Time;
import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "ponto")
public class Ponto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_estagiario")
    private Estagiario estagiario;

    @Column(name = "data", nullable = false)
    private Date data;

    @Column(name = "horas_diarias", nullable = false)
    private byte totalHorasDiarias;

    @Column(name = "descricao", nullable = false)
    private String descricao;

    @Column(name = "hora_entrada", nullable = false)
    private Time horaEntrada;

    @Column(name = "hora_saida", nullable = false)
    private Time horaSaida;

}
