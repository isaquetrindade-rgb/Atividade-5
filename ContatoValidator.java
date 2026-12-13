package com.example.atv05;

public class ContatoValidator {
    public static void validar(String nome, String telefone) throws Validar {
        if (nome == null || nome.trim().isEmpty()) {
            throw new Validar("Informe o nome do contato.");
        }
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new Validar("Informe o telefone do contato.");
        }
    }
}