# Projeto Spring - CRUD em Memória para Product

Este projeto é uma aplicação simples desenvolvida em Spring Boot para a disciplina de Sistemas Corporativos. A aplicação implementa um CRUD (Create, Read, Update, Delete) básico em memória para gerenciar produtos (Product).

Não utiliza banco de dados, armazenando os dados apenas durante a execução da aplicação.

## Funcionalidades

- Criar um novo produto
- Listar todos os produtos cadastrados
- Buscar produto por ID
- Atualizar dados de um produto existente
- Procurar por nome
- Remover produto pelo ID

## Tecnologias Utilizadas

Java 17 (ou versão utilizada)

Spring Boot

Spring Web

Spring DevTools (opcional)

Maven

## Estrutura do Projeto

Dto - entidade que representa o produto

ProductController - camada REST que expõe os endpoints do CRUD

ProductService - camada de negócio com a lógica para gerenciar os produtos em memória

## Endpoints da API

- GET	/products	Lista todos os produtos
- GET	/products/{id}	Busca um produto pelo ID
- POST	/products	Cria um novo produto
- PUT	/products/{id}	Atualiza um produto existente
- DELETE	/products/{id}	Remove um produto pelo ID

## Clone o repositório

Certifique-se de ter o Java e Maven instalados

No terminal, navegue até a pasta do projeto e execute:

mvn spring-boot:run


A aplicação estará disponível em http://localhost:8080

Exemplo de JSON para criação/atualização
{
  "id":1,
  "name": "Produto Exemplo",
  "price": 100.00,
  "quantity": 1
}
