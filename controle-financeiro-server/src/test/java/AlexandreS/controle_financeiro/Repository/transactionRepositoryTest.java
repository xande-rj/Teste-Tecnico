package AlexandreS.controle_financeiro.Repository;

import AlexandreS.controle_financeiro.Enums.Types;
import AlexandreS.controle_financeiro.Model.transactionModel;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import javax.swing.text.html.parser.Entity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("teste")
class transactionRepositoryTest {

    @Autowired
    private  transactionRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void findByTypes() {
this.createTransaction();
        List<transactionModel> result = this.repository.findByTypes(Types.RECEITA);
        assertThat(result).isNotEmpty();
        assertThat(result).hasSize(1);
    }

    private transactionModel createTransaction(){
        transactionModel model;
        model = new transactionModel();
        model.setTitle("teste");
        model.setAmount(100);
        model.setCategory("");
        model.setTypes(Types.RECEITA);
        model.setCreateAt("");
this.entityManager.persist(model);
        return model;
    }
}