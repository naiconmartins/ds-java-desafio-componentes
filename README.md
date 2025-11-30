# 📦 Desafio: Componentes e Injeção de Dependência
### Formação Java Spring Professional — DevSuperior

Este projeto implementa um sistema para calcular o valor total de um pedido, aplicando desconto e frete conforme regras definidas no desafio.

---

## 📘 Descrição do Desafio
 
**Desafio**: Você deve criar um sistema para calcular o valor total de um pedido, considerando uma porcentagem de desconto e o frete. O cálculo do valor total do pedido consiste em aplicar o desconto ao valor básico do pedido, e adicionar o valor do frete. A regra para cálculo do frete é a seguinte:

| Valor básico do pedido | Frete |
|------------------------|--------|
| Abaixo de R$ 100.00 | R$ 20.00 |
| De R$ 100.00 até R$ 200.00 (exclusive) | R$ 12.00 |
| R$ 200.00 ou mais | Grátis |

A saída deve ser exibida no **log do terminal**.

---

## 🧩 Arquitetura

O projeto deve utilizar **componentes Spring Boot** com injeção de dependência.

