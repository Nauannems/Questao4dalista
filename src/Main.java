import org.example.*;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca(); // criamos a classe biblioteca
        Scanner scanner = new Scanner(System.in); //para ler os dados
//adiciona livros na biblioteca
        try {
            biblioteca.adicionarLivre( new Livro(1, "pequeno principe","Antonie de Saint"));
            biblioteca.adicionarLivre(new Livro(2, " Autobiografia", "Nauanne Marinho"));
            biblioteca.adicionarLivre(new Livro(3, "Dom Quixote", "Miguel de Cervantes"));
        }
        catch (LimiteAcervo e){ // caso ultrapasse o limite de livros
            System.out.println("deu erro " + e.getMessage());
        }
// manu
        boolean rodando = true;
        while (rodando){ // contra o funcionamento do menu
            System.out.println(" ------- BIOBLIOTECH ----------");
            System.out.println(" 1 - buscar o livro ");
            System.out.println(" 2 - empresta o livro ");
            System.out.println(" 3 - devolver o livro ");
            System.out.println(" 4- sair ");
            System.out.println(" escolha um ");

            int opcao = scanner.nextInt(); // recebe a opçao escolhida

            switch (opcao){
                case 1: // buscar o livro , mostra  o livro encontrado e caso o livro nao exista
                    System.out.println(" digite o id do livro que voce quer ");
                    int idbuscar = scanner.nextInt();
                    try
                        {
                            Livro livro = biblioteca.buscarlivro(idbuscar);
                            System.out.println(" o livro foi encontrado " + livro);
                        } catch(LivronaoEncontrado e ){
                            System.out.println(" dando erro " + e.getMessage());
                        } finally {
                            System.out.println(" a sessao foi finalizada ");
                        }
                        break;

                        case 2: // empresta o livro e para caso ocorra erro
                            System.out.print("digite o id do livro que vc quer  ");
                            int idEmprestimo = scanner.nextInt();
                            try {
                                biblioteca.emprestarlivro(idEmprestimo);
                            } catch (LivronaoEncontrado | EmprestimoInvalido e) {
                                System.out.println(" esta dando erro " + e.getMessage());
                            } finally {
                                System.out.println(" a sessao foi finaliza ");
                            }
                            break;

                        case 3: // devolver o livro, e caso o livro no exista
                            System.out.print(" digite o id do livro que voce quer  ");
                            int idDevolucao = scanner.nextInt();
                            try {
                                biblioteca.devolverlivro(idDevolucao);
                            } catch (LivronaoEncontrado e) {
                                System.out.println(" esta dando erro  " + e.getMessage());
                            } finally {
                                System.out.println("sua sessao foi finaliza ");
                            }
                            break;

                        case 4: // vai encerra a sessao
                            rodando = false;
                            System.out.println("o sistema esta encerando");
                            break;

                        default: // opacao invalida
                            System.out.println(" esta opcao esta invalida ");
                    }
            }
            scanner.close(); // fecha
    }
}