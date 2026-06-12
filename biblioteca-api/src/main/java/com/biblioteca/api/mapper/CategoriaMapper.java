package com.biblioteca.api.mapper;

import com.biblioteca.api.dto.CategoriaDTO;
import com.biblioteca.api.entity.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {

    public CategoriaDTO toDTO(Categoria categoria) {
        return CategoriaDTO.builder()
                .id(categoria.getId())
                .nome(categoria.getNome())
                .descricao(categoria.getDescricao())
                .build();
    }

    public Categoria toEntity(CategoriaDTO dto) {
        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());
        return categoria;
    }

    public void atualizarEntidade(CategoriaDTO dto, Categoria categoria) {
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());
    }

}
