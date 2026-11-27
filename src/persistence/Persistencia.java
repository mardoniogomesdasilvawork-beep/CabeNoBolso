package persistence;

import model.Grupo;
import java.io.IOException;

public interface Persistencia {

    void salvar(Grupo grupo) throws IOException;

    Grupo carregar() throws IOException, ClassNotFoundException;
}
