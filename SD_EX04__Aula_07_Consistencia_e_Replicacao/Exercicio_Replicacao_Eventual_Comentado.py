# Simulação de replicação eventual entre três nós usando threads
# Objetivo: Demonstrar como valores propagam com atraso, criando inconsistência temporária

import threading
import time
import random

# Estrutura de dados compartilhada entre os nós (representando réplicas)
replicas = {'A': '', 'B': '', 'C': ''}

# Função que simula a replicação do valor a partir de um nó origem
def replicar(origem, valor):
    print(f"[{origem}] Atualizando localmente para '{valor}'")
    replicas[origem] = valor

    # Envia valor para os demais nós com atraso aleatório (simulando latência de rede)
    for no in replicas:
        if no != origem:
            delay = random.uniform(5, 8)  # atraso entre 1 e 3 segundos
            threading.Timer(delay, lambda: atualizar(no, valor)).start()
            print(f"[{origem}] Agendando envio para {no} com atraso de {delay:.2f}s")

# Função que aplica a atualização em uma réplica
def atualizar(no, valor):
    replicas[no] = valor
    print(f"[{no}] Réplica recebeu valor '{valor}'")

# Execução do experimento
replicar('A', 'Dado1')       # Primeiro nó envia dado
time.sleep(1)                # Espera 1 segundo antes da próxima atualização
replicar('B', 'Dado2')       # Outro nó atualiza o mesmo dado com outro valor

# Tempo de espera para permitir que todas as réplicas atualizem
time.sleep(5)

# Exibe o estado final das réplicas
print("Estado final das réplicas:", replicas)