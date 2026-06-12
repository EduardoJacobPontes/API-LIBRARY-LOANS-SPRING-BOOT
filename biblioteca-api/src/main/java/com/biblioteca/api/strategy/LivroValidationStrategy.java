package com.biblioteca.api.strategy;

import com.biblioteca.api.dto.LivroDTO;
import com.biblioteca.api.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LivroValidationStrategy implements ValidationStrategy<LivroDTO> {

    private final LivroRepository livroRepository;

    @Override
    public void validate(LivroDTO dto) {
        if (livroRepository.existsByIsbn(dto.getIsbn())) {
            throw new IllegalArgumentException("Já existe um livro cadastrado com o ISBN: " + dto.getIsbn());
        }
    }

}
