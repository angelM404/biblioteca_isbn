package biblioteca_escolar;

import java.util.ArrayList;

public class GerenciadorDeLivros {
    private ArrayList<Livro> livros;

    public GerenciadorDeLivros(ArrayList<Livro> livros) {
        this.livros = livros;
    }

    public void cadastrarLivro(String titulo, String autor, String isbn, String edicao) {
        livros.add(new Livro(titulo, autor, isbn, edicao));
        System.out.println("Livro cadastrado com sucesso!");
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    //Verifica qual é o tipo de ISBN, entre o 10 e o 13
    public boolean isValidISBN(String isbn) {
        String cleanedIsbn = isbn.replaceAll("[\\s-]+", "");

        if (cleanedIsbn.length() == 10) {
            return isValidISBN10(cleanedIsbn);
        } else if (cleanedIsbn.length() == 13) {
            return isValidISBN13(cleanedIsbn);
        }
        return false;
    }
    
    //Validação de ISBN do tipo 10, fazendo média ponderada e e modulo 11
    private boolean isValidISBN10(String isbn) {
    	//Primeiro irá percorrer os 9 primeiro digitos multiplicando cada um por um peso (de 10 a 2)
        if (!isbn.matches("\\d{9}[\\dxX]")) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < 9; i++) {
            sum += (isbn.charAt(i) - '0') * (10 - i);
        }
        //O décimo dígito é o de controle, podendo ser um número de 0 a 9 ou a letra 'X' e a soma total deve ser divisivel por 11
        char lastChar = isbn.charAt(9);
        int lastDigit = (lastChar == 'X' || lastChar == 'x') ? 10 : (lastChar - '0');
        sum += lastDigit;
        return sum % 11 == 0;
    }

    //Validação do ISBN do tipo 13
    private boolean isValidISBN13(String isbn) {
        if (!isbn.matches("\\d{13}")) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = isbn.charAt(i) - '0';
            if (i % 2 == 0) {
                sum += digit;
            } else {
                sum += digit * 3;
            }
        }
        int checkDigit = 10 - (sum % 10);
        if (checkDigit == 10) {
            checkDigit = 0;
        }
        return (isbn.charAt(12) - '0') == checkDigit;
    }
}