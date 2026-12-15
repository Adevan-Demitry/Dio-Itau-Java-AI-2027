Documentação por etapas — 4-6-Projeto-Design-Patterns
Etapa 1 — Classe principal Application
Objetivo: criar a classe responsável por iniciar a aplicação Spring Boot.

Arquivo: src/main/java/br/com/adevan/Application.java

Implementação:

@SpringBootApplication: configura a aplicação Spring Boot.

@EnableFeignClients: habilita os clientes Feign para integração com serviços externos.

SpringApplication.run(): inicia a aplicação.

Teste: aplicação compilada e iniciada.

Etapa 2 — Classe Plataforma
Objetivo: representar as plataformas e seus respectivos modelos ou serviços.

Arquivo: src/main/java/br/com/adevan/model/Plataforma.java

Implementação:

Campo plataforma.

Campo modeloServico.

Getters e setters.

Anotação @Embeddable adicionada posteriormente, na Etapa 7.

Teste: compilação realizada.

Etapa 3 — Classe Participante
Objetivo: representar os participantes cadastrados no sistema.

Arquivo: src/main/java/br/com/adevan/model/Participante.java

Implementação:

ID automático.

Nome.

Idade.

CEP.

Estado.

Lista de plataformas.

Anotações JPA para persistência e relacionamento com a coleção de plataformas.

Teste: compilação realizada.

Etapa 4 — Configuração do Maven (pom.xml)
Objetivo: configurar as dependências e tecnologias utilizadas no projeto.

Arquivo: pom.xml

Principais dependências:

Java 21.

Spring Boot 4.2.0.

Spring Web MVC.

Spring Data JPA.

H2 Database.

Spring Cloud OpenFeign.

Swagger / OpenAPI.

Spring Boot Test.

Também foram realizados ajustes de configuração e dependências.

Teste: mvn clean verify com resultado BUILD SUCCESS.

Etapa 5 — Inicialização do Spring Boot
Objetivo: verificar se a aplicação inicia corretamente.

Implementação:

Inicialização pelo IntelliJ.

Verificação da aplicação na porta 8080.

Acesso à interface Swagger.

Resultado: aplicação iniciada. O Swagger ainda não apresentava operações, pois os controllers seriam criados posteriormente.

Etapa 6 — Configuração do banco H2
Objetivo: configurar o banco de dados para armazenar os participantes.

Arquivo: src/main/resources/application.properties

Configurações:

Banco H2 em memória.

Usuário sa.

Configuração do Hibernate.

Criação e atualização das tabelas.

Console visual H2.

Teste: conexão realizada pelo endereço http://localhost:8080/h2-console.

Etapa 7 — Configuração JPA da classe Plataforma
Objetivo: permitir que Plataforma seja utilizada como objeto incorporado à entidade Participante.

Arquivo: src/main/java/br/com/adevan/model/Plataforma.java

Implementação:

Importação de jakarta.persistence.Embeddable.

Anotação @Embeddable.

Teste: mvn clean verify — BUILD SUCCESS.

Etapa 8 — Configuração JPA da classe Participante
Objetivo: transformar Participante em uma entidade persistente.

Arquivo: src/main/java/br/com/adevan/model/Participante.java

Implementação:

@Entity.

@Id.

@GeneratedValue.

@ElementCollection.

@CollectionTable.

@JoinColumn.

A coleção permite cadastrar várias plataformas para um participante.

Teste: compilação realizada com sucesso.

Etapa 9 — ParticipanteRepository
Objetivo: criar a interface responsável pelo acesso aos dados dos participantes.

Arquivo: src/main/java/br/com/adevan/repository/ParticipanteRepository.java

Implementação:

Extensão de JpaRepository.

Operações de cadastro, consulta e exclusão.

Posteriormente, inclusão de uma consulta com JOIN FETCH para recuperar as plataformas.

Teste: compilação realizada.

Etapa 10 — ParticipanteService
Objetivo: implementar as operações de negócio dos participantes.

Arquivo: src/main/java/br/com/adevan/service/ParticipanteService.java

Implementação:

Salvar participante.

Listar participantes.

Buscar participante por ID.

Excluir participante.

Integração com ViaCEP adicionada posteriormente.

Ajustes de transação e carregamento das plataformas.

Teste: compilação realizada.

Etapa 11 — ParticipanteController
Objetivo: disponibilizar os endpoints REST para gerenciamento dos participantes.

Arquivo: src/main/java/br/com/adevan/controller/ParticipanteController.java

Endpoints:

Método

Endpoint

Função

POST

/participantes

Cadastrar

GET

/participantes

Listar

GET

/participantes/{id}

Buscar por ID

