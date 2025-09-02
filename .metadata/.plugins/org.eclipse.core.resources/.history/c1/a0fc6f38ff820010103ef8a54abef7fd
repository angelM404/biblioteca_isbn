package biblioteca_escolar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Livro {
    String titulo;
    String autor;
    String isbn;
    String edicao;

    Livro(String titulo, String autor, String isbn, String edicao) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.edicao = edicao;
    }
}

class Usuario {
    String nome;
    String tipo;
    
    Usuario(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }
}

class Emprestimo {
    int indiceLivro;
    Usuario usuario;
    LocalDate dataEmprestimo;
    LocalDate dataDevolucaoPrevista;

    Emprestimo(int indiceLivro, Usuario usuario, LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista) {
        this.indiceLivro = indiceLivro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }
}

public class biblioteca {
    static ArrayList<Livro> livros = new ArrayList<>();
    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    
    static GerenciadorDeLivros gerenciadorDeLivros = new GerenciadorDeLivros(livros);
    
    static final double MULTA_DIARIA = 2.00;

    public static void cadastrarUsuario(String nome, String tipo) {
        usuarios.add(new Usuario(nome, tipo));
        System.out.println("Usuário " + nome + " (" + tipo + ") cadastrado com sucesso!");
    }

    public static void emprestarLivro(int indiceLivro, String nomeUsuario) {
        Usuario usuario = null;
        for (Usuario u : usuarios) {
            if (u.nome.equals(nomeUsuario)) {
                usuario = u;
                break;
            }
        }

        if (usuario == null) {
            System.out.println("Erro: Usuário " + nomeUsuario + " não encontrado.");
            return;
        }

        if (indiceLivro < 0 || indiceLivro >= livros.size()) {
             System.out.println("Erro: Índice de livro inválido.");
             return;
        }

        for (Emprestimo e : emprestimos) {
            if (e.indiceLivro == indiceLivro && e.usuario.nome.equals(nomeUsuario)) {
                System.out.println("Erro: O usuário " + nomeUsuario + " já possui um empréstimo ativo deste livro.");
                return;
            }
        }

        LocalDate dataEmprestimo = LocalDate.now();
        LocalDate dataDevolucaoPrevista;
        
        if (usuario.tipo.equals("professor")) {
            dataDevolucaoPrevista = dataEmprestimo.plusDays(15);
        } else {
            dataDevolucaoPrevista = dataEmprestimo.plusDays(7);
        }

        emprestimos.add(new Emprestimo(indiceLivro, usuario, dataEmprestimo, dataDevolucaoPrevista));
        System.out.println("Livro \"" + livros.get(indiceLivro).titulo + "\" emprestado para " + usuario.nome + ".");
        System.out.println("Data de devolução prevista: " + dataDevolucaoPrevista);
    }
    
    public static double calcularMulta(Emprestimo emprestimo) {
        LocalDate hoje = LocalDate.now();
        
        if (hoje.isAfter(emprestimo.dataDevolucaoPrevista)) {
            long diasAtraso = ChronoUnit.DAYS.between(emprestimo.dataDevolucaoPrevista, hoje);
            return diasAtraso * MULTA_DIARIA;
        }
        
        return 0.0;
    }

