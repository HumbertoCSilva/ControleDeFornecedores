Este é um README.md completo para o seu projeto. Você pode criar um arquivo com este nome na pasta raiz do seu projeto (C:\...\fornecedores\fornecedores) e colar o conteúdo abaixo.

Markdown

# Sistema de Gestão de Fornecedores

![Java](https://img.shields.io/badge/Java-17%2B-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-4-red)

Este é um projeto web desenvolvido em Java com o framework Spring Boot para gerenciar fornecedores, suas categorias e produtos associados. A aplicação permite realizar operações de CRUD (Create, Read, Update, Delete) para todas as entidades principais.

## Funcionalidades

- **Gerenciamento de Categorias:**
    - Cadastrar, listar, editar e remover categorias de fornecedores.
    - Campos: Nome e Descrição.

- **Gerenciamento de Fornecedores:**
    - Cadastrar, listar, editar e remover fornecedores.
    - Associar cada fornecedor a uma categoria pré-cadastrada.
    - Campos: Nome, Telefone, Email, Pedido Mínimo, Data de Entrega (descritivo).

- **Nova Funcionalidade**
- **Integração com WhatsApp:**
  - Na lista de fornecedores, um botão "WhatsApp" permite iniciar uma conversa diretamente com o fornecedor para realizar um pedido rápido.


- **Gerenciamento de Produtos (por Fornecedor):**
    - Para cada fornecedor, é possível cadastrar seus produtos associados.
    - Campos: Nome, Quantidade/Volume, Custo.

## Tecnologias Utilizadas

- **Backend:**
    - [Java 17+](https://www.oracle.com/java/)
    - [Spring Boot](https://spring.io/projects/spring-boot)
    - [Spring Data JPA](https://spring.io/projects/spring-data-jpa) (com Hibernate)
    - [Maven](https://maven.apache.org/) (Gerenciador de Dependências)

- **Frontend:**
    - [Thymeleaf](https://www.thymeleaf.org/) (Motor de Templates)
    - [Bootstrap 5](https://getbootstrap.com/) (Estilização CSS)

- **Banco de Dados:**
    - [MySQL](https://www.mysql.com/)

## Configuração do Ambiente

Para executar este projeto localmente, siga os passos abaixo.

### Pré-requisitos

- JDK 17 ou superior instalado.
- Maven configurado no seu sistema (ou use o Maven Wrapper incluso).
- MySQL Server em execução.

### 1. Banco de Dados

Crie um banco de dados no seu MySQL com o seguinte comando:

```sql
CREATE DATABASE gestao_fornecedores CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
2. Configuração da Aplicação
Abra o arquivo src/main/resources/application.properties e altere as seguintes propriedades com seu usuário e senha do MySQL:

Properties

spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
Como Executar
Você pode executar a aplicação de duas maneiras:

1. Pela IDE (IntelliJ IDEA, VS Code, etc.)
Importe o projeto como um projeto Maven.

Encontre a classe principal FornecedoresApplication.java.

Clique com o botão direito e selecione "Run".

2. Pela Linha de Comando
Navegue até a pasta raiz do projeto (onde está o pom.xml).

Execute o comando para construir o projeto:

Bash

.\mvnw clean package
Após o build ser concluído com sucesso, execute o comando para iniciar a aplicação:

Bash

java -jar target/fornecedores-0.0.1-SNAPSHOT.jar
A aplicação estará disponível em http://localhost:8080/fornecedores.

Telas e Endpoints
http://localhost:8080/fornecedores - Página principal com a lista de fornecedores.

http://localhost:8080/categorias - Página para gerenciamento das categorias.

Autor:
Humberto Clementino Silva