package biblioteca;
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionarLivro(String titulo, String autor, int ano) {
        Livro livro = new Livro(titulo, autor, ano);
        livros.add(livro);
    }

    public void realizarEmprestimo(Usuario usuario, String tituloLivro) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equals(tituloLivro) && livro.isDisponivel()) {
                Emprestimo emprestimo = new Emprestimo(usuario, livro, "10/09/2025");
                emprestimos.add(emprestimo);
                livro.setDisponivel(false);
                System.out.println("Empréstimo realizado: " + emprestimo.getDescricao());
                return;
            }
        }

        System.out.println("Livro não disponível.");
    }

    public void listarEmprestimos() {
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(emprestimo.getDescricao());
        }
    }

    public void relatorioLivros() {
        for (Livro livro : livros) {
            System.out.println(
                livro.getTitulo() + " - " +
                livro.getAutor() + " (" +
                livro.getAno() + ") - " +
                livro.getStatus()
            );
        }
    }
}