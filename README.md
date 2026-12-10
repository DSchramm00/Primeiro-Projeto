First Project App

API REST desenvolvida com Java e Spring Boot para gerenciamento de produtos e controle de estoque.

  **Tecnologias**

- Java
- Spring Boot
- Spring Data JPA / Hibernate
- Maven
- H2 Database
- JUnit e Mockito
- Lombok

  **FUNCIONALIDADES**

- Cadastro, consulta, atualização e exclusão de produtos.
- Cadastro de produtos em lote.
- Paginação e ordenação de produtos.
- Controle de entradas e saídas de estoque.
- Consulta de estoque disponível.
- Histórico de movimentações por produto.
- Validação de dados e tratamento global de exceções.

  **COMO EXECUTAR**

Clone o repositório:

git clone https://github.com/DSchramm00/Primeiro-Projeto.git

Entre na pasta:

cd Primeiro-Projeto

E execute:

**Windows:**
mvnw.cmd spring-boot:run

**Linux/macOS:**
./mvnw spring-boot:run

O projeto utiliza H2 em memória, portanto os dados são reiniciados ao encerrar a aplicação.

**Autor**

Davi Schramm — [GitHub](https://github.com/DSchramm00)