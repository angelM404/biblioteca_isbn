package biblioteca_escolar;

import java.util.ArrayList;

public class BibliotecaController {
   
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    
    private GerenciadorDeLivros gerenciadorDeLivros = new GerenciadorDeLivros(livros);
    private GerenciadorDeEmprestimos gerenciadorDeEmprestimos = new GerenciadorDeEmprestimos(livros, usuarios, emprestimos);

    private BibliotecaView view = new BibliotecaView();
    
    private Usuario usuarioLogado = null;
    
    //Apenas uma demonstração de cadastro de usuarios e livros
    //Os alunos possuem nome, RA e senha
    //Os professores possuem nome, usuario e senha
    public BibliotecaController() {
        cadastrarUsuario("João", "aluno", "123456", "senha123");
        cadastrarUsuario("Maria", "professor", "profmaria", "senha456");
        
        gerenciadorDeLivros.cadastrarLivro("A Arte da Guerra", "Sun Tzu", "978-8573262961", "1ª Edição");
        gerenciadorDeLivros.cadastrarLivro("1984", "George Orwell", "978-8535914849", "Edição Especial");
    }
    
    //Opções do menu
    public void iniciar() {
        int opcao;
        do {
            opcao = view.exibirMenuPrincipal(usuarioLogado);
            switch (opcao) {
                case 1:
                    menuLogin();
                    break;
                case 2:
                    logout();
                    break;
                case 3:
                    menuCadastrarLivro();
                    break;
                case 4:
                    menuCadastrarUsuario();
                    break;
                case 5:
                    view.listarLivros(livros);
                    break;
                case 6:
                    menuEmprestarLivro();
                    break;
                case 7:
                    menuDevolverLivro();
                    break;
                case 8:
                    view.listarEmprestimos(emprestimos, gerenciadorDeEmprestimos, livros);
                    break;
                case 9:
                    view.listarRelatorioMaisEmprestados(gerenciadorDeEmprestimos.getRelatorioMaisEmprestados(), livros);
                    break;
                case 10:
                    view.exibirMensagem("Encerrando o sistema...");
                    break;
                default:
                    view.exibirMensagem("Opção inválida. Tente novamente.");
            }
        } while (opcao != 10);
    }

    //Menu de login, escolher entre as duas opções de aluno ou professor
    private void menuLogin() {
        String tipoLogin = view.pedirLoginUsuario();
        if (tipoLogin.equals("1")) {
            String ra = view.pedirDadosLogin("Aluno");
            String senha = view.pedirSenha();
            logarUsuario(ra, senha, "aluno");
        } else if (tipoLogin.equals("2")) {
            String nomeUsuario = view.pedirDadosLogin("Professor");
            String senha = view.pedirSenha();
            logarUsuario(nomeUsuario, senha, "professor");
        } else {
            view.exibirMensagem("Opção de login inválida.");
        }
    }

    //Logando usuario
    private void logarUsuario(String login, String senha, String tipo) {
        for (Usuario u : usuarios) {
            if (u.tipo.equals(tipo) && u.credencial.nomeUsuario.equals(login) && u.credencial.senha.equals(senha)) {
                this.usuarioLogado = u;
                view.exibirMensagem("Login de " + tipo + " realizado com sucesso!");
                return;
            }
        }
        view.exibirMensagem("Erro: Nome de usuário/RA ou senha inválidos.");
    }
    
    //Deslogar um usuario
    private void logout() {
        if (usuarioLogado != null) {
            view.exibirMensagem("Logout de " + usuarioLogado.nome + " realizado com sucesso.");
            usuarioLogado = null;
        } else {
            view.exibirMensagem("Nenhum usuário logado.");
        }
    }
    
    //Cadastrar livros.
    //Somente professores podem cadastrar livros
    private void menuCadastrarLivro() {
        if (usuarioLogado == null || !usuarioLogado.tipo.equals("professor")) {
            view.exibirMensagem("Erro: Apenas professores podem cadastrar livros.");
            return;
        }
        
        view.exibirMensagem("\n--- Cadastro de Novo Livro ---");
        String titulo = view.pedirTituloLivro();
        String autor = view.pedirAutorLivro();
        String isbn;
        do {
            isbn = view.pedirIsbnLivro();
            if (!gerenciadorDeLivros.isValidISBN(isbn)) {
                view.exibirMensagem("Erro: O ISBN informado não é válido. Tente novamente.");
            }
        } while (!gerenciadorDeLivros.isValidISBN(isbn));
        String edicao = view.pedirEdicaoLivro();
        gerenciadorDeLivros.cadastrarLivro(titulo, autor, isbn, edicao);
    }

    //Cadastro de usuarios
    private void menuCadastrarUsuario() {
        view.exibirMensagem("\n--- Cadastro de Novo Usuário ---");
        String nome = view.pedirNomeUsuario();
        String tipoOpcao = view.pedirTipoUsuario();
        String tipo;
        String login;
        String senha;
        
        if (tipoOpcao.equals("1")) {
            tipo = "aluno";
            login = view.pedirLogin("aluno");
            senha = view.pedirSenha();
            cadastrarUsuario(nome, tipo, login, senha);
        } else if (tipoOpcao.equals("2")) {
            tipo = "professor";
            login = view.pedirLogin("professor");
            senha = view.pedirSenha();
            cadastrarUsuario(nome, tipo, login, senha);
        } else {
            view.exibirMensagem("Opção de tipo de usuário inválida.");
        }
    }

    private void cadastrarUsuario(String nome, String tipo, String login, String senha) {
        for (Usuario u : usuarios) {
            if (u.credencial.nomeUsuario.equals(login)) {
                view.exibirMensagem("Erro: O nome de usuário/RA '" + login + "' já está em uso.");
                return;
            }
        }
        usuarios.add(new Usuario(nome, tipo, login, senha));
        view.exibirMensagem("Usuário " + nome + " (" + tipo + ") cadastrado com sucesso!");
    }

    //Emprestimo e devolução de livro
    //Só pode emprestar e devolver um livro se o usuario estiver cadastrado
    private void menuEmprestarLivro() {
        if (usuarioLogado == null) {
            view.exibirMensagem("Erro: Você precisa estar logado para emprestar um livro.");
            return;
        }
        view.listarLivros(livros);
        int indiceLivro = view.pedirIndiceLivro();
        gerenciadorDeEmprestimos.emprestarLivro(indiceLivro, usuarioLogado);
    }

    private void menuDevolverLivro() {
        if (usuarioLogado == null) {
            view.exibirMensagem("Erro: Você precisa estar logado para devolver um livro.");
            return;
        }
        view.listarEmprestimos(emprestimos, gerenciadorDeEmprestimos, livros);
        int indiceEmprestimo = view.pedirIndiceEmprestimo();
        gerenciadorDeEmprestimos.devolverLivro(indiceEmprestimo, usuarioLogado);
    }
}