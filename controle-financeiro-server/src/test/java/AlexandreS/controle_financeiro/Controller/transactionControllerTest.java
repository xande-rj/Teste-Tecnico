package AlexandreS.controle_financeiro.Controller;

import AlexandreS.controle_financeiro.Dto.summaryResponseDTO;
import AlexandreS.controle_financeiro.Dto.transactionDTO;
import AlexandreS.controle_financeiro.Dto.transactionResponseDTO;
import AlexandreS.controle_financeiro.Enums.Types;
import AlexandreS.controle_financeiro.Service.transactionService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;


import java.util.List;

import static org.hibernate.internal.util.collections.CollectionHelper.listOf;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.restdocs.mockmvc.RestDocumentationRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(transactionController.class)
class transactionControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private transactionService service;

    private ObjectMapper object = new ObjectMapper();

    @Test
    @DisplayName("Post /transaction - retorna um novo transaction")
    void createTransaction() throws Exception{
        transactionDTO data = new transactionDTO("teste",20, "anyString()");

        transactionResponseDTO responseDTO = new transactionResponseDTO(1L,"teste", 20,
                Types.RECEITA,anyString(),"2020-1-2");

        when(service.createTransaction(data)).thenReturn(responseDTO);

        mvc.perform(post("/transactions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(object.writeValueAsString(data))
        ).andDo(print()).andExpect(status().isCreated());
    }

    @Test
    @DisplayName("Get /transaction - retorna todas a transaction")
    void getAllTransaction() throws Exception{
        List<transactionResponseDTO> responseDTOS = listOf(
                new transactionResponseDTO(1L,"teste", 20, Types.RECEITA,"anyString()","2020-1-2"),
                new transactionResponseDTO(2L,"teste", 20, Types.RECEITA,"anyString()","2020-1-2")
        );
        when(service.getAll(null)).thenReturn(responseDTOS);
        mvc.perform(get("/transactions"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

    }

    @Test
    @DisplayName("Get /summary - retorna todas a transaction")
    void getSummary()throws Exception {
        summaryResponseDTO  responseDTO = new summaryResponseDTO(200);

        when(service.summary()).thenReturn(responseDTO);
        mvc.perform(get("/summary"))
                .andDo(print())
                .andExpect(status().isOk());

    }

    @Test
    void deleteTransactionById() throws Exception{

        doNothing().when(service).deleteById(anyLong());
        mvc.perform(delete("/transactions/1"))
                .andDo(print())
                .andExpect(status().isNoContent());
        verify(service).deleteById(anyLong());
    }
}