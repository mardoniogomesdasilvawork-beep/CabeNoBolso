# CabeNoBolso

## 1. Sobre o projeto

O **CabeNoBolso** é um sistema desenvolvido em Java para auxiliar no planejamento e na divisão de despesas entre participantes de um grupo.

A aplicação permite cadastrar participantes, definir orçamentos individuais, registrar despesas e calcular automaticamente quanto cada pessoa deverá pagar, considerando diferentes formas de rateio.

O objetivo é facilitar o controle financeiro coletivo, permitindo acompanhar os gastos e verificar se os valores individuais respeitam os orçamentos estabelecidos.

## 2. Funcionalidades

- Cadastro de participantes com código, nome e orçamento individual.
- Edição dos dados dos participantes.
- Exclusão de participantes, respeitando os vínculos com despesas.
- Cadastro, edição e exclusão de despesas.
- Divisão de despesas fixas entre os participantes selecionados.
- Divisão de despesas por pessoa.
- Cálculo automático dos valores individuais.
- Distribuição de valores em centavos, evitando diferenças no rateio.
- Consulta do resumo das despesas e dos totais individuais.
- Verificação dos gastos em relação ao orçamento de cada participante.
- Salvamento e carregamento dos dados em arquivo.

## 3. Tecnologias utilizadas

- **Java:** linguagem de programação utilizada no desenvolvimento.
- **Java Swing:** criação da interface gráfica.
- **Programação Orientada a Objetos (POO):** aplicação de classes, objetos, encapsulamento, herança, abstração e polimorfismo.
- **Serialização de objetos:** armazenamento e recuperação dos dados.
- **IntelliJ IDEA:** ambiente de desenvolvimento.

## 4. Estrutura do projeto

```text
src/
├── app/
│   └── Main.java
├── controller/
│   └── GrupoController.java
├── model/
│   ├── Despesa.java
│   ├── DespesaFixa.java
│   ├── DespesaPorPessoa.java
│   ├── Grupo.java
│   └── Participante.java
├── persistence/
│   ├── Persistencia.java
│   └── PersistenciaArquivo.java
└── view/
    └── TelaPrincipal.java
```

## 5. Requisitos para execução

- JDK 25 ou compatível com a versão utilizada no desenvolvimento.
- IntelliJ IDEA ou outra IDE compatível com projetos Java.
- Sistema operacional com suporte à interface gráfica Java Swing.

O projeto utiliza bibliotecas nativas do Java, não sendo necessária a instalação de dependências externas.

## 6. Como executar

1. Faça o download ou clone este repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Configure o JDK do projeto.
4. Localize o arquivo `Main.java`, dentro do pacote `app`.
5. Execute o método `main()`.

A interface gráfica será inicializada e permitirá utilizar as funcionalidades do sistema.

## 7. Persistência dos dados

O sistema utiliza serialização de objetos para salvar e recuperar as informações do planejamento.

Os dados dos participantes, das despesas e seus respectivos relacionamentos são armazenados em arquivo, permitindo recuperar o planejamento em uma nova execução.

## 8. Validações realizadas

Foram verificadas situações como:

- Impedir o cadastro de participantes com códigos duplicados.
- Impedir valores de orçamento negativos.
- Impedir despesas com valores iguais ou inferiores a zero.
- Impedir o cadastro de despesas sem participantes.
- Impedir campos obrigatórios vazios.
- Impedir a exclusão de participantes vinculados a despesas.
- Atualizar os cálculos após alterações ou exclusões.
- Verificar a recuperação dos dados após fechar e abrir o sistema novamente.

## 9. Contexto acadêmico

Projeto desenvolvido como atividade acadêmica da disciplina **Programação Orientada a Objetos**, do curso de **Análise e Desenvolvimento de Sistemas (ADS)**.

O desenvolvimento tem como finalidade aplicar os conceitos de orientação a objetos na construção de uma aplicação funcional com interface gráfica e persistência de dados.
