package br.com.tarefa;

import br.com.tarefa.annotation.Tabela;
import br.com.tarefa.model.Cliente;
import br.com.tarefa.model.Produto;

public class Main {
    public static void main(String[] args) {
        imprimirNomeTabela(Cliente.class);
        imprimirNomeTabela(Produto.class);
    }

    private static void imprimirNomeTabela(Class<?> classe) {
        Tabela tabela = classe.getAnnotation(Tabela.class);

        if (tabela != null) {
            System.out.println("Classe: " + classe.getSimpleName());
            System.out.println("Nome da tabela: " + tabela.value());
        }
    }
}
