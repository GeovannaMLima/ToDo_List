# ToDo List 

## Preview
![Image](https://github.com/user-attachments/assets/ef2b9426-a8ff-4601-8cc2-dc97b128c377)

## Sobre o Projeto

Aplicação  para gerenciamento de tarefas (ToDo List) desenvolvida com foco em arquitetura robusta no Backend e consumo de API REST. O projeto apresenta uma interface temática natalina que interage em tempo real com o servidor Java.

O principal objetivo foi consolidar conhecimentos em **Spring Boot**, **Arquitetura em Camadas** e manipulação de dados com **JPA/Hibernate**.

## Tecnologias Utilizadas

### Backend 
* **Java 21**
* **Spring Boot 3**: Framework principal.
* **Spring Web**: Criação da API RESTful.
* **Spring Data JPA**: Camada de persistência e ORM.
* **H2 Database**: Banco de dados em memória para agilidade no desenvolvimento.
* **Maven**: Gerenciamento de dependências.

### Frontend
* **React + Vite**: Construção da interface.
* **Axios**: Cliente HTTP para integração com o Backend.
* **React Bootstrap**: Estilização responsiva.
* **React Snowfall**: Efeitos visuais.

## Arquitetura do Backend

O backend foi estruturado seguindo as boas práticas de separação de responsabilidades (Layered Architecture):

* **Model/Entity**: Mapeamento objeto-relacional (ORM) da tabela de tarefas.
* **DTO (Data Transfer Object)**: Garante que apenas os dados necessários trafeguem entre o cliente e o servidor, protegendo a entidade interna.
* **Repository**: Abstração da camada de dados usando interfaces do JpaRepository.
* **Service**: Camada onde residem as regras de negócio.
* **Controller**: Exposição dos endpoints REST e tratamento de requisições HTTP.
* **CorsConfig**: Configuração global para permitir a comunicação segura com o Frontend.

## Documentação da API

A API segue os padrões REST. Abaixo os endpoints disponíveis:

| Método | Endpoint      | Descrição                                  | Body (Exemplo) |
| :---   | :---          | :---                                       | :--- |
| `POST` | `/toDo`       | Cria uma nova tarefa                       | `{"text": "Estudar Java"}` |
| `GET`  | `/toDo`       | Lista todas as tarefas cadastradas         | N/A |
| `PUT`  | `/toDo/{id}`  | Atualiza texto ou status (conclui) tarefa  | `{"text": "Estudar Spring"}` |
| `DELETE`| `/toDo/{id}` | Remove uma tarefa do banco                 | N/A |

## Como executar o projeto

### Pré-requisitos
* Java JDK instalado
* Node.js instalado
* Git instalado

### Passo 1: Clonar o repositório
```bash
git clone [https://github.com/GeovannaMLima/ToDo-List.git](https://github.com/GeovannaMLima/ToDo-List.git)
cd ToDoList
### Passo 2: Rodar o Backend
1. Entre na pasta do servidor:
   ```bash
   cd toDo
   ```
2. Execute o projeto:
   * **Windows:**
     ```bash
     mvnw spring-boot:run
     ```
   * **Linux/Mac:**
     ```bash
     ./mvnw spring-boot:run
     ```
3. O servidor iniciará na porta `8080`.

### Passo 3: Rodar o Frontend
1. Abra um **novo terminal** (mantenha o do backend rodando) e entre na pasta web:
   ```bash
   cd toDoFront
   ```
2. Instale as dependências:
   ```bash
   npm install
   ```
3. Inicie o servidor de desenvolvimento:
   ```bash
   npm run dev
   ```
4. O frontend rodará na porta `5173`.

---

## Autora

**Geovanna Lima**

* [LinkedIn](https://www.linkedin.com/in/geovanna-lima0308)
* [GitHub](https://github.com/GeovannaMLima)
