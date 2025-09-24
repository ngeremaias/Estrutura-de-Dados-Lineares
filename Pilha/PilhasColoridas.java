// push coloca um novo elemento no topo da pilha
// pop remove e retorna o elemento do topo da pilha
// peek olha o elemento do topo mas não retira


public class PilhasColoridas<T> {
    private T[] dados; // Array que guarda os elementos. T é genérico (representa o topo): a pilha pode guardar Integer, String, ou qualquer tipo.
    private int topoVermelho; // Índice do próximo local livre para a pilha vermelha (começa em 0, cresce para a direita).
    private int topoPreto; // Índice do próximo local livre para a pilha preta (começa no final do array, cresce para a esquerda).
    private static final int CAPACIDADE_INICIAL = 10; // tamanho mínimo inicial do array.

    @SuppressWarnings("unchecked")
    public PilhasColoridas() {
        dados = (T[]) new Object[CAPACIDADE_INICIAL];
        topoVermelho = 0; // Primeiro índice livre da pilha vermelha é 0.
        topoPreto = dados.length - 1; // Primeiro índice livre da pilha preta é o último índice do array.
    }

    public void pushVermelho(T item) {
        if (isCheio()) expandir(); // Verifica se não há espaço (isCheio()); se estiver cheio, chama expandir() para dobrar o array.
        dados[topoVermelho++] = item; // operador post-incremento: coloca em dados[topoVermelho] e depois soma 1 a topoVermelho. Isso faz o topo apontar para o próximo espaço livre.
    }
    

    public T popVermelho() {
        if (isEmptyVermelho()) throw new IllegalStateException("Pilha vermelha vazia!"); // Verifica se a pilha vermelha está vazia; se sim, lança um erro (exceção).
        T item = dados[--topoVermelho]; // Decrementa o índice antes de acessar — porque o topo atual aponta para próximo livre; para retirar o elemento, voltamos ao índice do último elemento.
        dados[topoVermelho] = null; //  null = ajuda o coletor de lixo (liberar memória).
        reduzirSeNecessario(); // É chamado para possivelmente diminuir o array se estiver subutilizado.
        return item;
    }
    // mostra o elemento do topo sem removê-lo.
    public T peekVermelho() {
        if (isEmptyVermelho()) throw new IllegalStateException("Pilha vermelha vazia!");
        return dados[topoVermelho - 1];
    }
    // Verifica se o topo vermelho está sem nenhum elemento.
    public boolean isEmptyVermelho() {
        return topoVermelho == 0;
    }
    // Armazena em dados[ topoPreto ] e depois decrementa topoPreto para que a pilha preta cresça para a esquerda.
    public void pushPreto(T item) {
        if (isCheio()) expandir();
        dados[topoPreto--] = item;
    }
    // Aponta para o próximo espaço livre à esquerda do bloco de elementos pretos; para retirar o elemento, temos que avançar uma posição para a direita e lermos.
    public T popPreto() {
        if (isEmptyPreto()) throw new IllegalStateException("Pilha preta vazia!");
        T item = dados[++topoPreto];
        dados[topoPreto] = null;
        reduzirSeNecessario();
        return item;
    }
    // Retorna o elemento do topo preto.
    public T peekPreto() {
        if (isEmptyPreto()) throw new IllegalStateException("Pilha preta vazia!");
        return dados[topoPreto + 1];
    }
    // Verifica se o topo preto ainda está na posição inicial vazia
    public boolean isEmptyPreto() {
        return topoPreto == dados.length - 1;
    }
    // O array está cheio quando o índice de próximo livre da pilha vermelha passa do índice de próximo livre da pilha preta
    private boolean isCheio() {
        return topoVermelho > topoPreto;
    }
    // topoVermelho já é o número de elementos vermelhos (porque começa em 0 e cresce)
    // dados.length - 1 - topoPreto é o número de elementos pretos (por conta de como topoPreto é mantido).
    //Soma dá total de elementos em ambas as pilhas.
    private int tamanhoTotal() {
        return topoVermelho + (dados.length - 1 - topoPreto);
    }
    // cria um novo array com o dobro do tamanho, copia os elementos vermelhos para o começo (na mesma ordem) e copia os elementos pretos para o final do novo array (mantendo a ordem de topo).
    // j percorre o final do novo array para posicionar os elementos pretos no mesmo layout (do topo em direção esquerda).
    // Após copiar, ajusta topoPreto para apontar ao próximo índice livre apropriado no array novo.
    @SuppressWarnings("unchecked")
    private void expandir() {
        int novaCapacidade = dados.length * 2;
        T[] novo = (T[]) new Object[novaCapacidade];

        for (int i = 0; i < topoVermelho; i++) {
            novo[i] = dados[i];
        }

        int j = novaCapacidade - 1;
        for (int i = dados.length - 1; i > topoPreto; i--) {
            novo[j--] = dados[i];
        }

        topoPreto = j;
        dados = novo;
    }
    // cria um array menor (metade do atual, mas não menor que a inicial), copia as duas pilhas mantendo o mesmo layout (vermelho no começo, preto no fim), e ajusta topoPreto.
    @SuppressWarnings("unchecked")
    private void reduzirSeNecessario() {
        int tamanho = tamanhoTotal();
        if (dados.length > CAPACIDADE_INICIAL && tamanho <= dados.length / 3) {
            int novaCapacidade = Math.max(dados.length / 2, CAPACIDADE_INICIAL);
            T[] novo = (T[]) new Object[novaCapacidade];

            for (int i = 0; i < topoVermelho; i++) {
                novo[i] = dados[i];
            }

            int j = novaCapacidade - 1;
            for (int i = dados.length - 1; i > topoPreto; i--) {
                novo[j--] = dados[i];
            }

            topoPreto = j;
            dados = novo;
        }
    }
    // Retorna a capacidade atual do array
    //(útil para ver quando ocorreu expansão/redução).
    public int capacidade() {
        return dados.length;
    }
}