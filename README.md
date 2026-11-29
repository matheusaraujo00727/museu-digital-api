# Museu Digital — API

API REST desenvolvida para o projeto **Museu Digital**, responsável pelo gerenciamento dos dados do sistema e pelo registro das interações realizadas pelos visitantes durante a utilização da aplicação.

O backend foi desenvolvido utilizando **Spring Boot**, com persistência dos dados em **PostgreSQL**.

---

## 1. Sobre o projeto

O Museu Digital é uma aplicação interativa que permite ao visitante explorar conteúdos relacionados à história e à cultura brasileira.

A API fornece os serviços necessários para que o aplicativo possa:

- disponibilizar conteúdos do museu;
- organizar conteúdos por períodos e eixos temáticos;
- disponibilizar destaques brasileiros;
- registrar as interações realizadas pelos visitantes;
- armazenar informações das sessões;
- consultar os dados registrados para futuras análises.

A API foi desenvolvida como parte da disciplina **Construção de Software II**.

---

## 2. Tecnologias utilizadas

### Backend

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Lombok

### Arquitetura

A API segue uma organização baseada em camadas, separando responsabilidades entre:

- Controllers
- Services
- Repositories
- Entities
- DTOs
- Configurações

---

## 3. Funcionalidades

A API possui funcionalidades para:

### Conteúdos

Gerenciamento dos conteúdos apresentados no Museu Digital, permitindo sua organização e disponibilização para o aplicativo.

### Períodos

Os conteúdos podem ser relacionados a diferentes períodos históricos, permitindo a navegação cronológica pelo museu.

### Eixos temáticos

Os conteúdos também podem ser organizados por eixos temáticos, facilitando a exploração de diferentes assuntos.

### Destaques brasileiros

A API permite disponibilizar conteúdos relacionados a acontecimentos, personagens e elementos de destaque da história e cultura brasileira.

### Registro de interações

As ações realizadas pelo visitante durante a utilização do aplicativo são enviadas para a API e armazenadas no banco de dados.

Cada interação possui informações que permitem identificar:

- data e hora;
- tipo de evento;
- tela ou fase em que ocorreu;
- sessão do visitante.

Essas informações possibilitam futuras consultas e análises sobre a utilização da aplicação.

---

## 4. Modelo de dados

O banco de dados utiliza PostgreSQL e possui entidades responsáveis por representar os dados do Museu Digital.

Entre as principais informações armazenadas estão:

### Conteúdo

Representa um conteúdo disponibilizado ao visitante.

Exemplos de informações:

- título;
- descrição;
- período;
- eixo temático;
- destaque;
- demais informações necessárias para apresentação do conteúdo.

### Interação

Representa uma ação realizada pelo visitante.

Cada registro de interação possui informações como:

- identificador;
- data e hora;
- tipo do evento;
- tela ou fase;
- sessão;
- informações relacionadas à ação realizada.

### Sessão

Permite agrupar as interações realizadas durante uma determinada utilização da aplicação.

A relação entre sessões e interações permite analisar posteriormente o comportamento de um visitante durante sua navegação.

---

## 5. Registro de interações

O aplicativo envia para a API as ações realizadas pelo visitante.

Um exemplo de fluxo é:

```text
Visitante
   ↓
Aplicativo Mobile
   ↓
Requisição HTTP
   ↓
API REST
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
PostgreSQL
```

Dessa forma, as interações não ficam somente armazenadas no aplicativo. Elas são persistidas no banco de dados através da API.

---

## 6. API REST

A API utiliza o padrão REST e disponibiliza endpoints HTTP para comunicação com o aplicativo.

Os endpoints utilizam os métodos HTTP de acordo com a operação realizada:

| Método | Utilização |
|---|---|
| GET | Consulta de dados |
| POST | Criação de registros |
| PUT | Atualização de registros |
| DELETE | Remoção de registros |

As requisições possuem validação de entrada e a API utiliza códigos de status HTTP adequados para indicar o resultado das operações.

Exemplos:

| Status | Significado |
|---|---|
| 200 | Requisição processada com sucesso |
| 201 | Recurso criado com sucesso |
| 204 | Operação realizada sem conteúdo de retorno |
| 400 | Dados da requisição inválidos |
| 404 | Recurso não encontrado |
| 500 | Erro interno do servidor |

---

## 7. Endpoints

Os principais endpoints da API estão organizados de acordo com os recursos do sistema.

### Conteúdos

```http
GET /api/conteudos
GET /api/conteudos/{id}
POST /api/conteudos
PUT /api/conteudos/{id}
DELETE /api/conteudos/{id}
```

### Períodos

```http
GET /api/periodos
GET /api/periodos/{id}
POST /api/periodos
PUT /api/periodos/{id}
DELETE /api/periodos/{id}
```

### Eixos temáticos

```http
GET /api/eixos
GET /api/eixos/{id}
POST /api/eixos
PUT /api/eixos/{id}
DELETE /api/eixos/{id}
```

### Interações

```http
POST /api/interactions
```

O endpoint de interações recebe os dados enviados pelo aplicativo e realiza o armazenamento das ações do visitante no banco de dados.

