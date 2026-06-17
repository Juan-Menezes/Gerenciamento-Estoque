import javax.swing.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        HashMap<Integer, Object[]> produtos = new HashMap<>();
        final int NOME = 0, PRECO = 1, ESTOQUE = 2;
        int contadorProdutos = 0;

        String[] opcoes = {"Cadastrar novo Produto",
                "Listar Todos os Produtos",
                "Buscar Produto por Nome",
                "Registrar Entrada de Estoque",
                "Registrar Saída de Estoque",
                "Excluir Produto do Sistema",
                "Listar Produtos com Estoque Zerado",
                "Calcular Valor Total do Estoque",
                "Atualizar Preço do Produto",
                "Sair"};

        JOptionPane.showMessageDialog(null,
                "Seja bem-vindo ao Sistema de Gerenciamento de estoque!",
                "Gerenciamento de Estoque",
                JOptionPane.PLAIN_MESSAGE);

        boolean looping = true;
        do {
            String opcao = (String) JOptionPane.showInputDialog(null,
                    "Escolha uma opção:",
                    "Gerenciamento de Estoque",
                    JOptionPane.QUESTION_MESSAGE,
                    null, opcoes, opcoes[0]);

            HashMap<Integer, String> nomesProdutos = new HashMap<>();
            for (Map.Entry<Integer, Object[]> produto : produtos.entrySet()) {
                nomesProdutos.put(produto.getKey(),
                        produto.getKey() + " - " + produto.getValue()[NOME].toString());
            }

            switch (opcao) {
                case "Cadastrar novo Produto":
                    String nomeProduto;
                    double precoProduto = 0;
                    while (true) {
                        try {
                            nomeProduto = JOptionPane.showInputDialog(null,
                                    "Digite o nome do produto a ser cadastrado: ",
                                    "Adicionando Produto",
                                    JOptionPane.PLAIN_MESSAGE);
                            if (nomeProduto.isEmpty()) {
                                JOptionPane.showMessageDialog(null,
                                        "É necessário digitar o nome do Produto.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            } else break;
                        } catch (NullPointerException e) {
                            JOptionPane.showMessageDialog(null,
                                    "É necessário digitar o nome do Produto.",
                                    "ERRO",
                                    JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    while (true) {
                        try {
                            String precoProdutoStr = JOptionPane.showInputDialog(null,
                                    "Digite o Preço do produto a ser cadastrado: ",
                                    "Adicionando Produto",
                                    JOptionPane.PLAIN_MESSAGE);
                            precoProduto = Double.parseDouble(precoProdutoStr);
                            if (precoProduto < 0) {
                                JOptionPane.showMessageDialog(null,
                                        "Entrada inválida! Numeros negativos não são permitidos.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            } else break;
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null,
                                    "Entrada inválida! Digite apenas números.",
                                    "ERRO",
                                    JOptionPane.ERROR_MESSAGE);
                        } catch (NullPointerException e) {
                            JOptionPane.showMessageDialog(null,
                                    "Entrada inválida! Digite algo.",
                                    "ERRO",
                                    JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    contadorProdutos++;
                    Object[] dadosProduto = {nomeProduto, precoProduto, 0};
                    produtos.put(contadorProdutos, dadosProduto);

                    break;

                case "Listar Todos os Produtos":
                    if (produtos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Não existem produtos cadastrados!");
                    } else {
                        StringBuilder listaFormatada = new StringBuilder();
                        listaFormatada.append("Estoque de Itens: \n");
                        for (Map.Entry<Integer, Object[]> produto : produtos.entrySet()) {
                            listaFormatada.append("ID: " + produto.getKey() +
                                    " | Nome: " + produto.getValue()[NOME] +
                                    " | Preço: R$ " + String.format("%.2f", (double) produto.getValue()[PRECO]) +
                                    " | Estoque: " + produto.getValue()[ESTOQUE] + "\n");

                        }

                        JOptionPane.showMessageDialog(null,
                                listaFormatada,
                                "Gerenciamento de Produtos",
                                JOptionPane.PLAIN_MESSAGE);
                    }
                    break;

                case "Buscar Produto por Nome":
                    if (produtos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Não existem produtos cadastrados!");
                    } else {
                        String pesquisa = null;
                        while (true) {
                            try {
                                pesquisa = JOptionPane.showInputDialog(null,
                                        "Digite o termo da pesquisa: ",
                                        "Pesquisando",
                                        JOptionPane.QUESTION_MESSAGE);

                                if (pesquisa.isEmpty()) {
                                    JOptionPane.showMessageDialog(null,
                                            "É necessário digitar o termo da pesquisa.",
                                            "ERRO",
                                            JOptionPane.ERROR_MESSAGE);
                                } else break;
                            } catch (NullPointerException e) {
                                JOptionPane.showMessageDialog(null,
                                        "É necessário digitar o termo da pesquisa.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }
                        StringBuilder resultadoBusca = new StringBuilder();

                        for (Map.Entry<Integer, Object[]> produto : produtos.entrySet()) {
                            String nome = (String) produto.getValue()[NOME];
                            if (nome.toLowerCase().contains(pesquisa.toLowerCase())) {
                                resultadoBusca.append("ID: " + produto.getKey() +
                                        " | Nome: " + produto.getValue()[NOME] +
                                        " | Preço: R$ " + String.format("%.2f", (double) produto.getValue()[PRECO]) +
                                        " | Estoque: " + produto.getValue()[ESTOQUE] + "\n");
                            }
                        }
                        if (resultadoBusca.isEmpty()) {
                            JOptionPane.showMessageDialog(null,
                                    "Nenhum produto com o termo pesquisado!",
                                    "Busca", JOptionPane.WARNING_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(null,
                                    resultadoBusca, "Busca", JOptionPane.PLAIN_MESSAGE);
                        }
                    }
                    break;

                case "Registrar Entrada de Estoque":
                    if (produtos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Não existem produtos cadastrados!");
                    } else {
                        String opcaoProduto = "";
                        int idProdutoSelecionado = 0;
                        while (true) {
                            try {
                                opcaoProduto = (String) JOptionPane.showInputDialog(null,
                                        "Escolha um produto:",
                                        "Registrando Entrada de Estoque",
                                        JOptionPane.QUESTION_MESSAGE,
                                        null, nomesProdutos.values().toArray(),
                                        nomesProdutos.values().toArray()[0]);

                                idProdutoSelecionado = Integer.parseInt(opcaoProduto.split(" - ")[0]);
                                break;
                            } catch (NullPointerException e) {
                                JOptionPane.showMessageDialog(null,
                                        "É necessário escolher um produto.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }
                        int entradaEstoque = 0;
                        while (true) {
                            try {
                                String entradaEstoqueStr = JOptionPane.showInputDialog(null,
                                        "Digite a quantidade de entrada de produtos: ",
                                        "Registrando Entrada de Estoque",
                                        JOptionPane.QUESTION_MESSAGE);
                                entradaEstoque = Integer.parseInt(entradaEstoqueStr);
                                if (entradaEstoque < 0) {
                                    JOptionPane.showMessageDialog(null,
                                            "Entrada inválida! Numeros negativos não são permitidos.",
                                            "ERRO",
                                            JOptionPane.ERROR_MESSAGE);
                                } else break;
                            } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(null,
                                        "Entrada inválida! Digite apenas números.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            } catch (NullPointerException e) {
                                JOptionPane.showMessageDialog(null,
                                        "Entrada inválida! Digite algo.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }

                        Object[] infosProduto = produtos.get(idProdutoSelecionado);
                        infosProduto[ESTOQUE] = (int) infosProduto[ESTOQUE] + entradaEstoque;
                        produtos.put(idProdutoSelecionado, infosProduto);

                        JOptionPane.showMessageDialog(null,
                                "Estoque adicionado ao produto " + infosProduto[NOME] + " com sucesso! \n" +
                                        "Estoque atual: " + infosProduto[ESTOQUE],
                                "Gerenciamento de Produtos",
                                JOptionPane.PLAIN_MESSAGE);
                    }
                    break;

                case "Registrar Saída de Estoque":
                    if (produtos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Não existem produtos cadastrados!");
                    } else {
                        String opcaoProduto = "";
                        int idProdutoSelecionado = 0;
                        while (true) {
                            try {
                                opcaoProduto = (String) JOptionPane.showInputDialog(null,
                                        "Escolha um produto:",
                                        "Registrando Saída de Estoque",
                                        JOptionPane.QUESTION_MESSAGE,
                                        null, nomesProdutos.values().toArray(),
                                        nomesProdutos.values().toArray()[0]);

                                idProdutoSelecionado = Integer.parseInt(opcaoProduto.split(" - ")[0]);
                                break;
                            } catch (NullPointerException e) {
                                JOptionPane.showMessageDialog(null,
                                        "É necessário escolher um produto.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }

                        int saidaEstoque = 0;
                        while (true) {
                            try {
                                String saidaEstoqueStr = JOptionPane.showInputDialog(null,
                                        "Digite a quantidade de saida de produtos: ",
                                        "Registrando saida de Estoque",
                                        JOptionPane.QUESTION_MESSAGE);
                                saidaEstoque = Integer.parseInt(saidaEstoqueStr);
                                if (saidaEstoque < 0) {
                                    JOptionPane.showMessageDialog(null,
                                            "Entrada inválida! Numeros negativos não são permitidos.",
                                            "ERRO",
                                            JOptionPane.ERROR_MESSAGE);
                                } else break;
                            } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(null,
                                        "Entrada inválida! Digite apenas números.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            } catch (NullPointerException e) {
                                JOptionPane.showMessageDialog(null,
                                        "Entrada inválida! Digite algo.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }

                        Object[] infosProduto = produtos.get(idProdutoSelecionado);

                        if ((int) infosProduto[ESTOQUE] < saidaEstoque ) {
                            JOptionPane.showMessageDialog(null,
                                    "Estoque não disponível!",
                                    "ERRO",
                                    JOptionPane.ERROR_MESSAGE);
                        } else {
                            infosProduto[ESTOQUE] = (int) infosProduto[ESTOQUE] - saidaEstoque;
                            produtos.put(idProdutoSelecionado, infosProduto);
                            JOptionPane.showMessageDialog(null,
                                    "Estoque removido do produto " + infosProduto[NOME] + " com sucesso! \n" +
                                            "Estoque atual: " + infosProduto[ESTOQUE],
                                    "Gerenciamento de Produtos",
                                    JOptionPane.PLAIN_MESSAGE);
                        }
                    }
                    break;
                case "Excluir Produto do Sistema":
                    if (produtos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Não existem produtos cadastrados!");
                    } else {
                        String opcaoProduto = "";
                        int idProdutoSelecionado = 0;
                        while (true) {
                            try {
                                opcaoProduto = (String) JOptionPane.showInputDialog(null,
                                        "Escolha o produto a ser excluído:",
                                        "Excluindo produto",
                                        JOptionPane.QUESTION_MESSAGE,
                                        null, nomesProdutos.values().toArray(),
                                        nomesProdutos.values().toArray()[0]);
                                idProdutoSelecionado = Integer.parseInt(opcaoProduto.split(" - ")[0]);
                                break;
                            } catch (NullPointerException e) {
                                JOptionPane.showMessageDialog(null,
                                        "É necessário escolher um produto.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }
                        Object[] infosProduto = produtos.get(idProdutoSelecionado);

                        if ((int) infosProduto[ESTOQUE] == 0) {
                            int confirmacao = JOptionPane.showConfirmDialog(null,
                                    "Tem certeza que deseja excluir o produto " + infosProduto[NOME] + "?",
                                    "Confirmação", JOptionPane.YES_NO_OPTION);
                            if (confirmacao == 0) produtos.remove(idProdutoSelecionado, infosProduto);
                        } else {
                            JOptionPane.showMessageDialog(null,
                                    "Para excluir o produto o estoque tem que estar zerado! \n" +
                                    "Estoque Atual: " + infosProduto[ESTOQUE], "ALERTA", JOptionPane.WARNING_MESSAGE);
                        }
                    }
                    break;

                case "Listar Produtos com Estoque Zerado":
                    if (produtos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Não existem produtos cadastrados!");
                    } else {
                        StringBuilder listaFormatada = new StringBuilder();
                        listaFormatada.append("Lista de Itens com Estoque Zerado: \n");
                        int tamanhoInicial = listaFormatada.length();
                        for (Map.Entry<Integer, Object[]> produto : produtos.entrySet()) {
                            if ((int) produto.getValue()[ESTOQUE] == 0) {
                                listaFormatada.append("ID: " + produto.getKey() +
                                        " | Nome: " + produto.getValue()[NOME] +
                                        " | Preço: R$ " + String.format("%.2f", (double) produto.getValue()[PRECO]) +
                                        " | Estoque: " + produto.getValue()[ESTOQUE] + "\n");
                            }
                        }
                        if (listaFormatada.length() == tamanhoInicial) listaFormatada.append("Nenhum Produto com estoque zerado!");

                        JOptionPane.showMessageDialog(null,
                                listaFormatada,
                                "Gerenciamento de Produtos",
                                JOptionPane.PLAIN_MESSAGE);
                    }
                    break;

                case "Calcular Valor Total do Estoque":
                    double somaTotal = 0;
                    int quantidadeProdutos = 0;
                    int totalEstoque = 0;
                    for (Map.Entry<Integer, Object[]> produto : produtos.entrySet()) {
                        somaTotal += (double) produto.getValue()[PRECO] * (int) produto.getValue()[ESTOQUE];
                        totalEstoque += (int) produto.getValue()[ESTOQUE];
                        quantidadeProdutos++;
                    }
                    JOptionPane.showMessageDialog(null,
                            "Valor total do Estoque: R$ " + String.format("%.2f", somaTotal) + "\n" +
                            "Produtos cadastrados: " + quantidadeProdutos + "\n" +
                            "Produtos em estoque: " + totalEstoque,
                            "Total em Estoque", JOptionPane.INFORMATION_MESSAGE);
                    break;

                case "Atualizar Preço do Produto":
                    if (produtos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Não existem produtos cadastrados!");
                    } else {
                        String opcaoProduto = "";
                        int idProdutoSelecionado = 0;
                        while (true) {
                            try {
                                opcaoProduto = (String) JOptionPane.showInputDialog(null,
                                        "Escolha um produto:",
                                        "Atualizando preço",
                                        JOptionPane.QUESTION_MESSAGE,
                                        null, nomesProdutos.values().toArray(),
                                        nomesProdutos.values().toArray()[0]);
                                idProdutoSelecionado = Integer.parseInt(opcaoProduto.split(" - ")[0]);
                                break;
                            } catch (NullPointerException e) {
                                JOptionPane.showMessageDialog(null,
                                        "É necessário escolher um produto.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }

                        double novoPreco = 0;
                        while (true) {
                            try {
                                String novoPrecoStr = JOptionPane.showInputDialog(null,
                                        "Digite o novo preço do produto: ",
                                        "Atualizando Produto",
                                        JOptionPane.QUESTION_MESSAGE);
                                novoPreco = Double.parseDouble(novoPrecoStr);
                                if (novoPreco < 0) {
                                    JOptionPane.showMessageDialog(null,
                                            "Entrada inválida! Numeros negativos não são permitidos.",
                                            "ERRO",
                                            JOptionPane.ERROR_MESSAGE);
                                } else break;
                            } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(null,
                                        "Entrada inválida! Digite apenas números.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            } catch (NullPointerException e) {
                                JOptionPane.showMessageDialog(null,
                                        "Entrada inválida! Digite algo.",
                                        "ERRO",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }
                        Object[] infosProduto = produtos.get(idProdutoSelecionado);

                        infosProduto[PRECO] = novoPreco;
                        produtos.put(idProdutoSelecionado, infosProduto);

                        JOptionPane.showMessageDialog(null,
                                "preço do produto " + infosProduto[NOME] + " atualizado com sucesso! \n" +
                                        "Preço atual: " + String.format("R$ %.2f", (double) infosProduto[PRECO]),
                                "Atualização de Preço",
                                JOptionPane.PLAIN_MESSAGE);
                    }
                    break;

                case null:
                    looping = false;
                    break;
                default:
                    looping = false;
            }
        } while (looping);
    }
}