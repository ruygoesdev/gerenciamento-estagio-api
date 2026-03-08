package ruygoes.dev.gerenciamento_estagio.Service;

import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ruygoes.dev.gerenciamento_estagio.Dtos.Request.RegistrarEstagiarioRequest;
import ruygoes.dev.gerenciamento_estagio.Dtos.Response.EstagiarioResponse;
import ruygoes.dev.gerenciamento_estagio.Exceptions.BadRequestException;
import ruygoes.dev.gerenciamento_estagio.Exceptions.ConflictException;
import ruygoes.dev.gerenciamento_estagio.Exceptions.NotFoundException;
import ruygoes.dev.gerenciamento_estagio.Model.Estagiario;
import ruygoes.dev.gerenciamento_estagio.Repository.EstagiarioRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EstagiarioService {

    public EstagiarioService(EstagiarioRepository estagiarioRepository) {
        this.estagiarioRepository = estagiarioRepository;
    }

    private final EstagiarioRepository estagiarioRepository;

   public List<EstagiarioResponse> pegarTodosEstagiarios(){
       return estagiarioRepository.findAll().stream()
               .map(this::toEstagiarioResponse)
               .toList();
   }

   public EstagiarioResponse pegarEstagiarioPorMatricula(String matricula){
       return estagiarioRepository.findByMatricula(matricula)
               .map(this::toEstagiarioResponse)
               .orElseThrow(() -> new NotFoundException("Estágiario não encontrado"));
   }

   public void registrarEstagiario(RegistrarEstagiarioRequest req){
       validateRequest(req);

       Estagiario e = new Estagiario();

       e.setNome(req.nome());
       e.setEmail(req.email());
       e.setCpf(req.cpf());
       e.setRg(req.rg());
       e.setMatricula(req.matricula());
       e.setTelefone(req.telefone());

       estagiarioRepository.save(e);
   }

   public void deletarEstagiario(String matricula){
       Estagiario estagiario = estagiarioRepository.findByMatricula(matricula)
               .orElseThrow(() -> new NotFoundException("Estágiario não encontrado"));
       estagiarioRepository.delete(estagiario);
   }

   private EstagiarioResponse toEstagiarioResponse(Estagiario e){
       return new EstagiarioResponse(
         e.getMatricula(),
         e.getNome(),
         e.getTelefone(),
         e.getCpf(),
         e.getRg(),
         e.getEmail(),
         e.getTotalHoras(),
         e.isAtivo()
       );
   }

    private boolean isNullOrBlank(String value){
        return value == null || value.isBlank();
    }

    private void validateRequest(RegistrarEstagiarioRequest req){
        // Validações de formato
        if (isNullOrBlank(req.matricula())){
            throw new BadRequestException("Campo matricula invalido");
        }
        if (isNullOrBlank(req.nome())){
            throw new BadRequestException("Campo nome invalido");
        }
        if (isNullOrBlank(req.telefone()) || req.telefone().length() != 11){
            throw new BadRequestException("Campo telefone invalido");
        }
        if (isNullOrBlank(req.cpf()) || req.cpf().length() != 11){
            throw new BadRequestException("Campo cpf invalido");
        }
        if (isNullOrBlank(req.rg()) || req.rg().length() != 9){
            throw new BadRequestException("Campo rg invalido");
        }
        if (isNullOrBlank(req.email()) || !EmailValidator.getInstance().isValid(req.email())){
            throw new BadRequestException("Campo email invalido");
        }

        // Validações de conflito
        if (estagiarioRepository.existsByCpf(req.cpf())){
            throw new ConflictException("Estágiario com esse cpf já existe!");
        }
        if (estagiarioRepository.existsByTelefone(req.telefone())){
            throw new ConflictException("Estágiario com esse telefone já existe!");
        }
        if (estagiarioRepository.existsByRg(req.rg())){
            throw new ConflictException("Estágiario com esse rg já existe!");
        }
        if (estagiarioRepository.existsByEmail(req.email())){
            throw new ConflictException("Estágiario com esse email já existe!");
        }
        if (estagiarioRepository.existsByMatricula(req.matricula())){
            throw new ConflictException("Estágiario já existe!");
        }
    }
}
