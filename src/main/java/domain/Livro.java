package domain;

public class Livro extends ItemBiblioteca {
    private String autor;

    public Livro(String titulo, String autor, Disponibilidade disponibilidade) {
        super(titulo, disponibilidade);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toFileString() {
        return "LIVRO;" + titulo + ";" + autor + ";" + disponibilidade;
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo +
                "\nAutor: " + autor +
                "\nDisponibilidade: " + disponibilidade;
    }
}
