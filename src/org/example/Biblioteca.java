package org.example;

import java.util.ArrayList;

public class Biblioteca { // classe que vai representa o gerenciamento dos livros

    private ArrayList<Livro> livros; // lista de armazena os livros

    private final int limite = 150; // limite maximo na biblioteca

    public Biblioteca() {
        livros = new ArrayList<>();
    }

    public void adicionarLivre(Livro livre) throws LimiteAcervo { // vai adiciona livros na biblioteca
        if (livros.size() >= limite) {
            throw new LimiteAcervo("o limite maximo fo atingido ");
        }
        livros.add(livre);
        System.out.println("o livro  foi adicionado com sucesso ");
    }

    public Livro buscarlivro(int id) throws LivronaoEncontrado { // busca o livro pelo id

        for (Livro livro : livros) {
            if (livro.getId() == id) {
                return livro;
            }
        }
        throw new LivronaoEncontrado(" o livro nao foi encontrado");
    }

    public void emprestarlivro(int id) throws LivronaoEncontrado,EmprestimoInvalido{ // metodo para empresta os livros

        Livro livro = buscarlivro(id);
        if (livro.isEmprestado()){
            throw new EmprestimoInvalido(" o livro ja esta sendo emprestado");
        }
        livro.setEmprestado(true);
        System.out.println(" o livro ja foi emprestado");
    }

        public void devolverlivro ( int id) throws LivronaoEncontrado { // metodo para devolver  os livros

            Livro livro = buscarlivro(id);
            livro.setEmprestado(false);

            System.out.println("o livro foi devolvido ");

        }
    }

