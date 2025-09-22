public class Teste {
    public static void main(String[] args) {
        PilhasColoridas<Integer> pilhas = new PilhasColoridas<>();

        // Empilha elementos na pilha vermelha
        for (int i = 0; i < 8; i++) pilhas.pushVermelho(i);

        // Empilha elementos na pilha preta
        for (int i = 100; i < 106; i++) pilhas.pushPreto(i);

        System.out.println("Capacidade após inserções: " + pilhas.capacidade());

        // Desempilha um de cada cor
        System.out.println("Pop Vermelho: " + pilhas.popVermelho());
        System.out.println("Pop Preto: " + pilhas.popPreto());

        System.out.println("Capacidade final: " + pilhas.capacidade());
    }
}