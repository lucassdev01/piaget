package com.escola.piaget.Controller;


import com.escola.piaget.Service.AlunoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {


    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }




    @GetMapping
    public List<com.esccola.piaget.Models.Aluno> encontrarListadeAlunos(){
        return service.listaDeAlunos();
    }

   @PostMapping
    public com.esccola.piaget.Models.Aluno criarNovoAluno(@RequestBody com.esccola.piaget.Models.Aluno novoAluno){
        return service.salvaNovoAluno(novoAluno);
   }






}
