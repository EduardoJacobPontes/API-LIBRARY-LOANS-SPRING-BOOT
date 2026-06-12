package com.biblioteca.api.service;

import com.biblioteca.api.dto.LivroDTO;
import java.util.List;

public interface LivroService {

    LivroDTO criar(LivroDTO dto);

    LivroDTO buscarPorId(Long id);

    List<LivroDTO> listarTodos();

    LivroDTO atualizar(Long id, LivroDTO dto);

    void deletar(Long id);

}
