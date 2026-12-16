# 🚀 Projeto Java — Ranking de Games

Projeto desenvolvido durante os estudos de Java na plataforma DIO.

---

# 🎮 Ranking de Games — Cadastro e Classificação de Participantes

> [!TIP]
> **Descrição**
>
> Desenvolvimento de uma aplicação Java para cadastrar participantes, registrar as plataformas e os modelos ou serviços utilizados e gerar rankings por plataforma, modelo/serviço e estado.

> [!TIP]
> **Objetivo**
>
> Aplicar conceitos de Programação Orientada a Objetos (POO), desenvolvimento de APIs REST, persistência de dados e integração com serviços externos.
>
> O sistema também consulta automaticamente o estado do participante por meio do CEP, utilizando a API ViaCEP.

> [!TIP]
> **Tecnologias e Recursos**
>
> - Java 21
> - Spring Boot
> - Maven
> - Spring Data JPA e Hibernate
> - Banco de dados H2
> - OpenFeign e API ViaCEP
> - Swagger / OpenAPI
> - Streams e Collectors

> [!IMPORTANT]
> **Estrutura do Projeto**
>
> O projeto está organizado em dez classes principais:
>
> - `Application.java` — inicialização da aplicação.
> - `Participante.java` — entidade dos participantes.
> - `Plataforma.java` — plataformas e modelos ou serviços.
> - `ParticipanteRepository.java` — acesso ao banco de dados.
> - `ParticipanteService.java` — regras de cadastro e consulta.
> - `ParticipanteController.java` — endpoints dos participantes.
> - `Endereco.java` — dados retornados pelo ViaCEP.
> - `ViaCepClient.java` — integração para consulta de CEP.
> - `RankingService.java` — cálculo e organização dos rankings.
> - `RankingController.java` — endpoints dos rankings.

> [!IMPORTANT]
> **Resultados e Aprendizados**
>
> - Cadastro, consulta e exclusão de participantes.
> - Persistência de dados no H2.
> - Integração com a API ViaCEP para preenchimento do estado.
> - Implementação dos rankings por plataforma, modelo/serviço e estado.
> - Testes dos endpoints pelo Swagger, com respostas HTTP 200.
>
> **Resultado:** backend desenvolvido e testado com sucesso, com cadastro de participantes, integração ViaCEP e os três endpoints de ranking funcionando corretamente.
>
> **Próxima etapa:** desenvolvimento do painel visual utilizando HTML, CSS, JavaScript e Chart.js.Vou Finalizar quando terminar os estudos!
