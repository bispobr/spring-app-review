package com.review.revisao.controller;

import com.review.revisao.dto.UserRequestDto;
import com.review.revisao.service.HelloWordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/hello-word")
public class HelloWordController {

    @Autowired
    private HelloWordService helloWordService;

    @GetMapping
    @Operation(description = "Retorna uma saudação fixa.")
    @ApiResponse(responseCode = "200", description = "Saudação retornada com sucesso.")
    @ApiResponse(responseCode = "500", description = "Erro interno.")
    public String helloWord() {
        log.info("Solicitação de saudação GET recebida");
        return helloWordService.HelloWord("Usuario");
    }

    @PostMapping
    @Operation(description = "Valida os dados recebidos e retorna uma saudação com o nome informado. O e-mail é utilizado somente para validação.")
    @ApiResponse(responseCode = "200", description = "Saudação retornada com sucesso.")
    @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos.")
    @ApiResponse(responseCode = "500", description = "Erro interno.")
    public String helloWordPost(@Valid @RequestBody UserRequestDto body) {
        log.info("Solicitação de saudação POST recebida");
        return helloWordService.HelloWord(body.nome());
    }
}
