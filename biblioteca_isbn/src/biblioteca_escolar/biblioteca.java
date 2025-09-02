package biblioteca_escolar;

class Credencial {
    String nomeUsuario;
    String senha;

    Credencial(String nomeUsuario, String senha) {
        this.nomeUsuario = nomeUsuario;
        this.senha = senha;
    }
}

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
    Credencial credencial;
    
    Usuario(String nome, String tipo, String login, String senha) {
        this.nome = nome;
        this.tipo = tipo;
        this.credencial = new Credencial(login, senha);
    }
}

class Emprestimo {
    int indiceLivro;
    Usuario usuario;
    java.time.LocalDate dataEmprestimo;
    java.time.LocalDate dataDevolucaoPrevista;

    Emprestimo(int indiceLivro, Usuario usuario, java.time.LocalDate dataEmprestimo, java.time.LocalDate dataDevolucaoPrevista) {
        this.indiceLivro = indiceLivro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }
}

public class biblioteca {
    public static void main(String[] args) {
        BibliotecaController controller = new BibliotecaController();
        controller.iniciar();
    }
}