    public static void listarEmprestimos() {
        System.out.println("\n--- Empréstimos realizados ---");
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo realizado.");
            return;
        }
        for (Emprestimo e : emprestimos) {
            double multa = calcularMulta(e);
            
            System.out.print("Livro: " + livros.get(e.indiceLivro).titulo +
                             " | Usuário: " + e.usuario.nome + " (" + e.usuario.tipo + ")" +
                             " | Devolução Prevista: " + e.dataDevolucaoPrevista);
            
            if (multa > 0) {
                System.out.printf(" | MULTA: R$ %.2f (%.0f dia(s) de atraso)\n", multa, multa / MULTA_DIARIA);
            } else {
                System.out.println(" | Status: Dentro do prazo");
            }
        }
    }

    public static void relatorioLivrosMaisEmprestados() {
        System.out.println("\n--- Relatório de Livros Mais Emprestados (Mês Atual) ---");
        
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado neste mês.");
            return;
        }

        LocalDate hoje = LocalDate.now();
        int mesAtual = hoje.getMonthValue();
        int anoAtual = hoje.getYear();

        Map<Integer, Integer> contagemEmprestimos = new HashMap<>();

        for (Emprestimo e : emprestimos) {
            if (e.dataEmprestimo.getMonthValue() == mesAtual && e.dataEmprestimo.getYear() == anoAtual) {
                int indiceLivro = e.indiceLivro;
                contagemEmprestimos.put(indiceLivro, contagemEmprestimos.getOrDefault(indiceLivro, 0) + 1);
            }
        }
        
        if (contagemEmprestimos.isEmpty()) {
             System.out.println("Nenhum empréstimo registrado neste mês.");
             return;
        }

        ArrayList<Map.Entry<Integer, Integer>> listaOrdenada = new ArrayList<>(contagemEmprestimos.entrySet());
        
        Collections.sort(listaOrdenada, new Comparator<Map.Entry<Integer, Integer>>() {
            @Override
            public int compare(Map.Entry<Integer, Integer> e1, Map.Entry<Integer, Integer> e2) {
                return e2.getValue().compareTo(e1.getValue());
            }
        });
        
        int rank = 1;
        for (Map.Entry<Integer, Integer> entry : listaOrdenada) {
            Livro livro = livros.get(entry.getKey());
            System.out.println(rank + ". " + livro.titulo + " | Empréstimos: " + entry.getValue());
            rank++;
        }
    }

    public static void menuCadastrarLivro(Scanner sc) {
        System.out.println("\n--- Cadastro de Novo Livro ---");
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        
        String isbn;
        do {
            System.out.print("ISBN (10 ou 13 dígitos): ");
            isbn = sc.nextLine();
            
            if (!gerenciadorDeLivros.isValidISBN(isbn)) {
                System.out.println("Erro: O ISBN informado não é válido. Tente novamente.");
            }
        } while (!gerenciadorDeLivros.isValidISBN(isbn));
        
        System.out.print("Edição: ");
        String edicao = sc.nextLine();
        
        gerenciadorDeLivros.cadastrarLivro(titulo, autor, isbn, edicao);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        cadastrarUsuario("João", "aluno");
        cadastrarUsuario("Maria", "professor");
        gerenciadorDeLivros.cadastrarLivro("A Arte da Guerra", "Sun Tzu", "978-8573262961", "1ª Edição");
        gerenciadorDeLivros.cadastrarLivro("1984", "George Orwell", "978-8535914849", "Edição Especial");
        
        emprestarLivro(0, "João");
        emprestarLivro(0, "Maria");
        emprestarLivro(1, "João");
        
        do {
            System.out.println("\n===== Menu da Biblioteca =====");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Listar Livros");
            System.out.println("3. Emprestar Livro");
            System.out.println("4. Listar Empréstimos");
            System.out.println("5. Gerar Relatório de Livros Mais Emprestados");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");
            
            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1:
                    menuCadastrarLivro(sc);
                    break;
                case 2:
                    gerenciadorDeLivros.listarLivros();
                    break;
                case 3:
                    System.out.print("Digite o índice do livro a ser emprestado: ");
                    try {
                        int indiceLivro = Integer.parseInt(sc.nextLine());
                        System.out.print("Digite o nome do usuário: ");
                        String nomeUsuario = sc.nextLine();
                        emprestarLivro(indiceLivro, nomeUsuario);
                    } catch (NumberFormatException | IndexOutOfBoundsException e) {
                        System.out.println("Erro: Entrada inválida. Verifique o índice do livro.");
                    }
                    break;
                case 4:
                    listarEmprestimos();
                    break;
                case 5:
                    relatorioLivrosMaisEmprestados();
                    break;
                case 6:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 6);

        sc.close();
    }
}