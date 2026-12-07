# Gestão de Documentação Técnica

API REST desenvolvida com **Spring Boot** para centralizar o gerenciamento de documentos técnicos e certificados de conformidade de equipamentos industriais, permitindo que as informações sejam consultadas a partir do número de série de cada produto.

## Sobre o projeto

Em uma indústria do setor eletromecânico, informações como manuais de instalação, datasheets, diagramas elétricos e certificados de conformidade são fundamentais para as equipes de assistência técnica, auditoria e controle de qualidade.

O problema é que esses documentos podem estar distribuídos em diferentes servidores e planilhas, dificultando sua localização e consulta.

Este projeto tem como objetivo solucionar esse problema por meio de um serviço backend centralizado, que permite cadastrar, atualizar, excluir e consultar produtos, documentos técnicos e certificados.

A principal funcionalidade é a possibilidade de localizar todas as informações relacionadas a um equipamento utilizando apenas seu **número de série (Serial Number)**.

## Tecnologias utilizadas

- **Java** — Linguagem de programação.
- **Spring Boot** — Desenvolvimento da aplicação backend.
- **Spring Data JPA** — Persistência e gerenciamento dos dados.
- **Hibernate** — Mapeamento objeto-relacional (ORM).
- **MySQL / MariaDB** — Banco de dados relacional.
- **Maven** — Gerenciamento de dependências.
- **Swagger / OpenAPI** — Documentação e testes dos endpoints.
- **Bean Validation** — Validação dos dados recebidos pela API.
- **Lombok** — Redução de código repetitivo.

## Modelagem do banco de dados

O sistema possui três entidades principais:

### Produto

Representa o equipamento industrial fabricado, como motores elétricos e geradores.

| Atributo | Descrição |
|---|---|
| id | Identificador do produto |
| numeroSerie | Número de série único do equipamento |
| modelo | Modelo do equipamento |
| linhaProducao | Linha de produção |
| dataFabricacao | Data de fabricação |

O atributo `numeroSerie` possui restrição de unicidade, garantindo que cada equipamento seja identificado exclusivamente.

### DocumentoTecnico

Armazena os documentos relacionados aos equipamentos.

| Atributo | Descrição |
|---|---|
| id | Identificador do documento |
| produto | Produto ao qual o documento pertence |
| tipo | Tipo do documento |
| titulo | Título do documento |
| urlArquivo | Endereço do arquivo |
| versao | Versão do documento |

Tipos de documentos previstos:
- MANUAL
- DATASHEET
- DIAGRAMA_ELETRICO

### Certificado

Armazena os certificados de conformidade e qualidade dos equipamentos.

| Atributo | Descrição |
|---|---|
| id | Identificador do certificado |
| produto | Produto ao qual o certificado pertence |
| numeroEmissao | Número de emissão único |
| orgaoEmissor | Órgão responsável pela emissão |
| dataEmissao | Data de emissão |
| dataValidade | Data de validade |

Exemplos de certificações:
- ISO
- ATEX
- Inmetro
- CE

## Relacionamentos JPA

A modelagem utiliza relacionamentos entre as entidades para manter a integridade e organização dos dados.

- **Produto e DocumentoTecnico:** relacionamento 1:N. Um produto pode possuir vários documentos técnicos.
- **Produto e Certificado:** relacionamento 1:N. Um produto pode possuir vários certificados.

As associações são implementadas utilizando `@OneToMany` e `@ManyToOne`, com o relacionamento bidirecional entre as entidades.

## Funcionalidades

- Cadastro de produtos.
- Consulta de produtos por identificador.
- Consulta de produtos pelo número de série.
- Atualização e exclusão de produtos.
- Cadastro de documentos técnicos vinculados a produtos.
- Consulta, atualização e exclusão de documentos técnicos.
- Cadastro de certificados vinculados a produtos.
- Consulta, atualização e exclusão de certificados.
- Validação de dados recebidos pela API.
- Tratamento centralizado de exceções.
- Retorno de códigos de status HTTP adequados para cada operação.

## Estrutura do projeto

O projeto segue uma organização em camadas, separando as responsabilidades de cada componente.

