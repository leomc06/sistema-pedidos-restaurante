# Documento Arquitetural - Parte 2

## Contexto

O projeto parte de um sistema de pedidos para restaurante. O cliente escaneia o QR Code da mesa, visualiza o cardapio digital, adiciona itens, confirma o pedido e a cozinha recebe um ticket. O caixa consulta a conta da mesa e, apos pagamento, fecha a conta bloqueando a mesa ate a liberacao manual.

## Camadas

- `domain`: regras centrais de mesa, cardapio, pedido e item.
- `application`: casos de uso de abertura de pedido, confirmacao e fechamento de conta.
- `patterns.abstractfactory`: criacao de familias de comunicacao.
- `patterns.adapter`: integracao com leitor legado de QR Code.
- `patterns.visitor`: relatorios gerenciais sobre pedidos.
- `test`: testes JUnit 5 com stubs.

## Padrao Criacional: Abstract Factory

### Problema Identificado

A Parte 1 possui atores operacionais diferentes, como cozinha e caixa. Cada um precisa receber documentos em formatos diferentes. Se o servico de pedido criar diretamente classes de ticket ou recibo, ficara acoplado aos canais concretos.

### Solucao Proposta

Criar a fabrica abstrata `CommunicationFactory`, responsavel por produzir:

- `MessageSender`
- `OrderDocumentFormatter`

As fabricas concretas sao `KitchenCommunicationFactory` e `CashierCommunicationFactory`.

### Justificativa Tecnica

O padrao permite variar familias de objetos relacionadas sem alterar o servico principal.

### Por Que Usar o Padrao

Porque cozinha e caixa usam produtos relacionados, mas com objetivos diferentes: ticket operacional detalhado e recibo financeiro compacto.

### Impacto Arquitetural

O `OrderService` depende de abstracoes. Novos canais, como garcom ou painel gerencial, podem ser adicionados com novas fabricas.

### Vantagens

- Reduz acoplamento.
- Organiza variacoes de comunicacao.
- Facilita testes com mocks.

### Possiveis Limitacoes

- Aumenta o numero de classes.
- Pode ser excessivo se o sistema tiver apenas um canal.

### Diagrama Mermaid

```mermaid
classDiagram
    class CommunicationFactory {
        <<interface>>
        +createSender() MessageSender
        +createFormatter() OrderDocumentFormatter
    }
    class KitchenCommunicationFactory
    class CashierCommunicationFactory
    class MessageSender {
        <<interface>>
        +send(String, String)
    }
    class OrderDocumentFormatter {
        <<interface>>
        +format(Order) String
    }
    class KitchenTicketFormatter
    class CashierReceiptFormatter
    class InMemoryMessageSender

    CommunicationFactory <|.. KitchenCommunicationFactory
    CommunicationFactory <|.. CashierCommunicationFactory
    MessageSender <|.. InMemoryMessageSender
    OrderDocumentFormatter <|.. KitchenTicketFormatter
    OrderDocumentFormatter <|.. CashierReceiptFormatter
    KitchenCommunicationFactory ..> KitchenTicketFormatter
    CashierCommunicationFactory ..> CashierReceiptFormatter
```

### Codigo Java Correspondente

```java
public interface CommunicationFactory {
    MessageSender createSender();
    OrderDocumentFormatter createFormatter();
}

public class KitchenCommunicationFactory implements CommunicationFactory {
    public MessageSender createSender() {
        return new InMemoryMessageSender("KITCHEN_PANEL");
    }

    public OrderDocumentFormatter createFormatter() {
        return new KitchenTicketFormatter();
    }
}
```

## Padrao Estrutural: Adapter

### Problema Identificado

O requisito RF0001 exige leitura de QR Code da mesa. O leitor legado simulado retorna texto bruto, como `TABLE:05`, enquanto a aplicacao precisa de uma `RestaurantTable`.

### Solucao Proposta

Criar `QrCodeTableAccessAdapter`, que implementa `TableAccessGateway` e converte a resposta do `LegacyQrCodeReader` para o objeto de dominio.

### Justificativa Tecnica

O adapter protege a aplicacao contra detalhes do leitor legado e centraliza validacao/conversao.

### Por Que Usar o Padrao

Porque ha uma classe existente com interface incompatibilel com a interface esperada pela aplicacao.

### Impacto Arquitetural

O `OrderService` usa uma porta interna e nao conhece o formato do QR Code legado.

### Vantagens

- Isola integracao externa.
- Facilita troca futura do leitor.
- Permite stubs nos testes.

### Possiveis Limitacoes

- Conversoes incorretas podem gerar erro de mesa.
- O adapter precisa ser atualizado se o formato legado mudar.

### Diagrama Mermaid

