package com.cefet.ds_guia12.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cefet.ds_guia12.dto.PessoaDTO;
import com.cefet.ds_guia12.entity.Pessoa;
import com.cefet.ds_guia12.repositories.PessoaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public List<PessoaDTO> findAll() {
        List<Pessoa> lista = pessoaRepository.findAll();
        return lista.stream().map(PessoaDTO::new).toList();
    }

    public PessoaDTO findById(Long id) {
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pessoa não encontrada com ID: " + id));
        return new PessoaDTO(pessoa);
    }

    public PessoaDTO insert(PessoaDTO dto) {
        if (pessoaRepository.existsByCpfOrEmail(dto.getCpf(), dto.getEmail())) {
            throw new IllegalArgumentException("CPF ou Email já cadastrado");
        }

        Pessoa pessoa = new Pessoa();
        pessoa.setNome(dto.getNome());
        pessoa.setCpf(dto.getCpf());
        pessoa.setEmail(dto.getEmail());
        pessoa.setCidade(dto.getCidade());

        Pessoa salva = pessoaRepository.save(pessoa);
        return new PessoaDTO(salva);
    }

    public PessoaDTO update(Long id, PessoaDTO dto) {
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pessoa não encontrada com ID: " + id));

        pessoa.setNome(dto.getNome());
        pessoa.setEmail(dto.getEmail());
        pessoa.setCidade(dto.getCidade());

        Pessoa atualizada = pessoaRepository.save(pessoa);
        return new PessoaDTO(atualizada);
    }

    public void delete(Long id) {
        if (!pessoaRepository.existsById(id)) {
            throw new EntityNotFoundException("Pessoa não encontrada com ID: " + id);
        }
        pessoaRepository.deleteById(id);
    }
}