# Pokémon Showdown!

Avance por diferentes níveis através de um sistema de batalha baseado em turnos alternados, com temática inspirada em Pokémon 
    
### Interface

O programa interage com o usuário via Terminal, contando com efeitos sonoros e recursos visuais.

    ATENÇÃO: Para uma melhor experiência, recomenda-se jogar em tela cheia e com o som ligado.

### Mapa de Níveis

<img width="1589" height="705" alt="image" src="https://github.com/user-attachments/assets/253bb0b1-af94-4b12-85ae-ab7d12e2609d" />

### Sistema de Combate

O combate é baseado em turnos. No seu turno, o jogador pode utilizar cartas de sua mão até que a sua energia acabe ou até que decida encerrar seu turno. 

O deck de batalha contém diversas cartas, das quais as 4 primeiras são adicionadas à mão do jogador no início de cada turno.

Cartas que passaram pela mão do jogador irão para a pilha de descarte. Quando a pilha de compra esgotar, todas as cartas do descarte retornarão à pilha de compra, e esta será embaralhada.

O combate se estenderá até que o herói ou todos os inimigos sejam derrotados.

Caso o jogador vença uma batalha, ele ganhará 5 de ouro como recompensa.

### Sistema de Loja

Permite que o jogador escolha entre 3 cartas selecionadas aleatoriamente em troca de 10 de ouro.

A carta escolhida é adicionada ao deck do jogador, de modo que tenha mais chance dela aparecer durante o combate

### Sistema de Fogueira

Permite que o jogador descanse à fogueira por alguns instantes e recupere até 11 pontos de vida, nunca ultrapassando a sua quantidade máxima de vida.

### Sistema de Escolha

Permite que o jogador faça uma escolha que trará prejuízos ou benefícios, de acordo com a sua sorte

### Design Pattern Strategy

Todos os sistemas desenvolvidos utilizam o padrão de projeto Strategy.

Fonte: refactoring.guru

Diagrama UML:

##### Cartas

- Cartas de Dano
  
        Choque do Trovão: Causa 12 + um multiplicador de até 1.5x ao inimigo de dano. [Custo 4]
  
        Trovoada: Causa 10 + um multiplicador de até 1.5x ao inimigo de dano. [Custo 3]
  
        Esfera Elétrica: Causa 7 + um multiplicador de até 1.5x ao inimigo de dano. [Custo 2]
  
        Investida: Causa 5 + um multiplicador de até 1.5x ao inimigo de dano. [Custo 2]
  
        Ataque Rápido: Causa 3 + um multiplicador de até 1.5x ao inimigo de dano. [Custo 1]

- Cartas de Escudo
  
        Para-raio: Concebe 10 de escudo ao herói. [Custo 3]
  
        Proteger: Concebe 6 de escudo ao herói. [Custo 2]
  
        Última Chance: Concebe 3 de escudo ao herói. [Custo 1]

- Cartas de Veneno [EFEITO]
  
        Picada Venenosa: O adversário sofrerá 4 de dano ao fim de cada turno pelos próximos 3 turnos. [Custo 2]

- Cartas de Paralisia [EFEITO]
  
        Raio Paralisante: O adversário paralizado não poderá jogar no seu próximo turno. [Custo 2]

- Cartas de Confusão [EFEITO]
  
        Raio Confuso: O adversário se confunde, atacando a si mesmo ou à algum aliado em vez do herói. [Custo 2]

#### Ações de Inimigos

As ações de inimigos são decididas aleatoriamente, sendo que cada um decide seu movimento de forma independente, podendo escolher entre:

    - Dar dano ao herói
    - Ativar um escudo
    - Envenenar o herói

### Recursos Adicionais

- Inimigos anunciam a sua intenção de movimento antes do turno do jogador

- O jogo inclui diversos níveis, em que cada nível apresenta diferentes adversários, podendo lutar contra 1, 2 ou 3 inimigos de uma vez!

- É possível salvar o estado do jogo após vencer uma batalha e avançar para o nível seguinte. Atualmente, os seguintes atributos são salvos: Vida do jogador, deque de cartas, nível atualm quantidade de ouro.

- O projeto contém testes automatizados para a verificação da funcionalidade do código.

### Instruções para a Compilação

Para compilar este projeto, você precisará de um compilador de java 25 instalado e o gradlew.

    Abra o terminal na pasta raiz do projeto (Pokemon-Showdown).

    Execute o comando de compilação:

    ./gradlew build

### Instruções para a Execução

Após a compilação, para rodar o programa, utilize o seguinte comando via terminal, ainda na pasta root do projeto:

    ./gradlew run

Siga as instruções que aparecerão no terminal para interagir com a aplicação.

### Documentação

Para obter a documentação completa do código no formato javadoc, basta rodar o seguinte comando na pasta root do projeto:

    ./gradlew javadoc

Agora, basta verificar abrindo app/build/docs/javadoc/index.html

### Testes Automatizados

Para executar os testes automatizados e obter um relatório completo a respeito, rode o seguinte comando na pasta root do projeto:

    ./gradlew test jacocoTestReport

Agora, basta verificar os status dos testes abrindo app/build/reports/tests/test/index.html

Já para verificar o relatório de cobertura do código, abra app/build/reports/jacoco/test/html/index.html

### Requisitos Mínimos

    JDK 25
    Gradle 9.4.1

### Sistema Operacional

    Linux
    MacOS