DELETE

/participantes/{id}

Excluir

Teste: compilação realizada e endpoints disponibilizados no Swagger.

Etapa 12 — Habilitar OpenFeign
Objetivo: permitir a comunicação com serviços externos utilizando OpenFeign.

Arquivo: src/main/java/br/com/adevan/Application.java

Implementação:

- Inclusão de @EnableFeignClients.

Teste: BUILD SUCCESS.

Etapa 13 — Classe Endereco
Objetivo: receber os dados retornados pelo serviço ViaCEP.

Arquivo: src/main/java/br/com/adevan/model/Endereco.java

Implementação:

Campo uf.

Getter e setter.

Essa classe funciona como DTO para receber a informação do estado.

Teste: compilação realizada.

Etapa 14 — ViaCepClient
Objetivo: criar o cliente responsável pela consulta de CEP.

Arquivo: src/main/java/br/com/adevan/client/ViaCepClient.java

Implementação:

@FeignClient.

URL do serviço ViaCEP.

@GetMapping.

@PathVariable.

Teste: compilação realizada. A chamada real ao serviço foi validada posteriormente durante o cadastro.

Etapa 15 — Integração ViaCEP no ParticipanteService
Objetivo: consultar automaticamente o estado a partir do CEP informado no cadastro.

Arquivo: src/main/java/br/com/adevan/service/ParticipanteService.java

Implementação:

Receber o participante.

Consultar o CEP pelo ViaCEP.

Recuperar a sigla do estado.

Preencher o campo estado.

Salvar o participante no banco H2.

Teste: integração incluída e compilação realizada. A consulta real foi confirmada no teste de cadastro.

Etapa 16 — RankingService
Objetivo: implementar a lógica de geração dos três rankings.

Arquivo: src/main/java/br/com/adevan/service/RankingService.java

Implementação:

rankingPorPlataforma().

rankingPorModeloServico().

rankingPorEstado().

Também foram utilizados:

Streams.

Collectors.groupingBy().

Collectors.counting().

Ordenação decrescente.

LinkedHashMap.

@Transactional(readOnly = true).

Teste: BUILD SUCCESS.

Etapa 17 — RankingController
Objetivo: disponibilizar os três rankings pela API REST.

Arquivo: src/main/java/br/com/adevan/controller/RankingController.java

Endpoints:

Método

Endpoint

Função

GET

/ranking/plataforma

Ranking por plataforma

GET

/ranking/modelo-servico

Ranking por modelo/serviço

GET

/ranking/estado

Ranking por estado

Teste: compilação realizada e endpoints disponibilizados no Swagger.

Etapa 18 — Testes de cadastro e correção do carregamento das plataformas
Objetivo: validar o cadastro e a consulta dos participantes pelo Swagger.

Arquivos ajustados:

src/main/java/br/com/adevan/repository/ParticipanteRepository.java

src/main/java/br/com/adevan/service/ParticipanteService.java

Problema encontrado:

O Hibernate apresentava erro de carregamento da coleção plataformas ao listar os participantes.

Correção realizada:

Inclusão de @Transactional no serviço.

Criação do método findAllComPlataformas().

Utilização de LEFT JOIN FETCH para recuperar as plataformas junto com os participantes.

Atualização do método listarTodos().

Resultado dos testes:

Cadastro: HTTP 201.

Consulta de participantes: HTTP 200.

CEP consultado pelo ViaCEP.

Estado preenchido automaticamente.

Plataformas recuperadas corretamente.

Etapa concluída
Etapa 19 — Testes dos três rankings
Objetivo: verificar se os rankings contabilizam corretamente os participantes cadastrados.

Testes realizados pelo Swagger:

1. Ranking por plataforma

{
  "Videogame": 1,
  "PC": 1
}

2. Ranking por modelo/serviço

{
  "PS5": 1,
  "Steam": 1
}

3. Ranking por estado

{
  "SP": 1
}

Resultado:

Os três endpoints retornaram HTTP 200.

As quantidades foram calculadas corretamente.

Não foram necessárias novas correções.

Etapa concluída
Situação atual do projeto
4-6-Projeto-Design-Patterns
Backend — Java / Spring Boot

Concluído
Cadastro e consulta

Testado
Integração ViaCEP

Testada
Três rankings

Testados
Frontend — HTML / CSS / JavaScript

Pendente
Gráficos com Chart.js

Pendente
Próxima etapa — Frontend
Quando você decidir retomar, vamos desenvolver dentro do mesmo projeto:

src/main/resources/static
├── index.html
├── css
│   └── style.css
└── js
    └── script.js
O painel terá botões, filtros, tabelas e gráficos conectados à API Java.
