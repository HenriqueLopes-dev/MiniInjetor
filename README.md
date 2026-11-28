# Mini-Injetor

## Sobre o projeto

O Mini-Injetor é um protótipo de contêiner de Inversão de Controle (IoC), desenvolvido em Java puro, com o objetivo de demonstrar os mecanismos utilizados por frameworks de Injeção de Dependências, como o Spring Framework.

O projeto utiliza a Reflection API para descobrir classes, inspecionar anotações, instanciar objetos e injetar dependências em atributos privados.

Sua implementação busca reproduzir, de forma simplificada, algumas das responsabilidades de um contêiner IoC.

## Funcionalidades

- **Descoberta de classes:** identifica a classe que contém o método `main`, obtém o pacote raiz da aplicação e realiza a varredura dos arquivos `.class`.
- **Inspeção de anotações:** utiliza Reflection API para identificar classes e membros anotados.
- **Instanciação reflexiva:** cria objetos utilizando `getDeclaredConstructor().newInstance()`.
- **Gerenciamento de instâncias:** mantém os objetos criados em um registro centralizado baseado em `Map<Class<?>, Object>`, seguindo um comportamento Singleton.
- **Injeção de dependências:** identifica atributos privados anotados com `@MeuAutowired` e injeta as dependências correspondentes.
- **Métodos de inicialização:** executa métodos anotados com `@MeuPost` por meio de `Method.invoke()`.

## Funcionamento

O processo de inicialização do protótipo é dividido nas seguintes etapas:

1. Identificação da classe principal e obtenção do pacote raiz da aplicação.
2. Conversão do pacote raiz em um caminho de diretórios e varredura dos arquivos `.class`.
3. Carregamento das classes encontradas por meio de `Class.forName()`.
4. Inspeção dos metadados e identificação das classes gerenciadas pelo contêiner.
5. Instanciação dos objetos e armazenamento das referências no registro centralizado.
6. Identificação dos atributos anotados com `@MeuAutowired` e injeção das dependências.
7. Execução dos métodos anotados com `@MeuPost`.

## Tecnologias

- Java 21
- Maven
- Java Reflection API

O protótipo foi desenvolvido em Java puro, sem dependências externas.

## Execução

Para compilar o projeto, execute:

```bash
mvn clean package
```

A execução deve ser iniciada pela classe que contém o método `main`, responsável por inicializar o contêiner. Essa classe pode ser executada diretamente pela IDE.

## Limitações

O Mini-Injetor possui finalidade didática e não implementa todos os mecanismos de um contêiner IoC completo.

Entre suas limitações estão:

- Ausência de resolução de dependências ambíguas.
- Ausência de gerenciamento completo do ciclo de vida dos objetos.
- Não implementação de múltiplos escopos de componentes.
- Ausência de tratamento abrangente de dependências circulares.

## Contexto acadêmico

Este projeto integra um estudo sobre os mecanismos de reflexão e Inversão de Controle utilizados pelo Spring Framework, permitindo observar como funcionalidades básicas de um contêiner de dependências podem ser implementadas utilizando recursos nativos do Java.
