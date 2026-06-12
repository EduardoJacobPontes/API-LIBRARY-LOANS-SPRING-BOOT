package com.biblioteca.api.strategy;

import com.biblioteca.api.dto.AutorDTO;
import com.biblioteca.api.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AutorValidationStrategy implements ValidationStrategy<AutorDTO> {

    private final AutorRepository autorRepository;

    @Override
    public void validate(AutorDTO dto) {
        if (autorRepository.existsByNome(dto.getNome())) {
            throw new IllegalArgumentException("Já existe um autor cadastrado com o nome: " + dto.getNome());
        }
    }

}
