package test;

import domain.*;
import repository.ArquivoNaoExisteException;
import repository.BibliotecaRepository;
import service.BibliotecaService;

public class BibliotecaTest {

    public static void main(String[] args) {

        BibliotecaRepository repo = new BibliotecaRepository();
        BibliotecaService service = new BibliotecaService();

        try {
            ItemBiblioteca[] itens = service.carregar();
            for (ItemBiblioteca ib : itens)
                System.out.println(ib + "\n");

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        ItemBiblioteca[] itens = new ItemBiblioteca[10];
        int count = 4;

        itens[0] = new Livro("Entendendo Algoritmos", "Aditya Y. Bhargava", Disponibilidade.DISPONIVEL);
        itens[1] = new Livro("Clean Code", "Robert C. Martin", Disponibilidade.DISPONIVEL);
        itens[2] = new Livro("A Cabana", "N/A", Disponibilidade.DISPONIVEL);
        itens[3] = new Livro("Another brick in the wall", "Pink Floyd", Disponibilidade.DISPONIVEL);

        repo.salvar(itens, count);

        try {
            ItemBiblioteca[] carregados = service.carregar();

            carregados[0].emprestar();

            service.emprestar(carregados, 3, carregados.length);

            System.out.println("Emprestado com sucesso");

        } catch (ArquivoNaoExisteException e) {
            System.out.println("Erro: " + e.getMessage());
        }

    }
}