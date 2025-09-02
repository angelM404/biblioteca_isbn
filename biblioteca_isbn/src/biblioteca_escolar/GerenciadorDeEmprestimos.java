package biblioteca_escolar;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GerenciadorDeEmprestimos {
    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Emprestimo> emprestimos;
    
    private static final double MULTA_DIARIA = 2.00;

    public GerenciadorDeEmprestimos(ArrayList<Livro> livros, ArrayList<Usuario> usuarios, ArrayList<Emprestimo> emprestimos) {
        this.livros = livros;
        this.usuarios = usuarios;
        this.emprestimos = emprestimos;
    }
    //Dias limite de devolução diferentes para alunos e professores
    public void emprestarLivro(int indiceLivro, Usuario usuarioLogado) {
        if (indiceLivro < 0 || indiceLivro >= livros.size()) {
             System.out.println("Erro: Índice de livro inválido.");
             return;
        }

        for (Emprestimo e : emprestimos) {
            if (e.indiceLivro == indiceLivro && e.usuario.credencial.nomeUsuario.equals(usuarioLogado.credencial.nomeUsuario)) {
                System.out.println("Erro: O usuário " + usuarioLogado.nome + " já possui um empréstimo ativo deste livro.");
                return;
            }
        }

        LocalDate dataEmprestimo = LocalDate.now();
        LocalDate dataDevolucaoPrevista;
        
        if (usuarioLogado.tipo.equals("professor")) {
            dataDevolucaoPrevista = dataEmprestimo.plusDays(15);
        } else {
            dataDevolucaoPrevista = dataEmprestimo.plusDays(7);
        }

        emprestimos.add(new Emprestimo(indiceLivro, usuarioLogado, dataEmprestimo, dataDevolucaoPrevista));
        System.out.println("Livro \"" + livros.get(indiceLivro).titulo + "\" emprestado para " + usuarioLogado.nome + ".");
        System.out.println("Data de devolução prevista: " + dataDevolucaoPrevista);
    }
    
    
    public void devolverLivro(int indiceEmprestimo, Usuario usuarioLogado) {
        if (indiceEmprestimo < 0 || indiceEmprestimo >= emprestimos.size()) {
            System.out.println("Erro: Índice de empréstimo inválido.");
            return;
        }
        
        Emprestimo emprestimo = emprestimos.get(indiceEmprestimo);
        
        if (!emprestimo.usuario.credencial.nomeUsuario.equals(usuarioLogado.credencial.nomeUsuario)) {
            System.out.println("Erro: Você só pode devolver livros que você mesmo emprestou.");
            return;
        }
        //Calculo da multa
        double multa = calcularMulta(emprestimo);
        if (multa > 0) {
            System.out.printf("Multa de R$ %.2f a ser paga pela devolução em atraso.\n", multa);
        }
        
        System.out.println("Livro \"" + livros.get(emprestimo.indiceLivro).titulo + "\" devolvido com sucesso por " + emprestimo.usuario.nome + ".");
        emprestimos.remove(indiceEmprestimo);
    }

    public double calcularMulta(Emprestimo emprestimo) {
        LocalDate hoje = LocalDate.now();
        
        if (hoje.isAfter(emprestimo.dataDevolucaoPrevista)) {
            long diasAtraso = ChronoUnit.DAYS.between(emprestimo.dataDevolucaoPrevista, hoje);
            return diasAtraso * MULTA_DIARIA;
        }
        return 0.0;
    }
    
    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    //Geração de relatorios
    public Map<Integer, Integer> getRelatorioMaisEmprestados() {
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
        
        return contagemEmprestimos;
    }
}