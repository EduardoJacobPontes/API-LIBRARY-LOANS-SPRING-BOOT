package com.biblioteca.api.mapper;

import com.biblioteca.api.dto.AutorDTO;
import com.biblioteca.api.entity.Autor;
import org.springframework.stereotype.Component;

// Cumpre os padrões de Clean Code (Separação entre Entidade de Banco e DTO de Exposição)
@Component
public class AutorMapper {

    public AutorDTO toDTO(Autor autor) {
        return AutorDTO.builder()
                .id(autor.getId())
                .nome(autor.getNome())
                .nacionalidade(autor.getNacionalidade())
                .dataNascimento(autor.getDataNascimento())
                .build();
    }

    public Autor toEntity(AutorDTO dto) {
        Autor autor = new Autor();
        autor.setNome(dto.getNome());
        autor.setNacionalidade(dto.getNacionalidade());
        autor.setDataNascimento(dto.getDataNascimento());
        return autor;
    }

    public void atualizarEntidade(AutorDTO dto, Autor autor) {
        autor.setNome(dto.getNome());
        autor.setNacionalidade(dto.getNacionalidade());
        autor.setDataNascimento(dto.getDataNascimento());
    }

}
