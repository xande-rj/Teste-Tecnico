package AlexandreS.controle_financeiro.Dto;

import jakarta.validation.constraints.NotNull;

public record transactionDTO(
        @NotNull(message = "Deve apresentar titulo")
        String title,
        @NotNull(message = "Deve conter o valor")
        Integer amount,
        @NotNull(message = "Deve conter uma categoria")
        String category

) {
}
