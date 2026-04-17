package service;

import domain.ItemBiblioteca;
import repository.ArquivoNaoExisteException;
import repository.BibliotecaRepository;

public class BibliotecaService {

    private BibliotecaRepository repository = new BibliotecaRepository();

    public ItemBiblioteca[] carregar() throws ArquivoNaoExisteException {
        return repository.ler();
    }

    public void emprestar(ItemBiblioteca[] itens, int index, int count) {
        itens[index].emprestar();
        repository.salvar(itens, count);
    }

    public void devolver(ItemBiblioteca[] itens, int index, int count) {
        itens[index].devolver();
        repository.salvar(itens, count);
    }
}
