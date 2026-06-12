package com.biblioteca.api.service.impl;

import com.biblioteca.api.dto.CategoriaDTO;
import com.biblioteca.api.entity.Categoria;
import com.biblioteca.api.exception.ResourceNotFoundException;
import com.biblioteca.api.mapper.CategoriaMapper;
import com.biblioteca.api.repository.CategoriaRepository;
import com.biblioteca.api.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    @Override
    @Transactional
    public CategoriaDTO criar(CategoriaDTO dto) {
        if (categoriaRepository.existsByNome(dto.getNome())) {
            throw new IllegalArgumentException("Já existe uma categoria cadastrada com o nome: " + dto.getNome());
        }
        Categoria categoria = categoriaMapper.toEntity(dto);
        return categoriaMapper.toDTO(categoriaRepository.save(categoria));
    }

    @Override
    public CategoriaDTO buscarPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + id));
        return categoriaMapper.toDTO(categoria);
    }

    @Override
    public List<CategoriaDTO> listarTodos() {
        return categoriaRepository.findAll().stream()
                .map(categoriaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CategoriaDTO atualizar(Long id, CategoriaDTO dto) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + id));
        categoriaMapper.atualizarEntidade(dto, categoria);
        return categoriaMapper.toDTO(categoriaRepository.save(categoria));
    }

    @Override
    @Transactional
    public void deletar(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + id));
        categoriaRepository.delete(categoria);
    }

}
