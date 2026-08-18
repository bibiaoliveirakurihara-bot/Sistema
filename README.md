# Sistema 🚀🪐

Simulação em Java de produção de recursos essenciais para uma missão em Marte, utilizando dióxido de carbono (CO₂) e hidrogênio disponíveis localmente no planeta.

O projeto é dividido em dois módulos independentes, cada um simulando uma etapa crítica da sustentação de uma base marciana:

- **Produção de combustível** — simula a produção diária de combustível a partir de CO₂ e hidrogênio, e avalia se a quantidade produzida é suficiente para abastecer os foguetes da missão.
- **Produção de água para estufa** — simula a produção de água a partir de CO₂ e hidrogênio coletados, e verifica se ela é suficiente para sustentar o consumo diário dos módulos de uma estufa marciana.

## 📁 Estrutura do projeto

```
Sistema/
├── src/
│   ├── Main.java   # Programa de exemplo/boas-vindas
│   ├── gs1.java     # Simulador de produção de combustível
│   └── gs2.java     # Simulador de produção de água para estufa
├── GS2.iml          # Arquivo de módulo do IntelliJ IDEA
└── .gitignore
```

## ⚙️ Como funciona

### `gs1.java` — Produção de combustível

Recebe do usuário:
- Quantidade de CO₂ disponível por dia
- Quantidade de hidrogênio disponível por dia
- Quantidade de foguetes da missão
- Quantidade de combustível necessária por foguete
- Quantidade de dias de produção

O programa simula a produção diária (armazenada em um vetor), soma o total produzido ao longo dos dias e compara com a demanda total da missão (foguetes × combustível por foguete), gerando um relatório com o status final:

- **Combustível suficiente para a missão**
- **Combustível parcialmente suficiente**
- **Combustível insuficiente para a missão**

### `gs2.java` — Produção de água para a estufa

Recebe do usuário:
- Quantidade de CO₂ coletado da atmosfera marciana
- Quantidade de hidrogênio disponível
- Quantidade de módulos da estufa
- Consumo diário de água por módulo
- Quantidade de dias de operação desejados

O programa valida cada entrada (rejeitando valores inválidos), calcula a água produzida a partir do CO₂ e hidrogênio disponíveis, simula o consumo diário total da estufa ao longo dos dias informados e gera um relatório com o status:

- **Produção suficiente para operação total da estufa**
- **Produção parcial: operação limitada da estufa**
- **Produção insuficiente para sustentar a estufa**

### `Main.java`

Um pequeno programa de exemplo gerado pelo IntelliJ IDEA, usado para testes e demonstração inicial do ambiente Java.

## 🛠️ Tecnologias

- **Java** (uso de `Scanner` para entrada de dados via console)

## ▶️ Como executar

1. Certifique-se de ter o **JDK** instalado (Java 8+).
2. Compile o arquivo desejado:
   ```bash
   javac src/gs1.java
   # ou
   javac src/gs2.java
   ```
3. Execute:
   ```bash
   java -cp src gs1
   # ou
   java -cp src gs2
   ```
4. Insira os dados solicitados no console para visualizar o relatório gerado.

> Alternativamente, o projeto pode ser aberto diretamente no **IntelliJ IDEA** (arquivo `GS2.iml` incluído) e executado pela própria IDE.
