package domain;

public abstract class ItemBiblioteca {
    protected String titulo;
    protected Disponibilidade disponibilidade;

    public ItemBiblioteca(String titulo, Disponibilidade disponibilidade) {
        this.titulo = titulo;
        this.disponibilidade = disponibilidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public Disponibilidade getDisponibilidade() {
        return disponibilidade;
    }

    public void emprestar() {
        if (disponibilidade == Disponibilidade.INDISPONIVEL) {
            throw new EmprestarException("Item já está emprestado");
        }
        disponibilidade = Disponibilidade.DISPONIVEL;
    }

    public void devolver() {
        disponibilidade = Disponibilidade.DISPONIVEL;
    }

    public abstract String toFileString();
}
