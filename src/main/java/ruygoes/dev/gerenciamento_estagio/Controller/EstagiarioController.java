package ruygoes.dev.gerenciamento_estagio.Controller;

import jakarta.validation.Valid;
import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ruygoes.dev.gerenciamento_estagio.Dtos.Request.RegistrarEstagiarioRequest;
import ruygoes.dev.gerenciamento_estagio.Dtos.Response.EstagiarioResponse;
import ruygoes.dev.gerenciamento_estagio.Exceptions.BadRequestException;
import ruygoes.dev.gerenciamento_estagio.Service.EstagiarioService;

import java.util.List;

@RestController
@RequestMapping("/estagiario")
public class EstagiarioController {

    private final EstagiarioService estagiarioService;

    public EstagiarioController(EstagiarioService estagiarioService) {
        this.estagiarioService = estagiarioService;
    }

    @GetMapping
    public ResponseEntity<List<EstagiarioResponse>> pegarTodosEstagiarios(){
        return ResponseEntity.ok(estagiarioService.pegarTodosEstagiarios());
    }

    @GetMapping("/{matricula}")
    public ResponseEntity<EstagiarioResponse> pegarEstagiarioPorMatricula(@PathVariable String matricula){
        return ResponseEntity.ok(estagiarioService.pegarEstagiarioPorMatricula(matricula));
    }

    @PostMapping
    public ResponseEntity<Void> registrarEstagiario(@RequestBody RegistrarEstagiarioRequest req){

        estagiarioService.registrarEstagiario(req);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }



    @DeleteMapping("/{matricula}")
    public ResponseEntity<Void> deletarEstagiario(@PathVariable String matricula){
        estagiarioService.deletarEstagiario(matricula);
        return ResponseEntity.ok().build();
    }

 }
