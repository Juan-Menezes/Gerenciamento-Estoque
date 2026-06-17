# Sistema de Gerenciamento de Estoque

## Sobre o Projeto

Desenvolvi este sistema de gerenciamento de estoque em Java utilizando a biblioteca Swing (`JOptionPane`) para interação gráfica com o usuário. O projeto foi criado com o objetivo de aplicar conceitos fundamentais da linguagem, permitindo o cadastro e controle de produtos de forma simples e eficiente.

Um dos principais desafios foi desenvolver toda a aplicação **sem utilizar Programação Orientada a Objetos (POO)** e **sem criar métodos auxiliares**, concentrando toda a lógica dentro do método principal. Mesmo com essas restrições, busquei manter o código organizado, legível e bem estruturado.

## Funcionalidades

- Cadastro de produtos;
- Listagem de todos os produtos;
- Busca de produtos por nome;
- Registro de entrada de estoque;
- Registro de saída de estoque;
- Atualização de preços;
- Exclusão de produtos;
- Listagem de produtos com estoque zerado;
- Cálculo do valor total do estoque.

## Destaques Técnicos

- Utilização de `HashMap` para armazenamento dos produtos;
- Tratamento de exceções para entradas inválidas;
- Validação de regras de negócio, como:
  - Impedir valores negativos;
  - Impedir saídas superiores ao estoque disponível;
  - Permitir exclusão apenas de produtos com estoque zerado;
- Interface gráfica construída com `JOptionPane`;
- Organização da lógica através de estruturas condicionais, laços de repetição e estrutura `switch-case`.

## Tecnologias Utilizadas

- Java
- Swing (`JOptionPane`)
- Collections Framework (`HashMap`)
