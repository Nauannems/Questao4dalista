package org.example;
// exessao para o limite de acesso
public class LimiteAcervo extends Exception {
    public LimiteAcervo(String message) {
      super(message);
    }
}