```mermaid
classDiagram
    class TableAccessGateway {
        <<interface>>
        +findTableByQrCode(String) RestaurantTable
    }
    class QrCodeTableAccessAdapter {
        -LegacyQrCodeReader legacyReader
        +findTableByQrCode(String) RestaurantTable
    }
    class LegacyQrCodeReader {
        +decode(String) String
    }
    class OrderService
    class RestaurantTable

    TableAccessGateway <|.. QrCodeTableAccessAdapter
    QrCodeTableAccessAdapter --> LegacyQrCodeReader
    QrCodeTableAccessAdapter --> RestaurantTable
    OrderService --> TableAccessGateway
```

### Codigo Java Correspondente

```java
public class QrCodeTableAccessAdapter implements TableAccessGateway {
    private final LegacyQrCodeReader legacyReader;

    public RestaurantTable findTableByQrCode(String qrCode) {
        String payload = legacyReader.decode(qrCode);
        if (!payload.startsWith("TABLE:")) {
            throw new IllegalArgumentException("QR Code invalido para mesa.");
        }
        int number = Integer.parseInt(payload.substring("TABLE:".length()));
        return new RestaurantTable(number, TableStatus.AVAILABLE);
    }
}
```

## Padrao Comportamental: Visitor

### Problema Identificado

O requisito RF0011 pede relatorios de pedidos, faturamento e itens mais pedidos. Colocar essas regras dentro de `Order` e `OrderItem` deixaria as entidades misturadas com logica gerencial.

### Solucao Proposta

Aplicar Visitor com `OrderVisitor`, `RevenueReportVisitor` e `PopularItemsVisitor`.

### Justificativa Tecnica

O Visitor adiciona operacoes sobre uma estrutura de objetos existente sem alterar diretamente as entidades.

### Por Que Usar o Padrao

Porque os pedidos e itens formam uma estrutura estavel, mas relatorios podem variar.

### Impacto Arquitetural

Novos relatorios podem ser criados como novas classes visitor.

### Vantagens

- Entidades mais focadas.
- Relatorios testaveis isoladamente.
- Boa extensibilidade para novas analises.

### Possiveis Limitacoes

- Se muitos novos tipos de elemento surgirem, a interface `OrderVisitor` precisara mudar.
- Pode ser verboso para operacoes simples.

### Diagrama Mermaid

```mermaid
classDiagram
    class OrderElement {
        <<interface>>
        +accept(OrderVisitor)
    }
    class OrderVisitor {
        <<interface>>
        +visit(Order)
        +visit(OrderItem)
    }
    class Order
    class OrderItem
    class RevenueReportVisitor
    class PopularItemsVisitor

    OrderElement <|.. Order
    OrderElement <|.. OrderItem
    OrderVisitor <|.. RevenueReportVisitor
    OrderVisitor <|.. PopularItemsVisitor
    Order --> OrderItem
    Order ..> OrderVisitor
    OrderItem ..> OrderVisitor
```

### Codigo Java Correspondente

```java
public class PopularItemsVisitor implements OrderVisitor {
    private final Map<String, Integer> quantitiesByItem = new HashMap<>();

    public void visit(Order order) {
    }

    public void visit(OrderItem item) {
        quantitiesByItem.merge(item.getMenuItem().getName(), item.getQuantity(), Integer::sum);
    }
}
```

## Estrategia de Testes

A suite possui 15 testes unitarios com JUnit 5. Ela cobre:

- Validos: pedido, QR Code, fabricas, formatadores, relatorios e conta.
- Alternativos: pedido abaixo de R$ 10,00 e QR Code invalido.
- Excecoes: item indisponivel, quantidade invalida e mesa bloqueada.
- Stubs: leitor de QR Code legado.
- Stubs: comunicacao com cozinha no `OrderService`.

## Estrategia Git

Branches:

- `main`
- `develop`
- `feature/domain-restaurante`
- `feature/adapter-qrcode`
- `feature/abstract-factory-comunicacao`
- `feature/visitor-relatorios`
- `feature/testes-junit`
- `docs/parte2`

Commits:

1. `chore(project): configurar maven com junit`
2. `feat(domain): criar mesa cardapio pedido e item`
3. `feat(adapter): adaptar leitor legado de qr code`
4. `feat(abstract-factory): criar comunicacao de cozinha e caixa`
5. `feat(visitor): criar relatorios de faturamento e itens populares`
6. `feat(application): adicionar servicos de pedido e conta`
7. `test(domain): cobrir regras de pedido mesa e cardapio`
8. `test(adapter): validar acesso por qr code com stub`
9. `test(patterns): testar fabricas e visitors`
10. `test(application): validar confirmacao com stubs`
11. `docs(project): documentar arquitetura testes e git`

