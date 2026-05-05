package AlexandreS.controle_financeiro.Service;

import AlexandreS.controle_financeiro.Dto.summaryResponseDTO;
import AlexandreS.controle_financeiro.Dto.transactionDTO;
import AlexandreS.controle_financeiro.Dto.transactionResponseDTO;
import AlexandreS.controle_financeiro.Enums.Types;
import AlexandreS.controle_financeiro.Model.transactionModel;
import AlexandreS.controle_financeiro.Repository.transactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.hibernate.internal.util.collections.CollectionHelper.listOf;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class transactionServiceTest {

    @Mock
    private transactionRepository repository;

    private transactionService service;

    private transactionModel model;

    @BeforeEach
    void setUp() {
        this.service = new transactionService(repository);
        model = new transactionModel();
        model.setTitle("teste");
        model.setAmount(100);
        model.setCategory("");
        model.setTypes(Types.RECEITA);
        model.setCreateAt("");
    }

    @Test
    @DisplayName("retorna a nova transaction")
    void createTransaction() {
        transactionDTO data = new transactionDTO("teste", 10, "any");

        when(repository.save(any(transactionModel.class))).thenReturn(model);


        transactionResponseDTO response = this.service.createTransaction(data);
        assertThat(response).isNotNull();

    }

    @Test
    @DisplayName("retorna todas a transaction")
    void getAll() {
        List<transactionModel> listModel = listOf(model);

        when(repository.findAll()).thenReturn(listModel);

        List<transactionResponseDTO> responseDTOList = service.getAll(null);
        assertThat(responseDTOList).isNotNull();
    }

    @Test
    @DisplayName("retorna o summary")
    void summary() {
        transactionModel t1 = new transactionModel();
        transactionModel t2 = new transactionModel();
        t1.setAmount(100);
        t2.setAmount(100);
        when(repository.findAll()).thenReturn(listOf(t1, t2));

        summaryResponseDTO response = service.summary();
        assertThat(response).isNotNull();
        assertEquals(200, response.balance());
    }

    @Test
    @DisplayName("Deleta a transaction")
    void deleteById() {
Long id =1L;
        service.deleteById(id);

        verify(repository).deleteById(id);
    }
}