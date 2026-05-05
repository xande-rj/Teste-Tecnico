package AlexandreS.controle_financeiro.Model;

import AlexandreS.controle_financeiro.Enums.Types;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "transaction")
public class transactionModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;

    private String title;
    private Integer amount;
    private String category;
    private Types types;
    private String createAt;
}
