package com.review.revisao.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.review.revisao.dto.UserRequestDto;
import com.review.revisao.infra.ControleDeExcecao;
import com.review.revisao.service.HelloWordService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith({MockitoExtension.class, OutputCaptureExtension.class})
class HelloWordControllerTest {

    @Mock
    HelloWordService helloWordService;

    @InjectMocks
    HelloWordController helloWordController;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(helloWordController)
                .setControllerAdvice(new ControleDeExcecao())
                .build();
    }

    @Test
    @DisplayName("Retorna saudação fixa")
    void deveRetornar200HelloWord() throws Exception {
        when(helloWordService.HelloWord("Usuario")).thenReturn("Hello! Usuario");

        mockMvc.perform(get("/hello-word"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello! Usuario"));

        verify(helloWordService, times(1)).HelloWord("Usuario");
    }

    @Test
    @DisplayName("Retorna saudação com o nome informado")
    void deveRetornar200HelloWordPost() throws Exception {
        UserRequestDto body = new UserRequestDto("Ana", "ana@example.com");
        when(helloWordService.HelloWord("Ana")).thenReturn("Hello! Ana");

        mockMvc.perform(post("/hello-word")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello! Ana"));

        verify(helloWordService, times(1)).HelloWord("Ana");
    }

    @Test
    @DisplayName("Retorna 400 quando o nome está em branco")
    void deveRetornar400QuandoNomeEmBranco() throws Exception {
        UserRequestDto body = new UserRequestDto(" ", "ana@example.com");

        mockMvc.perform(post("/hello-word")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nome").exists());

        verifyNoInteractions(helloWordService);
    }

    @Test
    @DisplayName("Retorna 400 quando o e-mail é inválido")
    void deveRetornar400QuandoEmailInvalido() throws Exception {
        UserRequestDto body = new UserRequestDto("Ana", "email-invalido");

        mockMvc.perform(post("/hello-word")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.email").exists());

        verifyNoInteractions(helloWordService);
    }

    @Test
    @DisplayName("Retorna 400 quando o JSON está malformado")
    void deveRetornar400QuandoJsonMalformado() throws Exception {
        mockMvc.perform(post("/hello-word")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{nome:"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Corpo da requisição inválido"));

        verifyNoInteractions(helloWordService);
    }

    @Test
    @DisplayName("Retorna 500 sem expor detalhes e registra erro inesperado")
    void deveRetornar500ERegistrarErroQuandoOcorreErroInesperado(CapturedOutput output) throws Exception {
        UserRequestDto body = new UserRequestDto("Ana", "ana@example.com");
        when(helloWordService.HelloWord("Ana")).thenThrow(new IllegalStateException("detalhe interno"));

        mockMvc.perform(post("/hello-word")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Erro inesperado"));

        assertThat(output)
                .contains("Erro inesperado ao processar requisição")
                .contains("IllegalStateException: detalhe interno");

        verify(helloWordService, times(1)).HelloWord("Ana");
    }
}
