package com.review.revisao;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class RevisaoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void recursoActuatorNaoExpostoRetorna404() throws Exception {
        mockMvc.perform(get("/actuator/env"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Recurso não encontrado"));
    }

    @Test
    void valoresRejeitadosNaoSaoRegistradosNosLogs(CapturedOutput output) throws Exception {
        // Valor deliberadamente inválido para acionar também a validação @Email.
        String emailRejeitado = "EMAIL_PRIVADO_TESTE_92831";
        String requestBody = """
                {
                  "nome": "%s",
                  "email": "%s"
                }
                """.formatted(" ", emailRejeitado);

        mockMvc.perform(post("/hello-word")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nome").exists())
                .andExpect(jsonPath("$.email").exists());

        assertThat(output)
                .doesNotContain("rejected value")
                .doesNotContain("rejectedValue")
                .doesNotContain("rejected_value")
                .doesNotContain(" ")
                .doesNotContain(emailRejeitado);
    }
}
