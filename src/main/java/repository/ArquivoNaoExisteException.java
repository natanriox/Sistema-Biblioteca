package repository;

import java.io.IOException;

public class ArquivoNaoExisteException extends IOException {
    public ArquivoNaoExisteException(String message) {
        super(message);
    }
}
