package AlexandreS.controle_financeiro.Repository;

import AlexandreS.controle_financeiro.Enums.Types;
import AlexandreS.controle_financeiro.Model.transactionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface transactionRepository  extends JpaRepository<transactionModel,Long> {
    List<transactionModel> findByTypes(Types types);
}