> Os endpoints acima representam a organização da API. Caso algum recurso possua uma rota diferente na implementação atual, deve ser considerada a rota definida no respectivo Controller.

---

## 8. Exemplo de registro de interação

Uma interação pode ser enviada para a API através de uma requisição `POST`.

Exemplo de estrutura:

```json
{
  "eventType": "CONTENT_VIEW",
  "screen": "periodo",
  "phase": "exploracao",
  "sessionId": "sessao-exemplo"
}
```

A API registra a interação juntamente com a data e hora em que o evento foi recebido.

---

## 9. Estrutura do projeto

A API está organizada seguindo uma separação de responsabilidades:

```text
src/
└── main/
    └── java/
        └── com/
            └── example/
                └── ...
                    ├── controller/
                    ├── service/
                    ├── repository/
                    ├── entity/
                    ├── dto/
                    └── config/
```

### Controller

Responsável por receber as requisições HTTP e retornar as respostas da API.

### Service

Responsável pelas regras de negócio da aplicação.

### Repository

Responsável pelo acesso aos dados utilizando Spring Data JPA.

### Entity

Representa as entidades persistidas no banco de dados.

### DTO

Define os objetos utilizados para entrada e saída de dados da API, evitando expor diretamente as entidades em todas as operações.

### Config

Contém as configurações necessárias para o funcionamento da aplicação.

---

## 10. Banco de dados

O projeto utiliza **PostgreSQL** para persistência dos dados.

Por questões de segurança, as credenciais do banco de dados **não são versionadas no Git**.

O arquivo:

```text
src/main/resources/application.properties
```

é mantido localmente e está incluído no `.gitignore`.

Para facilitar a configuração de novos ambientes, o projeto possui um arquivo de exemplo:

```text
src/main/resources/application-example.properties
```

Ao executar o projeto pela primeira vez, é necessário criar o `application.properties` localmente e informar as configurações do banco de dados.

Exemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/museu_digital
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
```

---

## 11. Pré-requisitos

Antes de executar a API, é necessário ter instalado:

- Java;
- PostgreSQL;
- Git.

O projeto utiliza Maven através do **Maven Wrapper**, disponibilizado nos arquivos:

```text
mvnw
mvnw.cmd
```

Dessa forma, não é necessário instalar o Maven separadamente.

---

## 12. Como executar a API

### 1. Clonar o repositório

```bash
git clone https://github.com/matheusaraujo00727/museu-digital-api.git
```

Entrar na pasta:

```bash
cd museu-digital-api
```

### 2. Configurar o banco de dados

Crie um banco PostgreSQL para o projeto.

Depois crie o arquivo:

```text
src/main/resources/application.properties
```

com as configurações do seu ambiente.

### 3. Executar a aplicação

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

Após a inicialização, a API estará disponível na porta configurada no projeto.

Por padrão:

```text
http://localhost:8080
```

---

## 13. Integração com o aplicativo

O aplicativo mobile utiliza a API através de requisições HTTP.

O fluxo de comunicação ocorre da seguinte forma:

```text
┌─────────────────────┐
│   Aplicativo Mobile │
└──────────┬──────────┘
           │
           │ HTTP/REST
           ▼
┌─────────────────────┐
│     Spring Boot     │
│        API          │
└──────────┬──────────┘
           │
           │ JPA/Hibernate
           ▼
┌─────────────────────┐
│     PostgreSQL      │
└─────────────────────┘
```

Os conteúdos são consultados pelo aplicativo através da API e as interações realizadas pelo visitante são enviadas para persistência no banco de dados.

---

## 14. Validação e tratamento de erros

As entradas recebidas pelos endpoints são validadas antes de serem processadas.

Quando uma requisição contém dados inválidos, a API retorna um código HTTP apropriado, permitindo que o aplicativo identifique o problema e apresente o feedback necessário ao usuário.

Também são tratados casos como:

- recurso não encontrado;
- dados inválidos;
- requisições incorretas;
- erros durante operações no banco de dados.

---

## 15. Versionamento

O projeto utiliza **Git** para controle de versão e está hospedado no GitHub.

Repositório:

https://github.com/matheusaraujo00727/museu-digital-api

Os commits são utilizados para registrar a evolução da API durante o desenvolvimento.

---

## 16. Segurança

Informações sensíveis, como senhas do banco de dados, não são armazenadas no repositório.

O arquivo de configuração local:

```text
application.properties
```

está presente no `.gitignore`.

Para compartilhar a estrutura das configurações necessárias, é utilizado:

```text
application-example.properties
```

sem informações sensíveis.

---

## 17. Objetivo acadêmico

Esta API faz parte do projeto desenvolvido para as disciplinas de:

- **Construção de Software II**
- **Interação Humano Computador**

No contexto de Construção de Software II, o backend atende principalmente aos requisitos relacionados à implementação funcional, comunicação entre aplicação e servidor, API REST, persistência das interações, modelo de dados para Analytics, organização do código e documentação técnica.

A API foi desenvolvida para trabalhar em conjunto com o aplicativo mobile do Museu Digital, permitindo que as ações realizadas pelos visitantes sejam registradas e posteriormente utilizadas para análise.
