package com.escola.piaget.Service;



import com.escola.piaget.Repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public List<com.esccola.piaget.Models.Aluno> listaDeAlunos(){
        return repository.findAll();
    }

    public com.esccola.piaget.Models.Aluno salvaNovoAluno(com.esccola.piaget.Models.Aluno dadosAluno){
        return repository.save(dadosAluno);
    }

    public void excluirAluno(Long id){
        repository.deleteById(id);
    }

    public com.esccola.piaget.Models.Aluno buscaAlunoId (Long id){
        return repository.findById(id).orElse(null);
    }
}
