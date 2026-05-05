package AlexandreS.controle_financeiro.Dto;

import AlexandreS.controle_financeiro.Enums.Types;
import jakarta.validation.constraints.NotNull;

public record transactionResponseDTO(
        Long id,
        String title,
        Integer amount,
        Types type,
        String category,
        String createAt
) {
}
