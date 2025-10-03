# Sistema de Chamados HelpDesk
Um sistema de gerenciamento de chamados feito em **Java + Spring Boot**, documentação em Swagger e integração com banco de dados em memória H2. 

## Índice  

- [Sobre](#sobre)
- [Tecnologias](#tecnologias)
- [Funcionalidades](#funcionalidades)
- [Como Executar](#como-executar)
- [Licença](#licença)

## Sobre

O **Sistema de Chamados HelpDesk** é uma **API RESTful** desenvolvida com o objetivo de ajudar empresas 
e equipes de suporte técnico no gerenciamento de problemas relatados pelos usuários.

## Tecnologias 
- Java 21
- Spring Boot 3
- Banco em memória H2
- Swagger/OpenAPI

## Funcionalidades 
- Cadastro de usuários
- Criação e acompanhamento de chamados
- Definição de prioridades (BAIXA, MÉDIA, ALTA, URGENTE)
- Atualização de status (ABERTO, EM ANDAMENTO, FECHADO)


## Como Executar

### Pré-requisitos 
- Java 21 ou superior 
- Maven 

### 1 - Clonar o repositório

```bash
git clone https://github.com/MarceloMelo201/sistema-de-chamado-crud.git
cd sistema-de-chamado-crud
```
### 2 - Rodar a aplicação 

```
mvn spring-boot:run
```
### 3 - Testar os endpoints 
Abra o swagger para testar a API

```
http://localhost:8080/swagger-ui.html
```



## Licença

Este projeto está licenciado sob a **MIT License** — você pode usar, modificar e distribuir livremente, desde que mantenha os créditos.


