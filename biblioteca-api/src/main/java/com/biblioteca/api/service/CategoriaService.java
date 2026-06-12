package com.biblioteca.api.service;

import com.biblioteca.api.dto.CategoriaDTO;
import java.util.List;

public interface CategoriaService {

    CategoriaDTO criar(CategoriaDTO dto);

    CategoriaDTO buscarPorId(Long id);

    List<CategoriaDTO> listarTodos();

    CategoriaDTO atualizar(Long id, CategoriaDTO dto);

    void deletar(Long id);

}
