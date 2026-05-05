package AlexandreS.controle_financeiro.Controller;

import AlexandreS.controle_financeiro.Dto.summaryResponseDTO;
import AlexandreS.controle_financeiro.Dto.transactionDTO;
import AlexandreS.controle_financeiro.Dto.transactionResponseDTO;
import AlexandreS.controle_financeiro.Enums.Types;
import AlexandreS.controle_financeiro.Service.transactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class transactionController {
    private final transactionService service;

    public transactionController(transactionService transactionService){
        this.service = transactionService;
    }

    @PostMapping("/transactions")
    public ResponseEntity<transactionResponseDTO> createTransaction( @RequestBody @Valid transactionDTO data){
        return new ResponseEntity<>(service.createTransaction(data), HttpStatus.CREATED);
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<transactionResponseDTO>> getAllTransaction(@RequestParam(required = false)Types type){
        return new ResponseEntity<>(service.getAll(type),HttpStatus.OK);
    }
    @GetMapping("/summary")
    public ResponseEntity<summaryResponseDTO> getSummary(){
        return new ResponseEntity<>(service.summary(),HttpStatus.OK);
    }

    @DeleteMapping("/transactions/{id}")
    public ResponseEntity<Void> deleteTransactionById(@PathVariable Long id){
        service.deleteById(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
}
