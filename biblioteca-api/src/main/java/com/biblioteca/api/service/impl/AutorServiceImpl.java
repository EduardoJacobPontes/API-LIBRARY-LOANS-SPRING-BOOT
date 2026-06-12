package com.biblioteca.api.service.impl;

import com.biblioteca.api.dto.AutorDTO;
import com.biblioteca.api.entity.Autor;
import com.biblioteca.api.exception.ResourceNotFoundException;
import com.biblioteca.api.mapper.AutorMapper;
import com.biblioteca.api.repository.AutorRepository;
import com.biblioteca.api.service.AutorService;
import com.biblioteca.api.strategy.AutorValidationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AutorServiceImpl implements AutorService {

    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;
    private final AutorValidationStrategy validationStrategy;

    @Override
    @Transactional
    public AutorDTO criar(AutorDTO dto) {
        validationStrategy.validate(dto);
        Autor autor = autorMapper.toEntity(dto);
        return autorMapper.toDTO(autorRepository.save(autor));
    }

    @Override
    public AutorDTO buscarPorId(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com id: " + id));
        return autorMapper.toDTO(autor);
    }

    @Override
    public List<AutorDTO> listarTodos() {
        return autorRepository.findAll().stream()
                .map(autorMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AutorDTO atualizar(Long id, AutorDTO dto) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com id: " + id));
        autorMapper.atualizarEntidade(dto, autor);
        return autorMapper.toDTO(autorRepository.save(autor));
    }

    @Override
    @Transactional
    public void deletar(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com id: " + id));
        autorRepository.delete(autor);
    }

}
