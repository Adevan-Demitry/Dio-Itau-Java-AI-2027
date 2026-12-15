# 🎮 Ranking de Games

## 📌 Descrição

Projeto desenvolvido em Java com Spring Boot para cadastrar participantes e gerar rankings relacionados ao universo dos games.

O sistema permite registrar dados dos participantes, suas plataformas de jogos, modelos ou serviços utilizados e o estado de residência.

## 🎯 Objetivo

Desenvolver uma API REST capaz de armazenar os cadastros e disponibilizar três tipos de ranking:

- Ranking por plataforma.
- Ranking por modelo ou serviço.
- Ranking por estado.

## 🛠️ Tecnologias utilizadas

- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Web MVC
- Spring Data JPA
- Hibernate
- H2 Database
- Spring Cloud OpenFeign
- ViaCEP
- Swagger / OpenAPI

## ⚙️ Funcionalidades desenvolvidas

- Cadastro de participantes.
- Registro de idade, CEP e estado.
- Cadastro de múltiplas plataformas e modelos/serviços por participante.
- Consulta automática do estado por meio da API ViaCEP.
- Listagem de participantes.
- Consulta de participante por ID.
- Exclusão de participante.
- Geração de ranking por plataforma.
- Geração de ranking por modelo ou serviço.
- Geração de ranking por estado.

## 🧪 Testes realizados

Os endpoints foram testados pelo Swagger, com respostas HTTP 200 (OK) e HTTP 201 (Created), conforme a operação.

Os três rankings foram executados e retornaram os resultados esperados.

## 📊 Resultados e aprendizados

O desenvolvimento permitiu praticar conceitos de programação Java, orientação a objetos, desenvolvimento de APIs REST, integração com serviços externos, persistência de dados com JPA e consultas utilizando Spring Data JPA.

Também foram trabalhados conceitos de injeção de dependências, organização em camadas e tratamento de carregamento de coleções relacionadas no Hibernate.

## 🚧 Próxima etapa

Desenvolvimento do painel visual com HTML, CSS e JavaScript, incluindo filtros, tabelas e gráficos para apresentação dos rankings.

SWAGGER CADASTRO
http://localhost:8080/swagger-ui/index.html?utm_source=chatgpt.com#/participante-controller/listarTodos

H2  SERVIDOR
http://localhost:8080/h2-console/login.do?jsessionid=1540b21ee864a8cb15b6688bf247e97c

