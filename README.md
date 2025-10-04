# 🧩 Exercício Resolvido – Herança e Polimorfismo

Este projeto foi desenvolvido como parte dos estudos de Programação Orientada a Objetos em Java, com foco nos conceitos de herança, polimorfismo e listas.

![Java](https://img.shields.io/badge/Java-17-orange?logo=java&logoColor=white)
![IDE](https://img.shields.io/badge/IDE-IntelliJ%20IDEA-purple?logo=intellij-idea)
![Status](https://img.shields.io/badge/Status-Concluído-brightgreen)

---

## 📝Descrição do Exercício

Uma empresa possui funcionários próprios e terceirizados.  
Para cada funcionário, é necessário registrar:

- **Nome**  
- **Horas trabalhadas**  
- **Valor por hora**

Funcionários terceirizados também possuem uma **despesa adicional**, e o pagamento total deles inclui um bônus de **110% dessa despesa**.

O programa deve:

1. Ler os dados de **N funcionários** (informado pelo usuário).  
2. Armazená-los em uma **lista**.  
3. Exibir o **nome e o pagamento** de cada funcionário na mesma ordem em que foram digitados.

---

## 🛠️Tecnologias e Conceitos Praticados

- **Herança de classe**
    - `OutsourcedEmployee` é um `Employee`.
- **Herança (`extends`)**
- **Polimorfismo e sobrescrita de métodos (`@Override`)**
- **Encapsulamento**
- **Listas (`List`, `ArrayList`)**
- **Leitura de dados com `Scanner`**
- **Uso de laços e condicionais**

---

## 💻Exemplo de Execução

```text
Enter the number of employees: 3

Employee #1 data:
Outsourced (y/n)? n
Name: Alex
Hours: 50
Value per hour: 20.00

Employee #2 data:
Outsourced (y/n)? y
Name: Bob
Hours: 100
Value per hour: 15.00
Additional charge: 200.00

Employee #3 data:
Outsourced (y/n)? n
Name: Maria
Hours: 60
Value per hour: 20.00

PAYMENTS:
Alex - $ 1000.00
Bob - $ 1720.00
Maria - $ 1200.00
```

---

## 📂Estrutura do Projeto

- `entities/Employee.java` → Representa um funcionário genérico, com nome, horas - trabalhadas e valor por hora.
Contém o método `payment()` responsável por calcular o valor total a ser pago.

- `entities/OutsourcedEmployee.java` → Representa um funcionário terceirizado.
Herda de `Employee` e adiciona o atributo `additionalCharge`, além de sobrescrever o método `payment()` para incluir o bônus de 110% sobre a despesa adicional.

- `application/Main.java` → Ponto de entrada do programa.
Lê os dados dos funcionários (número, tipo, nome, horas e valor por hora), armazena em uma lista e exibe o pagamento de cada um.

---

## 📚 Fonte do exercício

Exercício adaptado do curso do Prof. Dr. Nélio Alves – Programação Orientada a Objetos em Java.
Material original disponível em: github.com/acenelio/inheritance4-java
