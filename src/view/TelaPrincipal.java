package view;

import persistence.PersistenciaArquivo;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import controller.GrupoController;
import model.Grupo;
import model.Participante;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import model.Despesa;
import model.DespesaFixa;
import model.DespesaPorPessoa;
import javax.swing.DefaultListModel;
import javax.swing.JList;


                public class TelaPrincipal extends JFrame {

                    private boolean carregamentoFalhou;
                    private GrupoController controller;
                    private PersistenciaArquivo persistencia = new PersistenciaArquivo();
                    private Despesa despesaEmEdicao = null;
                    private JPanel painelSelecaoParticipantes;
                    private ArrayList<JCheckBox> selecaoParticipantes = new ArrayList<>();
                    private DefaultListModel<Despesa> modeloDespesas = new DefaultListModel<>();
                    private JList<Despesa> listaDespesas = new JList<>(modeloDespesas);

                    public TelaPrincipal(GrupoController controller, boolean carregamentoFalhou) {
                        this.controller = controller;
                        this.carregamentoFalhou = carregamentoFalhou;

                        for (Despesa despesa : controller.getDespesas()) {
                            modeloDespesas.addElement(despesa);
                        }

                        setTitle("CabeNoBolso - Controle de Despesas");
                        setSize(800, 600);
                        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        setLocationRelativeTo(null);

                        // Painel principal da aplicação
                        JPanel painelPrincipal = new JPanel(new BorderLayout());

                        // Título da aplicação
                        JLabel titulo = new JLabel(
                                "CabeNoBolso - Planejador de Despesas",
                                SwingConstants.CENTER
                        );

                        painelPrincipal.add(titulo, BorderLayout.NORTH);

                        // Abas do sistema
                        JTabbedPane abas = new JTabbedPane();

                        JPanel painelParticipantes = new JPanel();

                        painelParticipantes.setLayout(new BorderLayout(10, 10));

                        // Campos do cadastro
                        // Painel principal do formulário
                        JPanel formulario = new JPanel(new BorderLayout(8, 10));

                        // Painel dos campos
                        JPanel painelCampos = new JPanel(new GridLayout(3, 2, 8, 8));

                        JTextField campoCodigo = new JTextField();
                        JTextField campoNome = new JTextField();
                        JTextField campoOrcamento = new JTextField();

                        painelCampos.add(new JLabel("Código:"));
                        painelCampos.add(campoCodigo);

                        painelCampos.add(new JLabel("Nome:"));
                        painelCampos.add(campoNome);

                        painelCampos.add(new JLabel("Orçamento (R$):"));
                        painelCampos.add(campoOrcamento);

                        // Painel dos botões
                        JPanel painelBotoes = new JPanel(new GridLayout(1, 3, 8, 8));

                        JButton botaoCadastrar = new JButton("Cadastrar");
                        JButton botaoEditarParticipante = new JButton("Editar");
                        JButton botaoExcluirParticipante = new JButton("Excluir");

                        painelBotoes.add(botaoCadastrar);
                        painelBotoes.add(botaoEditarParticipante);
                        painelBotoes.add(botaoExcluirParticipante);

                        // Organização dos painéis
                        formulario.add(painelCampos, BorderLayout.CENTER);
                        formulario.add(painelBotoes, BorderLayout.SOUTH);

                        painelParticipantes.add(formulario, BorderLayout.NORTH);

                        // Área para mostrar os participantes
                        JTextArea listaParticipantes = new JTextArea();
                        listaParticipantes.setEditable(false);

                        for (Participante participante : controller.getParticipantes()) {
                            listaParticipantes.append(
                                    "Código: " + participante.getCodigo() +
                                            " | Nome: " + participante.getNome() +
                                            " | Orçamento: R$ " +
                                            String.format("%.2f", participante.getOrcamento()) +
                                            "\n"
                            );
                        }

                        painelParticipantes.add(
                                new JScrollPane(listaParticipantes),
                                BorderLayout.CENTER
                        );

                        botaoCadastrar.addActionListener(e -> {
                         try {
                        int codigo = Integer.parseInt(campoCodigo.getText());

                        String nome = campoNome.getText().trim();

                        double orcamento = Double.parseDouble(
                                campoOrcamento.getText().replace(",", ".")
                        );

                        if (nome.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                    this,
                                    "Informe o nome do participante."
                            );
                            return;
                        }

                        if (orcamento < 0) {
                            JOptionPane.showMessageDialog(
                                    this,
                                    "O orçamento não pode ser negativo."
                            );
                            return;
                        }

                        Participante participante = new Participante(codigo, nome, orcamento);
                        controller.adicionarParticipante(participante);

                        listaParticipantes.append(
                                "Código: " + codigo +
                                        " | Nome: " + nome +
                                        " | Orçamento: R$ " + String.format("%.2f", orcamento) +
                                        "\n"
                        );

                        campoCodigo.setText("");
                        campoNome.setText("");
                        campoOrcamento.setText("");

                        JOptionPane.showMessageDialog(
                                this,
                                "Participante cadastrado com sucesso!"
                        );

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(
                                this,
                                "Informe um código e um orçamento válidos."
                        );
                    } catch (IllegalArgumentException ex) {
                        JOptionPane.showMessageDialog(this, ex.getMessage());
                    }
                });

                        botaoEditarParticipante.addActionListener(e -> {
                            try {
                                String codigoTexto = JOptionPane.showInputDialog(
                                        this, "Digite o código do participante:"
                                );

                                if (codigoTexto == null) return;

                                int codigo = Integer.parseInt(codigoTexto);

                                Participante selecionado = null;

                                for (Participante participante : controller.getParticipantes()) {
                                    if (participante.getCodigo() == codigo) {
                                        selecionado = participante;
                                        break;
                                    }
                                }

                                if (selecionado == null) {
                                    JOptionPane.showMessageDialog(this, "Participante não encontrado.");
                                    return;
                                }

                                String novoNome = JOptionPane.showInputDialog(
                                        this, "Novo nome:", selecionado.getNome()
                                );

                                if (novoNome == null) return;

                                String novoOrcamentoTexto = JOptionPane.showInputDialog(
                                        this, "Novo orçamento:", selecionado.getOrcamento()
                                );

                                if (novoOrcamentoTexto == null) return;

                                double novoOrcamento = Double.parseDouble(
                                        novoOrcamentoTexto.replace(",", ".")
                                );

                                controller.atualizarParticipante(codigo, novoNome, novoOrcamento);

                                listaParticipantes.setText("");

                                for (Participante participante : controller.getParticipantes()) {
                                    listaParticipantes.append(
                                            "Código: " + participante.getCodigo()
                                                    + " | Nome: " + participante.getNome()
                                                    + " | Orçamento: R$ "
                                                    + String.format("%.2f", participante.getOrcamento())
                                                    + "\n"
                                    );
                                }

                                JOptionPane.showMessageDialog(this, "Participante atualizado com sucesso!");

                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(this, "Informe valores numéricos válidos.");
                            } catch (IllegalArgumentException ex) {
                                JOptionPane.showMessageDialog(this, ex.getMessage());
                            }
                        });
                        botaoExcluirParticipante.addActionListener(e -> {
                            try {
                                String codigoTexto = JOptionPane.showInputDialog(
                                        this, "Digite o código do participante:"
                                );

                                if (codigoTexto == null) return;

                                int codigo = Integer.parseInt(codigoTexto);

                                Participante selecionado = null;

                                for (Participante participante : controller.getParticipantes()) {
                                    if (participante.getCodigo() == codigo) {
                                        selecionado = participante;
                                        break;
                                    }
                                }

                                if (selecionado == null) {
                                    JOptionPane.showMessageDialog(this,
                                            "Participante não encontrado.");
                                    return;
                                }

                                int resposta = JOptionPane.showConfirmDialog(
                                        this,
                                        "Deseja excluir " + selecionado.getNome() + "?",
                                        "Confirmar exclusão",
                                        JOptionPane.YES_NO_OPTION
                                );

                                if (resposta != JOptionPane.YES_OPTION) return;

                                controller.removerParticipante(selecionado);

                                listaParticipantes.setText("");

                                for (Participante participante : controller.getParticipantes()) {
                                    listaParticipantes.append(
                                            "Código: " + participante.getCodigo()
                                                    + " | Nome: " + participante.getNome()
                                                    + " | Orçamento: R$ "
                                                    + String.format("%.2f", participante.getOrcamento())
                                                    + "\n"
                                    );
                                }

                                JOptionPane.showMessageDialog(this,
                                        "Participante excluído com sucesso!");

                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(this,
                                        "Digite um código numérico válido.");
                            } catch (IllegalArgumentException ex) {
                                JOptionPane.showMessageDialog(this, ex.getMessage());
                            }
                        });

                        JPanel painelDespesas = new JPanel();
                        // Organização do formulário de despesas
                    painelDespesas.setLayout(new GridLayout(0, 2, 8, 8));

                        // Campo para descrição
                    JLabel labelDescricao = new JLabel("Descrição:");
                    JTextField campoDescricao = new JTextField();

                        // Campo para valor
                    JLabel labelValor = new JLabel("Valor (R$):");
                    JTextField campoValor = new JTextField();

                        // Adicionando os componentes ao painel
                    painelDespesas.add(labelDescricao);
                    painelDespesas.add(campoDescricao);

                    painelDespesas.add(labelValor);
                    painelDespesas.add(campoValor);

                    // Campo para selecionar o tipo da despesa
                    JLabel labelTipo = new JLabel("Tipo de despesa:");

                    String[] tiposDespesa = {
                            "Despesa fixa",
                            "Despesa por pessoa"
                    };

                    JComboBox<String> campoTipo = new JComboBox<>(tiposDespesa);

                    // Adicionando ao painel
                    painelDespesas.add(labelTipo);
                    painelDespesas.add(campoTipo);

                    // Área de seleção dos participantesJLabel labelParticipantes = new JLabel("Participantes:");

                        painelSelecaoParticipantes = new JPanel();
                        painelSelecaoParticipantes.setLayout(
                                new BoxLayout(painelSelecaoParticipantes, BoxLayout.Y_AXIS)
                        );

                        // Lista para guardar as caixas de seleção
                        selecaoParticipantes.clear();

                        // Percorre os participantes cadastrados
                        JLabel labelParticipantes = new JLabel("Participantes:");

                        for (Participante participante : controller.getParticipantes()) {
                            JCheckBox check = new JCheckBox(
                                    participante.getCodigo() + " - " + participante.getNome()
                            );

                            selecaoParticipantes.add(check);
                            painelSelecaoParticipantes.add(check);
                        }

                        painelDespesas.add(labelParticipantes);
                        painelDespesas.add(new JScrollPane(painelSelecaoParticipantes));

                        // Lista de despesas cadastradas
                        JLabel labelListaDespesas = new JLabel("Despesas cadastradas:");

                        painelDespesas.add(labelListaDespesas);
                        painelDespesas.add(new JScrollPane(listaDespesas));

                        JButton botaoExcluirDespesa = new JButton("Excluir despesa");

                        painelDespesas.add(botaoExcluirDespesa);

                        botaoExcluirDespesa.addActionListener(e -> {
                            Despesa despesaSelecionada = listaDespesas.getSelectedValue();

                            if (despesaSelecionada == null) {
                                JOptionPane.showMessageDialog(this, "Selecione uma despesa para excluir.");
                                return;
                            }

                            int resposta = JOptionPane.showConfirmDialog(
                                    this,
                                    "Deseja realmente excluir a despesa " + despesaSelecionada.getDescricao() + "?",
                                    "Confirmar exclusão",
                                    JOptionPane.YES_NO_OPTION
                            );

                            if (resposta == JOptionPane.YES_OPTION) {
                                controller.removerDespesa(despesaSelecionada);
                                modeloDespesas.removeElement(despesaSelecionada);
                            }
                        });

                        JButton botaoEditarDespesa = new JButton("Editar despesa");
                        painelDespesas.add(botaoEditarDespesa);

                        botaoEditarDespesa.addActionListener(e -> {
                            despesaEmEdicao = listaDespesas.getSelectedValue();

                            if (despesaEmEdicao == null) {
                                JOptionPane.showMessageDialog(this, "Selecione uma despesa para editar.");
                                return;
                            }

                            campoDescricao.setText(despesaEmEdicao.getDescricao());
                            campoValor.setText(String.valueOf(despesaEmEdicao.getValor()));

                            if (despesaEmEdicao instanceof DespesaFixa) {
                                campoTipo.setSelectedItem("Despesa fixa");
                            } else {
                                campoTipo.setSelectedItem("Despesa por pessoa");
                            }

                            for (int i = 0; i < selecaoParticipantes.size(); i++) {
                                Participante participante = controller.getParticipantes().get(i);

                                selecaoParticipantes.get(i).setSelected(
                                        despesaEmEdicao.possuiParticipante(participante)
                                );
                            }
                        });

                        JButton botaoSalvarAlteracoes = new JButton("Salvar alterações");
                        painelDespesas.add(botaoSalvarAlteracoes);

                        botaoSalvarAlteracoes.addActionListener(e -> {
                            if (despesaEmEdicao == null) {
                                JOptionPane.showMessageDialog(this,
                                        "Selecione uma despesa para editar primeiro.");
                                return;
                            }

                            try {
                                String descricao = campoDescricao.getText().trim();

                                double valor = Double.parseDouble(
                                        campoValor.getText().replace(",", ".")
                                );

                                if (descricao.isEmpty()) {
                                    JOptionPane.showMessageDialog(this,
                                            "Informe a descrição.");
                                    return;
                                }

                                Despesa atualizada;

                                if (campoTipo.getSelectedItem().equals("Despesa fixa")) {
                                    atualizada = new DespesaFixa(descricao, valor);
                                } else {
                                    atualizada = new DespesaPorPessoa(descricao, valor);
                                }

                                int selecionados = 0;

                                for (int i = 0; i < selecaoParticipantes.size(); i++) {
                                    if (selecaoParticipantes.get(i).isSelected()) {
                                        atualizada.adicionarParticipante(
                                                controller.getParticipantes().get(i)
                                        );
                                        selecionados++;
                                    }
                                }

                                if (selecionados == 0) {
                                    JOptionPane.showMessageDialog(this,
                                            "Selecione pelo menos um participante.");
                                    return;
                                }

                                controller.atualizarDespesa(despesaEmEdicao, atualizada);

                                int indice = modeloDespesas.indexOf(despesaEmEdicao);
                                modeloDespesas.setElementAt(atualizada, indice);
                                campoDescricao.setText("");
                                campoValor.setText("");
                                campoTipo.setSelectedIndex(0);

                                for (JCheckBox checkBox : selecaoParticipantes) {
                                    checkBox.setSelected(false);
                                }
                                despesaEmEdicao = null;

                                JOptionPane.showMessageDialog(this,
                                        "Despesa atualizada com sucesso!");

                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(this,
                                        "Informe um valor numérico válido.");
                            } catch (IllegalArgumentException ex) {
                                JOptionPane.showMessageDialog(this, ex.getMessage());
                            }
                        });


                        // Botão para cadastrar despesa
                        JButton botaoCadastrarDespesa = new JButton("Cadastrar despesa");

                        JButton botaoSalvar = new JButton("Salvar planejamento");

                        painelDespesas.add(botaoSalvar);

                        painelDespesas.add(botaoCadastrarDespesa);
                        botaoCadastrarDespesa.addActionListener(e -> {
                                    try {
                                        String descricao = campoDescricao.getText().trim();

                                        double valor = Double.parseDouble(
                                                campoValor.getText().replace(",", ".")
                                        );

                                        if (descricao.isEmpty()) {
                                            JOptionPane.showMessageDialog(this, "Informe a descrição.");
                                            return;
                                        }

                                        Despesa despesa;

                                        if (campoTipo.getSelectedItem().equals("Despesa fixa")) {
                                            despesa = new DespesaFixa(descricao, valor);
                                        } else {
                                            despesa = new DespesaPorPessoa(descricao, valor);
                                        }

                                        int selecionados = 0;

                                        for (int i = 0; i < selecaoParticipantes.size(); i++) {
                                            if (selecaoParticipantes.get(i).isSelected()) {
                                                Participante participante = controller.getParticipantes().get(i);

                                                despesa.adicionarParticipante(participante);
                                                selecionados++;
                                            }
                                        }

                                        if (selecionados == 0) {
                                            JOptionPane.showMessageDialog(
                                                    this, "Selecione pelo menos um participante."
                                            );
                                            return;
                                        }

                                        controller.adicionarDespesa(despesa);
                                        modeloDespesas.addElement(despesa);

                                        JOptionPane.showMessageDialog(
                                                this, "Despesa cadastrada com sucesso!"
                                        );

                                        campoDescricao.setText("");
                                        campoValor.setText("");

                                        for (JCheckBox check : selecaoParticipantes) {
                                            check.setSelected(false);
                                        }

                                    } catch (NumberFormatException ex) {
                                        JOptionPane.showMessageDialog(this, "Informe um valor válido.");
                                    } catch (IllegalArgumentException ex) {
                                        JOptionPane.showMessageDialog(this, ex.getMessage());
                                    }
                                    });

                            botaoSalvar.addActionListener(eventoSalvar -> {
                                if (carregamentoFalhou) {
                                    JOptionPane.showMessageDialog(
                                            this,
                                            "O salvamento foi bloqueado porque o arquivo anterior "
                                                    + "não pôde ser carregado. Os dados originais "
                                                    + "foram preservados."
                                    );
                                    return;
                                }
                                try {
                                    persistencia.salvar(controller.getGrupo());

                                    JOptionPane.showMessageDialog(
                                            this,
                                            "Planejamento salvo com sucesso!"
                                    );

                                } catch (IOException ex) {
                                    JOptionPane.showMessageDialog(
                                            this,
                                            "Erro ao salvar o planejamento: " + ex.getMessage(),
                                            "Erro",
                                            JOptionPane.ERROR_MESSAGE
                                    );
                                }
                            });



                        JPanel painelResumo = new JPanel();
                        painelResumo.setLayout(new BoxLayout(painelResumo, BoxLayout.Y_AXIS));

                        // Área para exibir o resumo das despesas
                        JTextArea areaResumo = new JTextArea();

                        areaResumo.setEditable(false);

                        painelResumo.add(new JScrollPane(areaResumo));

                        abas.addTab("Participantes", painelParticipantes);
                        abas.addTab("Despesas", painelDespesas);
                        abas.addTab("Resumo", painelResumo);

                        abas.addChangeListener(e -> {

                            if (abas.getSelectedIndex() == 1) {

                                painelSelecaoParticipantes.removeAll();
                                selecaoParticipantes.clear();

                                for (Participante participante : controller.getParticipantes()) {

                                    JCheckBox check = new JCheckBox(
                                            participante.getCodigo() + " - " + participante.getNome()
                                    );

                                    selecaoParticipantes.add(check);
                                    painelSelecaoParticipantes.add(check);
                                }

                                painelSelecaoParticipantes.revalidate();
                                painelSelecaoParticipantes.repaint();
                            }
                            else if (abas.getSelectedIndex() == 2) {

                                StringBuilder resumo = new StringBuilder();

                                for (Participante participante : controller.getParticipantes()) {

                                    double total = controller.calcularTotalDoParticipante(participante);

                                    String situacao = controller.verificarSituacaoOrcamento(participante);

                                    resumo.append("PARTICIPANTE: ")
                                            .append(participante.getNome())
                                            .append("\n");

                                    resumo.append("Despesas vinculadas:\n");

                                    for (Despesa despesa : controller.getDespesas()) {

                                        if (despesa.possuiParticipante(participante)) {

                                            double valorIndividual = despesa.calcularValorPorPessoa(participante);

                                            resumo.append("- ")
                                                    .append(despesa.getDescricao())
                                                    .append(": R$ ")
                                                    .append(String.format("%.2f", valorIndividual))
                                                    .append("\n");
                                        }
                                    }

                                    resumo.append("Total de despesas: R$ ")
                                            .append(String.format("%.2f", total))
                                            .append("\nSituação: ")
                                            .append(situacao)
                                            .append("\n\n");

                                }

                                resumo.append("Total do grupo: R$ ")
                                        .append(String.format("%.2f", controller.calcularTotalDespesas()));

                                areaResumo.setText(resumo.toString());
                            }
                        });

                        painelPrincipal.add(abas, BorderLayout.CENTER);

                        add(painelPrincipal);
        }
}
