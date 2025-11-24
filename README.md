# Desafio proposto no treinamento Java Spring Professional da DevSuperior, referente ao módulo Modelo de Domínio e ORM, em que era necessário:

## Criar um sistema de controle de informações de eventos (participantes, atividades, blocos, categorias).

## Tecnologias Utilizadas

* **Spring Boot:** Framework para desenvolvimento de aplicações Java.
* **Maven:** Gerenciador de dependências.
* **Java:** Linguagem de programação.
* **H2 Database:** Banco de dados em memória para ambiente de testes.

## Estrutura: 

`Participante` possui os seguintes atributos:

* `id`: Integer (Chave Primária)
* `nome`: String
* `email`: String

`Atividade` possui os seguintes atributos:

* `id`: Integer (Chave Primária)
* `nome`: String
* `descricao`: String
* `preco`: Double

`Bloco` possui os seguintes atributos:
* `id`: Integer (Chave Primária)
* `inicio`: Instant
* `fim`: Instant

`Categoria` possui os seguintes atributos:
* `id`: Integer (Chave Primária)
* `descricao`: String

## Seeding de Dados

O projeto realiza o *seed* de 2 categorias, 2 atividades, 3 blocos de horário e 4 participantes com dados significativos para testes.
