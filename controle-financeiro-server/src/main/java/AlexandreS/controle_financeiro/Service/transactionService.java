package AlexandreS.controle_financeiro.Service;


import AlexandreS.controle_financeiro.Dto.summaryResponseDTO;
import AlexandreS.controle_financeiro.Dto.transactionDTO;
import AlexandreS.controle_financeiro.Dto.transactionResponseDTO;
import AlexandreS.controle_financeiro.Enums.Types;
import AlexandreS.controle_financeiro.Model.transactionModel;
import AlexandreS.controle_financeiro.Repository.transactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class transactionService {
    private final transactionRepository repository;
    private LocalDate date = LocalDate.now();
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");


    public transactionService(transactionRepository transactionRepository) {
        this.repository = transactionRepository;
    }

    public transactionResponseDTO createTransaction(transactionDTO data) {
        transactionModel model = new transactionModel();
        model.setTitle(data.title());
        if (data.amount()>0){
            model.setTypes(Types.RECEITA);
        }else {
            model.setTypes(Types.DESPESA);

        }
        model.setAmount(data.amount());
        model.setCategory(data.category());
        model.setCreateAt(date.format(formatter));
        transactionModel newTransaction = repository.save(model);
        return new transactionResponseDTO(
                newTransaction.getId(),
                newTransaction.getTitle(),
                newTransaction.getAmount(),
                newTransaction.getTypes(),
                newTransaction.getCategory(),
                newTransaction.getCreateAt());
    }


    public List<transactionResponseDTO> getAll(Types type){
        if(type!=null){
            return repository.findByTypes(type).stream().map(
                    model -> new
                            transactionResponseDTO(
                            model.getId(),
                                    model.getTitle(),
                            model.getAmount(),
                            model.getTypes(),
                            model.getCategory(),
                            model.getCreateAt())).toList();
        }
        return repository.findAll().stream().map(
                model -> new
                        transactionResponseDTO(
                        model.getId(),
                                model.getTitle(),
                        model.getAmount(),
                        model.getTypes(),
                        model.getCategory(),
                        model.getCreateAt())).toList();

    }

    public summaryResponseDTO summary(){
        Integer salvo = 0;
        List<transactionModel> modelDb = repository.findAll();
        for (transactionModel model: modelDb){
            salvo+= model.getAmount();
        }


        return new summaryResponseDTO(salvo);
    }
    public void deleteById(Long id){
        repository.deleteById(id);
    }
}
