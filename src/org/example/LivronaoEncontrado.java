package org.example;
 // excepction para livros nao encontrado
public class LivronaoEncontrado extends Exception {
    public LivronaoEncontrado(String message) {
        super(message);
    }
}
