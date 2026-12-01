Projeto — 3-4-Projeto-Imersão pratica
Formatador e Validador de Telefones

O objetivo deste projeto é desenvolver um programa em Java capaz de receber números de telefone digitados pelo usuário, identificar seu tipo, verificar se são válidos e retornar os números no formato correto.

1. O que o programa deverá fazer?
O programa deverá reconhecer quatro padrões de telefone:

Tipo

Quantidade

Formato

Fixo sem DDD

8 dígitos

xxxx-xxxx

Fixo com DDD

10 dígitos

(xx)xxxx-xxxx

Celular sem DDD

9 dígitos

xxxxx-xxxx

Celular com DDD

11 dígitos

(xx)xxxxx-xxxx

2. Requisitos do projeto
O programa deverá ser capaz de:

1. Identificar números sem formatação

Receber somente números e identificar se correspondem a telefone fixo ou celular, com ou sem DDD.

2. Validar a quantidade de números

Se a entrada possuir uma quantidade diferente dos padrões aceitos, informar que o número é inválido.

3. Reconhecer números já formatados

Se o usuário informar um telefone que já esteja formatado corretamente, mantê-lo como está e informar se é fixo ou celular.

4. Corrigir máscaras incorretas

Se o telefone possuir uma formatação incorreta, mas contiver uma quantidade válida de dígitos, corrigir sua apresentação.

5. Identificar entradas com caracteres variados

Se o usuário digitar números misturados com espaços, pontos, traços, parênteses ou outros caracteres, o programa deverá verificar se consegue extrair uma sequência válida de números.

Se conseguir, deverá identificar e formatar o telefone. Caso contrário, deverá informar que a entrada é inválida.

3. Exemplos de funcionamento
Entrada do usuário

Resultado esperado

12345678

1234-5678 — Fixo

1198765432

(11)9876-5432 — Fixo

987654321

98765-4321 — Celular

11987654321

(11)98765-4321 — Celular

(11) 98765-4321

Mantém a formatação

12345

Número inválido

4. O que vamos praticar em Java?
Durante o desenvolvimento, teremos contato com:

String — manipulação de textos.

Scanner — recebimento de dados.

replaceAll() — remoção de caracteres.

if / else — condições e validações.

length() — contagem de caracteres.

Métodos — organização do código.

Expressões regulares — identificação de padrões.

5. Resultado esperado
Ao terminar, teremos um programa que recebe entradas variadas, identifica telefones fixos e celulares, valida os números e corrige automaticamente suas formatações.
