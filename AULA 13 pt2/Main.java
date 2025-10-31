import java.util.Random;

class No {
    int valor;
    No anterior;
    No proximo;

    public No(int valor) {
        this.valor = valor;
        this.anterior = null;
        this.proximo = null;
    }
}

class ListaDuplamenteEncadeada {
    private No inicio;
    private No fim;

    public ListaDuplamenteEncadeada() {
        this.inicio = null;
        this.fim = null;
    }

    
    public void inserirOrdenado(int valor) {
        No novo = new No(valor);

        if (inicio == null) { 
            inicio = fim = novo;
            return;
        }

        
        if (valor <= inicio.valor) {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
            return;
        }

        
        if (valor >= fim.valor) {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
            return;
        }

        
        No atual = inicio;
        while (atual != null && atual.valor < valor) {
            atual = atual.proximo;
        }

       
        novo.proximo = atual;
        novo.anterior = atual.anterior;
        atual.anterior.proximo = novo;
        atual.anterior = novo;
    }

    
    public void imprimirCrescente() {
        No atual = inicio;
        System.out.print("Lista (Crescente): ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }

    
    public void imprimirDecrescente() {
        No atual = fim;
        System.out.print("Lista (Decrescente): ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.anterior;
        }
        System.out.println();
    }

    
    public void removerPrimos() {
        No atual = inicio;
        while (atual != null) {
            if (ehPrimo(atual.valor)) {
                No anterior = atual.anterior;
                No proximo = atual.proximo;

                if (anterior != null) anterior.proximo = proximo;
                else inicio = proximo;

                if (proximo != null) proximo.anterior = anterior;
                else fim = anterior;
            }
            atual = atual.proximo;
        }
    }

    
    private boolean ehPrimo(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int[] vetor = new int[1000];
        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();

        
        System.out.println("Vetor gerado:");
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(19999) - 9999;
            System.out.print(vetor[i] + " ");
        }
        System.out.println("\n");

        
        for (int num : vetor) {
            lista.inserirOrdenado(num);
        }

        
        lista.imprimirCrescente();
        lista.imprimirDecrescente();

        
        lista.removerPrimos();
        System.out.println("\nApós remover números primos:");
        lista.imprimirCrescente();
    }
}
