package biblioteca_escolar;

import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;
import java.util.Collections;
import java.util.Comparator;

public class BibliotecaView {
    private Scanner sc;

    public BibliotecaView() {
        this.sc = new Scanner(System.in);
    }
    
    public int exibirMenuPrincipal(Usuario usuarioLogado) {
        System.out.println("\n===== Menu da Biblioteca =====");
        if (usuarioLogado != null) {
            System.out.println("Usuário logado: " + usuarioLogado.nome + " (" + usuarioLogado.tipo + ")");
        } else {
            System.out.println("Nenhum usuário logado.");
        }
        System.out.println("1. Login");
        System.out.println("2. Logout");
        System.out.println("3. Cadastrar Livro");
        System.out.println("4. Cadastrar Usuário");
        System.out.println("5. Listar Livros");
        System.out.println("6. Emprestar Livro");
        System.out.println("7. Devolver Livro");
        System.out.println("8. Listar Empréstimos");
        System.out.println("9. Gerar Relatório de Livros Mais Emprestados");
        System.out.println("10. Sair");
        System.out.print("Escolha uma opção: ");
        
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    public String pedirLoginUsuario() {
        System.out.println("1. Login como Aluno");
        System.out.println("2. Login como Professor");
        System.out.print("Escolha o tipo de login: ");
        return sc.nextLine();
    }
    
    public String pedirDadosLogin(String tipoUsuario) {
        System.out.println("\n--- Login de " + tipoUsuario + " ---");
        if (tipoUsuario.equals("Aluno")) {
            System.out.print("RA: ");
        } else {
            System.out.print("Nome de usuário: ");
        }
        return sc.nextLine();
    }
    
    public String pedirSenha() {
        System.out.print("Senha: ");
        return sc.nextLine();
    }
    
    public int pedirIndiceLivro() {
        System.out.print("Digite o índice do livro a ser emprestado: ");
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    public int pedirIndiceEmprestimo() {
        System.out.print("Digite o índice do empréstimo a ser devolvido: ");
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String pedirTipoUsuario() {
        System.out.println("Tipo de usuário:");
        System.out.println("1. Aluno");
        System.out.println("2. Professor");
        System.out.print("Escolha uma opção: ");
        return sc.nextLine();
    }
    
    public String pedirNomeUsuario() {
        System.out.print("Nome completo: ");
        return sc.nextLine();
    }

    public String pedirLogin(String tipo) {
        if (tipo.equals("aluno")) {
            System.out.print("RA do aluno: ");
        } else {
            System.out.print("Nome de usuário para login: ");
        }
        return sc.nextLine();
    }

    public String pedirTituloLivro() {
        System.out.print("Título: ");
        return sc.nextLine();
    }

    public String pedirAutorLivro() {
        System.out.print("Autor: ");
        return sc.nextLine();
    }
    
    public String pedirIsbnLivro() {
        System.out.print("ISBN (10 ou 13 dígitos): ");
        return sc.nextLine();
    }
    
    public String pedirEdicaoLivro() {
        System.out.print("Edição: ");
        return sc.nextLine();
    }
    
    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void listarLivros(ArrayList<Livro> livros) {
        System.out.println("\n--- Lista de livros disponíveis ---");
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            System.out.println(i + " - " + livro.titulo + " | Autor: " + livro.autor +
                               " | ISBN: " + livro.isbn + " | Edição: " + livro.edicao);
        }
    }

    public void listarEmprestimos(ArrayList<Emprestimo> emprestimos, GerenciadorDeEmprestimos gerenciador, ArrayList<Livro> livros) {
        System.out.println("\n--- Empréstimos realizados ---");
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo realizado.");
            return;
        }
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo e = emprestimos.get(i);
            double multa = gerenciador.calcularMulta(e);
            
            System.out.print(i + ". Livro: " + livros.get(e.indiceLivro).titulo +
                             " | Usuário: " + e.usuario.nome + " (" + e.usuario.tipo + ")" +
                             " | Devolução Prevista: " + e.dataDevolucaoPrevista);
            
            if (multa > 0) {
                System.out.printf(" | MULTA: R$ %.2f (%.0f dia(s) de atraso)\n", multa, multa / 2.00);
            } else {
                System.out.println(" | Status: Dentro do prazo");
            }
        }
    }

    public void listarRelatorioMaisEmprestados(Map<Integer, Integer> contagemEmprestimos, ArrayList<Livro> livros) {
        System.out.println("\n--- Relatório de Livros Mais Emprestados (Mês Atual) ---");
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
}