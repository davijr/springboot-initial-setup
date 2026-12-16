package com.exemplo.springinitialsetup.domain.model;

/**
 * Critérios de busca de pessoas. Campos nulos ou em branco são ignorados.
 * A comparação é "contém", sem diferenciar maiúsculas de minúsculas.
 */
public record PersonFilter(String name, String email) {
}
