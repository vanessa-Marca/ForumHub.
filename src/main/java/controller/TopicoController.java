package controller;

public class TopicoController {
}

package com.liter.app.controller;

import com.liter.app.model.Topico;
import com.liter.app.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @PostMapping
    public ResponseEntity<Topico> criarTopico(@RequestBody @Valid Topico topico) {
        boolean existe = topicoRepository.existsByTituloAndMensagem(topico.getTitulo(), topico.getMensagem());
        if (existe) return ResponseEntity.status(HttpStatus.CONFLICT).build();

        Topico novo = topicoRepository.save(topico);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }
}