```text
src/
└── main/
    ├── java/
    │   └── br/com/mi81/gestao_documentacao/
    │       ├── controller/
    │       ├── dto/
    │       ├── entity/
    │       ├── enums/
    │       ├── exception/
    │       ├── mapper/
    │       ├── repository/
    │       ├── service/
    │       └── GestaoDocumentacaoApplication.java
    │
    └── resources/
        └── application.yml
```

**Responsabilidade das camadas:**

- `controller`: disponibiliza os endpoints REST e recebe as requisições HTTP.
- `dto`: define os objetos utilizados na entrada e saída de dados da API.
- `entity`: contém as entidades mapeadas no banco de dados com JPA.
- `enums`: armazena enumerações utilizadas pela aplicação.
- `exception`: centraliza o tratamento de exceções.
- `mapper`: realiza a conversão entre entidades e DTOs.
- `repository`: realiza o acesso e a persistência dos dados.
- `service`: concentra as regras de negócio da aplicação.

## API REST

A aplicação disponibiliza operações CRUD para as entidades Produto, Documento Técnico e Certificado.

| Método HTTP | Operação | Descrição |
|---|---|---|
| GET | Consultar | Recupera registros |
| POST | Cadastrar | Cria novos registros |
| PUT | Atualizar | Modifica registros existentes |
| DELETE | Excluir | Remove registros |

A consulta pelo número de série é a principal funcionalidade do sistema, permitindo localizar um produto e recuperar seus documentos técnicos e certificados vinculados.

As respostas utilizam códigos de status HTTP, como:

- `200 OK` — Consulta ou atualização realizada com sucesso.
- `201 Created` — Recurso cadastrado com sucesso.
- `204 No Content` — Exclusão realizada com sucesso.
- `400 Bad Request` — Dados enviados inválidos.
- `404 Not Found` — Recurso não encontrado.
- `409 Conflict` — Conflito com uma restrição de integridade ou unicidade.

## Documentação Swagger

A documentação da API é disponibilizada por meio do Springdoc OpenAPI, permitindo visualizar os endpoints, consultar os parâmetros e testar as requisições diretamente pelo navegador.

Após iniciar a aplicação, acesse:

```text
http://localhost:6767/swagger-ui.html
```

A especificação OpenAPI também pode ser consultada em:

```text
http://localhost:6767/v3/api-docs
```

## Como executar o projeto

### 1. Pré-requisitos

Certifique-se de possuir:

- JDK instalado.
- Maven instalado ou Maven Wrapper disponível no projeto.
- MySQL ou MariaDB em execução.
- Uma IDE de sua preferência, como IntelliJ IDEA.

### 2. Clonar o repositório

```bash
git clone URL_DO_SEU_REPOSITORIO
```

### 3. Configurar o banco de dados

Crie o banco de dados:

```sql
CREATE DATABASE gestaoDocumentacao;
```

Configure as credenciais e a conexão com o banco no arquivo `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3310/gestaoDocumentacao
    username: SEU_USUARIO
    password: SUA_SENHA

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

Ajuste a URL, a porta e as credenciais conforme a configuração do seu ambiente.

### 4. Executar a aplicação

Pelo Maven:

```bash
mvn spring-boot:run
```

Ou execute a classe principal:

```text
GestaoDocumentacaoApplication.java
```

Após a inicialização, a API estará disponível em:

```text
http://localhost:6767
```

## Documentação Javadoc

Os métodos das camadas de serviço e controle possuem documentação utilizando o padrão Javadoc, com descrições de parâmetros, retornos e possíveis exceções.

Exemplo:

```java
/**
 * Busca um produto pelo seu número de série.
 *
 * @param numeroSerie número de série do equipamento
 * @return produto encontrado com seus documentos e certificados
 * @throws ApiException caso o produto não seja encontrado
 */
```

## Objetivo de aprendizagem

Este projeto foi desenvolvido com o objetivo de aplicar conceitos de desenvolvimento backend utilizando Java e Spring Boot, especialmente:

- Mapeamento objeto-relacional com JPA.
- Relacionamentos entre entidades.
- Desenvolvimento de APIs REST.
- Arquitetura em camadas.
- Utilização de DTOs e Mappers.
- Persistência de dados com Spring Data JPA.
- Tratamento de exceções.
- Documentação de APIs com Swagger/OpenAPI.
- Documentação de código com Javadoc.

---

**Projeto acadêmico — Desenvolvimento Backend com Java e Spring Boot.**