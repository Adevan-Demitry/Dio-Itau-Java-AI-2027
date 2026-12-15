🎮 Documentação Info — Projeto Ranking de Games
Antes de analisar os códigos, vamos entender o que o projeto está solicitando, qual é seu objetivo e como deverá funcionar.

Projeto — Sistema de Cadastro e Ranking de Games
O objetivo é desenvolver uma aplicação em Java que permita cadastrar participantes, registrar as plataformas e os modelos ou serviços utilizados por eles e gerar rankings com base nas informações cadastradas.

A proposta é construir uma API capaz de armazenar os dados dos participantes, consultar automaticamente o estado por meio do CEP e disponibilizar três tipos de rankings.

O desenvolvimento utiliza conceitos de Programação Orientada a Objetos, Spring Boot, API REST, persistência de dados e integração com serviços externos.

1. Estrutura do projeto
O sistema será dividido em classes, cada uma com uma responsabilidade específica.

Organização das responsabilidades
Participante

Armazena os dados pessoais e as plataformas cadastradas.

Plataforma

Representa a plataforma e o modelo ou serviço utilizado.

Repository

Realiza o acesso e a comunicação com o banco de dados.

Service

Executa as regras de negócio e calcula os rankings.

Controller

Disponibiliza os recursos da aplicação por meio de endpoints REST.

ViaCEP

Consulta o endereço a partir do CEP informado pelo participante.

2. Cadastro de participantes
O sistema deverá permitir que diferentes participantes realizem seus cadastros.

Cada cadastro deverá conter:

Informação

Descrição

Nome

Nome do participante

Idade

Idade informada

CEP

Código postal

Estado

UF obtida pelo ViaCEP

Plataformas

Uma ou mais plataformas utilizadas

Modelos/serviços

Identificação dos equipamentos ou serviços

Exemplo de cadastro:

Exemplo — Participante
Nome

Adevan

Idade

30 anos

CEP

01001-000

Estado

SP

Plataformas cadastradas

PC

Steam
Videogame

PS5
O participante poderá informar várias plataformas no mesmo cadastro.

3. Plataformas e modelos ou serviços
O projeto deverá contemplar cinco categorias principais:

Din nye Fortnite PC skal leveres af Geekd Fin din computer idag
PC

Steam e Epic Games.

Lenovo Laptops — Bazaar | Obejor Computers
Videogame

PS1, PS2, PS3, PS4, PS5, Xbox e Nintendo Switch.

Nintendo 3DS XL / PS Vita Slim e OLED / Sony PSP - Console e Videogiochi In vendita a Cagliari
Portátil

PSP, PS Vita, Nintendo DS e 3DS.

A person holding a cell phone in their hands photo – Free Indonesia Image on Unsplash
Mobile

Android e iPhone.

Tablet Computer
Tablet

Android e iPad.

Cada plataforma deverá ser associada ao seu respectivo modelo ou serviço, permitindo contabilizar essas informações separadamente.

4. Os três rankings do projeto
O principal objetivo da aplicação é gerar três rankings a partir dos cadastros realizados.

 Ranking por plataforma

Identifica quais plataformas possuem maior quantidade de participantes.

Exemplo:

Plataforma

Participantes

PC

120

Videogame

95

Mobile

70

 Ranking por modelo/serviço

Identifica os modelos ou serviços mais utilizados.

Exemplo:

Modelo/serviço

Participantes

Steam

80

PS5

65

Xbox

40

 Ranking por estado

Identifica os estados com maior quantidade de participantes.

Exemplo:

Estado

Participantes

SP

150

RJ

90

MG

75

Os números acima são apenas ilustrativos para explicar o funcionamento dos rankings.

Regra importante: os três rankings deverão apresentar os resultados em ordem decrescente, começando pelas maiores quantidades.

Não será desenvolvido um ranking nacional geral, pois esse levantamento será realizado separadamente.

5. Integração com ViaCEP
O sistema deverá consultar automaticamente o estado do participante utilizando o CEP informado.

O funcionamento esperado será:

1. Participante informa o CEP

2. ViaCepClient realiza a consulta

3. Sistema recebe a UF

4. Estado é preenchido e cadastro é salvo

Essa integração permite que o ranking por estado utilize a informação obtida automaticamente, sem depender do preenchimento manual da UF.

6. API — Operações disponíveis
A aplicação deverá disponibilizar os seguintes recursos:

Método

Endpoint

Operação

POST

/participantes

Cadastrar participante

GET

/participantes

Listar participantes

GET

/participantes/{id}

Buscar por ID

DELETE

/participantes/{id}

Excluir participante

GET

/ranking/plataforma

Consultar ranking

GET

/ranking/modelo-servico

Consultar ranking

GET

/ranking/estado

Consultar ranking

O Swagger será utilizado para executar e verificar as requisições, facilitando os testes da API durante o desenvolvimento.

7. Tecnologias e ferramentas
Tecnologia

Utilização

Java 21

Linguagem de programação

Maven

Gerenciamento do projeto

Spring Boot

Estrutura da aplicação

Spring Web MVC

Desenvolvimento da API REST

Spring Data JPA

Persistência de dados

Hibernate

Mapeamento objeto-relacional

H2 Database

Banco de dados

OpenFeign

Comunicação com ViaCEP

Swagger / OpenAPI

Testes e documentação da API

8. Painel visual — Frontend
Depois da conclusão do backend, será desenvolvido um painel visual dentro do mesmo projeto.

E-Sports Tournament Dashboard – Daily Events & Live Stats by vino_costa for Roobinium on Dribbble
Terrmian Bay
Valorant stat tracker - Dashboard Concept by Mehul Mewada on Dribbble
A proposta é criar uma interface simples, organizada e com identidade visual gamer.

O painel deverá apresentar:

Botões para acessar os três rankings.

Filtros para facilitar a consulta.

Tabelas com os resultados.

Gráficos para visualizar as quantidades.

Atualização dos dados consumindo a API Java.

Tecnologias escolhidas para o frontend:

HTML.

CSS.

JavaScript.

Chart.js.

O frontend ficará na pasta src/main/resources/static, dentro do projeto atual.

9. O que vamos observar na análise do projeto
Durante a análise e o desenvolvimento, vamos verificar:

Se as classes representam corretamente os dados dos participantes.

Se o relacionamento entre Participante e Plataforma funciona corretamente.

Se os dados são armazenados no banco H2.

Se o ViaCEP retorna corretamente a UF.

Se os endpoints realizam as operações esperadas.

Se os rankings contabilizam corretamente os registros.

Se os resultados são organizados em ordem decrescente.

Se a integração entre frontend e backend funciona corretamente quando o painel for desenvolvido.

10. Situação atual do desenvolvimento
Progresso do projeto
Backend — Etapas 1 a 19

Concluído
API, cadastro, banco de dados, ViaCEP e três rankings testados.

Frontend

Aguardando
Painel visual, filtros, tabelas e gráficos ainda não desenvolvidos.

