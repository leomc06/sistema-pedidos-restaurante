# Sistema de Pedidos para Restaurante - Parte 2

Projeto Java academico evoluido a partir da Parte 1. O dominio representa um restaurante com pedido digital por QR Code, cardapio, envio para cozinha, conta por mesa e relatorios gerenciais.

O foco desta entrega nao e interface grafica, banco de dados ou sistema completo. O foco e arquitetura, padroes GoF, testes, JavaDoc, qualidade e versionamento.

## Base da Parte 1

Materiais analisados:

- Dicionario de dados do Sistema de Pedidos para Restaurante.
- Planilha de requisitos funcionais, nao funcionais e regras de dominio.
- Termo de abertura do projeto.
- DFD com fluxo de QR Code, cardapio digital, pedido, cozinha e mesa.

Principais requisitos considerados:

- RF0001: escanear QR Code da mesa.
- RF0002: visualizar cardapio digital.
- RF0003: adicionar itens ao pedido.
- RF0004: confirmar pedido.
- RF0005: cozinha receber pedido.
- RF0006: atualizar status.
- RF0008: visualizar conta da mesa.
- RF0009: fechar conta da mesa.
- RF0011: gerar relatorio de pedidos.
- RD0002: pedido minimo de R$ 10,00.
- RD0003: mesa bloqueada apos fechamento de conta.

## Padroes GoF Aplicados

### Abstract Factory

Pacote: `br.com.restaurante.patterns.abstractfactory`

Cria familias de comunicacao operacional:

- `KitchenCommunicationFactory`: gera ticket detalhado para cozinha.
- `CashierCommunicationFactory`: gera recibo compacto para caixa.
- Produtos abstratos: `MessageSender` e `OrderDocumentFormatter`.

### Adapter

Pacote: `br.com.restaurante.patterns.adapter`

Adapta o leitor legado `LegacyQrCodeReader` para a porta limpa `TableAccessGateway`, usada pela aplicacao para abrir pedido por QR Code.

### Visitor

Pacote: `br.com.restaurante.patterns.visitor`

Permite gerar relatorios sobre pedidos e itens sem inserir logica gerencial nas entidades:

- `RevenueReportVisitor`: calcula faturamento.
- `PopularItemsVisitor`: contabiliza itens mais pedidos.

## Como Executar

Requisitos:

- Java 17.
- Maven 3.8 ou superior.

Compilar:

```bash
mvn clean compile
```

Executar os testes:

```bash
mvn test
```

Executar a classe demonstrativa pela IDE:

```text
br.com.restaurante.Main
```

## Estrutura de Pastas

```text
.
├── pom.xml
├── README.md
├── docs
│   ├── arquitetura.md
│   └── casos-de-teste.md
├── src
│   ├── main
│   │   └── java/br/com/restaurante
│   │       ├── Main.java
│   │       ├── application
│   │       │   ├── BillService.java
│   │       │   ├── OrderConfirmationResult.java
│   │       │   └── OrderService.java
│   │       ├── domain
│   │       │   ├── MenuItem.java
│   │       │   ├── Order.java
│   │       │   ├── OrderItem.java
│   │       │   └── RestaurantTable.java
│   │       └── patterns
│   │           ├── abstractfactory
│   │           ├── adapter
│   │           └── visitor
│   └── test
│       └── java/br/com/restaurante
```

## Testes

Foram criados 15 testes unitarios com JUnit 5:

- Cenarios validos: total do pedido, QR Code, fabricas, relatorios e confirmacao.
- Cenarios alternativos: pedido abaixo do minimo e QR Code invalido.
- Cenarios de excecao: item indisponivel, quantidade invalida, mesa bloqueada.
- Stub manual: leitor de QR Code legado simulado.
- Stubs: validacao do envio de ticket para cozinha sem depender de servicos externos.

## Estrategia de Versionamento Git

### Branches

- `main`: entrega final estavel.
- `develop`: integracao das entregas.
- `feature/domain-restaurante`: entidades de mesa, cardapio e pedido.
- `feature/abstract-factory-comunicacao`: familias de cozinha e caixa.
- `feature/adapter-qrcode`: adaptacao do leitor legado de QR Code.
- `feature/visitor-relatorios`: relatorios de faturamento e itens populares.
- `feature/testes-junit`: testes unitarios, stubs e mocks.
- `docs/parte2`: README, JavaDoc e documento arquitetural.

### Conventional Commits

Formato:

```text
tipo(escopo): descricao curta
```

Tipos recomendados:

- `feat`: funcionalidade nova.
- `test`: testes.
- `docs`: documentacao.
- `refactor`: melhoria interna.
- `chore`: configuracao.

### Sugestao de Commits Incrementais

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

### Evidencia de Merges

Use merge com `--no-ff` para preservar a integracao das branches:

```bash
git checkout develop
git merge --no-ff feature/domain-restaurante
git merge --no-ff feature/adapter-qrcode
git merge --no-ff feature/abstract-factory-comunicacao
git merge --no-ff feature/visitor-relatorios
git merge --no-ff feature/testes-junit
git checkout main
git merge --no-ff develop
```

### Divisao Entre Integrantes

- Integrante 1: dominio de mesa, pedido e cardapio.
- Integrante 2: Adapter do QR Code e abertura de pedido.
- Integrante 3: Abstract Factory de cozinha e caixa.
- Integrante 4: Visitor de relatorios.
- Integrante 5: testes, README, JavaDoc e revisao final.
