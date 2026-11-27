package persistence;

import model.Grupo;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.AtomicMoveNotSupportedException;

public class PersistenciaArquivo implements Persistencia {

    private static final String ARQUIVO = "planejamento.dat";
    @Override
    public void salvar(Grupo grupo) throws IOException {

        Path arquivo = Paths.get(ARQUIVO);
        Path temporario = Paths.get(ARQUIVO + ".tmp");

        try {
            try (ObjectOutputStream saida = new ObjectOutputStream(
                    new FileOutputStream(temporario.toFile()))) {

                saida.writeObject(grupo);
            }

            try {
                Files.move(
                        temporario,
                        arquivo,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE
                );

            } catch (AtomicMoveNotSupportedException e) {
                Files.move(
                        temporario,
                        arquivo,
                        StandardCopyOption.REPLACE_EXISTING
                );
            }

        } finally {
            Files.deleteIfExists(temporario);
        }
    }

    @Override
    public Grupo carregar() throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(ARQUIVO))) {

            return (Grupo) entrada.readObject();
        }
    }
}
