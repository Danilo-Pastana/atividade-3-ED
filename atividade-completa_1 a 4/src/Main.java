class NodeNome {
    String nome;
    NodeNome proximo;
    NodeNome(String nome) { this.nome = nome; }
}

class FilaClientes {
    NodeNome inicio, fim;

    void adicionar(String nome) {
        NodeNome novo = new NodeNome(nome);
        if (fim != null) fim.proximo = novo;
        fim = novo;
        if (inicio == null) inicio = novo;
    }

    String remover() {
        if (inicio == null) return null;
        String nome = inicio.nome;
        inicio = inicio.proximo;
        if (inicio == null) fim = null;
        return nome;
    }

    void exibir() {
        NodeNome atual = inicio;
        while (atual != null) {
            System.out.print(atual.nome + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}

class NodeNumero {
    int valor;
    NodeNumero proximo;
    NodeNumero(int valor) { this.valor = valor; }
}

class ListaNumeros {
    NodeNumero inicio, fim;

    void adicionar(int valor) {
        NodeNumero novo = new NodeNumero(valor);
        if (fim != null) fim.proximo = novo;
        fim = novo;
        if (inicio == null) inicio = novo;
    }

    void exibir() {
        NodeNumero atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println(" Fila de clientes ");
        FilaClientes fila = new FilaClientes();
        fila.adicionar("Danilo");
        fila.adicionar("Gustavo");
        fila.adicionar("Amanda");
        fila.exibir();

        fila.remover();
        fila.exibir();

        fila.adicionar("Pedro");
        fila.exibir();

        System.out.println(" Lista de números");
        ListaNumeros lista = new ListaNumeros();
        int[] numeros = {3, 16, 9, 10, 7, 30};
        for (int n : numeros) lista.adicionar(n);

        lista.exibir();

        int maiores10 = 0, somaMaior10 = 0, somaMenor10 = 0, pares = 0;
        NodeNumero atual = lista.inicio;
        while (atual != null) {
            int v = atual.valor;
            if (v > 10) {
                maiores10++;
                somaMaior10 += v;
            } else {
                somaMenor10 += v;
            }
            if (v % 2 == 0) pares++;
            atual = atual.proximo;
        }

        System.out.println("Números maiores que 10: " + maiores10);
        System.out.println("Soma maiores que 10: " + somaMaior10);
        System.out.println("Soma menores ou iguais a 10: " + somaMenor10);
        System.out.println("Números pares: " + pares);
    }
}

