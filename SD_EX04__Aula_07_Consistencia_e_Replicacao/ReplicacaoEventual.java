// Simulação de replicação eventual usando threads em Java
// Objetivo: Demonstrar como múltiplos nós podem propagar atualizações com atraso

import java.util.concurrent.*;

public class ReplicacaoEventual {

    // Mapa que representa as réplicas de dados em três nós
    private static ConcurrentHashMap<String, String> replicas = new ConcurrentHashMap<>();

    public static void main(String[] args) {
        // Inicializa os nós com valores vazios
        replicas.put("A", "");
        replicas.put("B", "");
        replicas.put("C", "");

        // Inicia replicações de dois nós em sequência com delays
        replicar("A", "Valor1");
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        replicar("B", "Valor2");

        // Aguarda propagação dos valores
        try { Thread.sleep(5000); } catch (InterruptedException e) {}

        // Exibe o estado final das réplicas
        System.out.println("\nEstado final das réplicas:");
        replicas.forEach((k, v) -> System.out.println(k + ": " + v));
    }

    // Função que simula a atualização de um nó e sua propagação
    public static void replicar(String origem, String valor) {
        System.out.println("[" + origem + "] Atualizando localmente para '" + valor + "'");
        replicas.put(origem, valor);

        // Cria propagação para os demais nós com atraso aleatório
        for (String destino : replicas.keySet()) {
            if (!destino.equals(origem)) {
                int delay = (int) (1000 + Math.random() * 2000); // entre 1s e 3s
                new Thread(() -> {
                    try {
                        Thread.sleep(delay);
                        replicas.put(destino, valor);
                        System.out.println("[" + destino + "] Réplica recebeu valor '" + valor + "' após " + delay + "ms");
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }).start();
            }
        }
    }
}