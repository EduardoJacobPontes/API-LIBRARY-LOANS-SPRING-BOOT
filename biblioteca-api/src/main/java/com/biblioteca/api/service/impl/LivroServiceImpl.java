package com.biblioteca.api.service.impl;

import com.biblioteca.api.dto.LivroDTO;
import com.biblioteca.api.entity.Autor;
import com.biblioteca.api.entity.Categoria;
import com.biblioteca.api.entity.Livro;
import com.biblioteca.api.exception.ResourceNotFoundException;
import com.biblioteca.api.mapper.LivroMapper;
import com.biblioteca.api.repository.AutorRepository;
import com.biblioteca.api.repository.CategoriaRepository;
import com.biblioteca.api.repository.LivroRepository;
import com.biblioteca.api.service.LivroService;
import com.biblioteca.api.strategy.LivroValidationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LivroServiceImpl implements LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;
    private final LivroMapper livroMapper;
    private final LivroValidationStrategy validationStrategy;

    @Override
    @Transactional
    public LivroDTO criar(LivroDTO dto) {
        validationStrategy.validate(dto);

        List<Autor> autores = autorRepository.findAllById(dto.getAutoresIds());
        if (autores.isEmpty() || autores.size() != dto.getAutoresIds().size()) {
            throw new ResourceNotFoundException("Um ou mais autores não foram encontrados");
        }

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + dto.getCategoriaId()));

        Livro livro = livroMapper.toEntity(dto);
        livro.setAutores(autores);
        livro.setCategoria(categoria);

        return livroMapper.toDTO(livroRepository.save(livro));
    }

    @Override
    public LivroDTO buscarPorId(Long id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado com id: " + id));
        return livroMapper.toDTO(livro);
    }

    @Override
    public List<LivroDTO> listarTodos() {
        return livroRepository.findAll().stream()
                .map(livroMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public LivroDTO atualizar(Long id, LivroDTO dto) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado com id: " + id));

        List<Autor> autores = autorRepository.findAllById(dto.getAutoresIds());
        if (autores.isEmpty() || autores.size() != dto.getAutoresIds().size()) {
            throw new ResourceNotFoundException("Um ou mais autores não foram encontrados");
        }

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + dto.getCategoriaId()));

        livro.setTitulo(dto.getTitulo());
        livro.setIsbn(dto.getIsbn());
        livro.setAnoPublicacao(dto.getAnoPublicacao());
        livro.setAutores(autores);
        livro.setCategoria(categoria);

        return livroMapper.toDTO(livroRepository.save(livro));
    }

    @Override
    @Transactional
    public void deletar(Long id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado com id: " + id));
        livroRepository.delete(livro);
    }
}