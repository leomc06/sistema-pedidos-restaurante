# Tabela com 15 Casos de Teste

| ID | Requisito relacionado | Classe de teste | Cenario | Tipo | Entrada | Resultado esperado |
|---|---|---|---|---|---|---|
| CT01 | RF0003/RF0008 | `RestaurantDomainTest` | Calcular total do pedido | Valido | 2 burgers de 30.00 e 1 suco de 8.00 | Total igual a 68.00 |
| CT02 | RF0010 | `RestaurantDomainTest` | Cadastrar item sem nome | Excecao | Nome em branco | Lanca `IllegalArgumentException` |
| CT03 | RF0003 | `RestaurantDomainTest` | Adicionar item indisponivel ao pedido | Excecao | Item com `available=false` | Lanca `IllegalArgumentException` |
| CT04 | RF0003 | `RestaurantDomainTest` | Adicionar quantidade invalida | Excecao | Quantidade 0 | Lanca `IllegalArgumentException` |
| CT05 | RD0003 | `RestaurantDomainTest` | Bloquear mesa apos pagamento | Alternativo | Mesa fechada no caixa | Mesa fica `BLOCKED` e nao aceita ocupacao |
| CT06 | RF0004 | `RestaurantDomainTest` | Adicionar item apos confirmacao | Excecao | Pedido ja confirmado | Lanca `IllegalStateException` |
| CT07 | RF0001 | `QrCodeTableAccessAdapterTest` | Identificar mesa via QR Code com stub | Valido | Payload `TABLE:12` | Mesa 12 retornada |
| CT08 | RF0001 | `QrCodeTableAccessAdapterTest` | Rejeitar payload invalido | Excecao | Payload `INVALID` | Lanca `IllegalArgumentException` |
| CT09 | RF0005 | `CommunicationFactoryTest` | Criar familia de comunicacao da cozinha | Valido | `KitchenCommunicationFactory` | Cria sender e formatter da cozinha |
| CT10 | RF0005 | `CommunicationFactoryTest` | Formatar ticket da cozinha | Valido | Pedido da mesa 5 com burger | Ticket contem mesa e itens |
| CT11 | RF0011 | `ReportVisitorTest` | Calcular faturamento | Valido | Pedido com total 65.80 | Visitor retorna 65.80 |
| CT12 | RF0011 | `ReportVisitorTest` | Contabilizar itens mais pedidos | Valido | Burger 2x e Suco 3x | Mapa retorna quantidades corretas |
| CT13 | RF0001 | `OrderServiceTest` | Abrir pedido por QR Code | Valido | Gateway retorna mesa 5 | Pedido criado e mesa ocupada |
| CT14 | RF0004/RF0005 | `OrderServiceTest` | Confirmar pedido usando stubs | Valido | Pedido valido e formatador simulado | Pedido confirmado e ticket enviado |
| CT15 | RD0002 | `OrderServiceTest` | Rejeitar pedido abaixo do minimo | Alternativo | Pedido de R$ 5,00 | Lanca excecao e nao envia para cozinha |

