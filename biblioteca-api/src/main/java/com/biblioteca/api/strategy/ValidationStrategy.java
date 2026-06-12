package com.biblioteca.api.strategy;

// Design Pattern 1: Strategy Pattern (Solicitado nas regras de padrões do AP2)
public interface ValidationStrategy<T> {

    void validate(T dto);

}
