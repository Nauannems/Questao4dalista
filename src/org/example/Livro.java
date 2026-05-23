package org.example;

public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private  boolean emprestado;

    public Livro(int id, String titulo, String autor) { // os atributos do livro
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.emprestado = false;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public void setEmprestado(boolean emprestado) {
        this.emprestado = emprestado;
    }


    @Override // metodo responsavel de mostra as informacoes dos livros
    public String toString(){
        return "Livro" + "id= " + id + " , titulo " + titulo + " , autor= " + autor +  " , emprestado= " + emprestado;
        }
    }


