package com.biblioteca.api.mapper;

import com.biblioteca.api.dto.LivroDTO;
import com.biblioteca.api.entity.Livro;
import com.biblioteca.api.entity.Autor;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class LivroMapper {

    public LivroDTO toDTO(Livro livro) {
        return LivroDTO.builder()
                .id(livro.getId())
                .titulo(livro.getTitulo())
                .isbn(livro.getIsbn())
                .anoPublicacao(livro.getAnoPublicacao())
                .autoresIds(livro.getAutores().stream().map(Autor::getId).collect(Collectors.toList()))
                .categoriaId(livro.getCategoria().getId())
                .nomeCategoria(livro.getCategoria().getNome())
                .build();
    }

    public Livro toEntity(LivroDTO dto) {
        Livro livro = new Livro();
        livro.setTitulo(dto.getTitulo());
        livro.setIsbn(dto.getIsbn());
        livro.setAnoPublicacao(dto.getAnoPublicacao());
        return livro;
    }
}