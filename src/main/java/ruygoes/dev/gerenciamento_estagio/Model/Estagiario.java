package ruygoes.dev.gerenciamento_estagio.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.br.CPF;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "estagiarios")
public class Estagiario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String matricula;

    @Column(name = "nome")
    private String nome;

    @Column(name = "telefone", length = 11)
    private String telefone;

    @CPF
    @Column(name = "cpf", unique = true, nullable = false, length = 11)
    private String cpf;

    @Column(name = "rg", unique = true, nullable = false, length = 9)
    private String rg;

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @Column(name = "total_horas")
    private Integer totalHoras;

    @Column(name = "ativo")
    private boolean ativo;

    @PrePersist
    public void prePersist(){
        this.ativo = true;
        this.totalHoras = 0;
    }



}
