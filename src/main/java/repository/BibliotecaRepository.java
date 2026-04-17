package repository;

import domain.*;

import java.io.*;

public class BibliotecaRepository {

    private final String arquivo = "biblioteca.txt";

    public void salvar(ItemBiblioteca[] itens, int count) {
        try (FileWriter fw = new FileWriter(arquivo)) {
            for (int i = 0; i < count; i++) {
                fw.write(itens[i].toFileString());
                fw.write("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public ItemBiblioteca[] ler() throws ArquivoNaoExisteException {

        File file = new File(arquivo);
        if (!file.exists()) {
            throw new ArquivoNaoExisteException("Arquivo não existe");
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            // 1ª passagem: contar linhas
            int count = 0;
            while (br.readLine() != null) {
                count++;
            }

            ItemBiblioteca[] itens = new ItemBiblioteca[count];

            BufferedReader br2 = new BufferedReader(new FileReader(file));

            String line;
            int i = 0;

            while ((line = br2.readLine()) != null) {
                String[] parts = line.split(";");

                String tipo = parts[0];
                String titulo = parts[1];

                if (tipo.equals("LIVRO")) {
                    String autor = parts[2];
                    Disponibilidade disp = Disponibilidade.valueOf(parts[3]);

                    itens[i] = new Livro(titulo, autor, disp);
                }

                i++;
            }

            return itens;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
