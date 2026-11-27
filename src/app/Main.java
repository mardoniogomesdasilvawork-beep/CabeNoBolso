package app;

import controller.GrupoController;
import model.Grupo;
import persistence.PersistenciaArquivo;
import view.TelaPrincipal;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;
import java.io.File;
import java.io.IOException;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Grupo grupo = new Grupo();

            PersistenciaArquivo persistencia = new PersistenciaArquivo();
            final boolean[] carregamentoFalhou = {false};

            File arquivo = new File("planejamento.dat");

            if (arquivo.exists()) {
                try {
                    grupo = persistencia.carregar();

                    JOptionPane.showMessageDialog(
                            null,
                            "Planejamento carregado com sucesso!"
                    );

                } catch (IOException | ClassNotFoundException | ClassCastException e) {
                    carregamentoFalhou[0] = true;
                    JOptionPane.showMessageDialog(
                            null,
                            "Não foi possível carregar o arquivo.\n"
                                    + "Um novo planejamento será iniciado.\n"
                                    + e.getMessage(),
                            "Erro ao carregar",
                            JOptionPane.ERROR_MESSAGE
                    );

                    grupo = new Grupo();
                }
            }

            GrupoController controller = new GrupoController(grupo);

            TelaPrincipal tela = new TelaPrincipal(controller, carregamentoFalhou[0]);

            final Grupo grupoParaSalvar = grupo;

            tela.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {

                    if (carregamentoFalhou[0]) {
                        JOptionPane.showMessageDialog(
                                tela,
                                "O planejamento não foi salvo automaticamente "
                                        + "porque o arquivo anterior apresentou erro. "
                                        + "Os dados originais foram preservados."
                        );
                        return;
                    }

                    try {
                        persistencia.salvar(grupoParaSalvar);

                        JOptionPane.showMessageDialog(
                                tela,
                                "Planejamento salvo com sucesso!"
                        );

                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(
                                tela,
                                "Erro ao salvar o planejamento: " + ex.getMessage(),
                                "Erro",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }

            });
            tela.setVisible(true);
        });
        }
    }
