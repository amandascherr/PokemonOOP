# Pokémon Showdown!

Este repositório contém a implementação do projeto "Pokémon Showdown!", desenvolvido para a disciplina MC322: Programação Orientada a Objetos.

O projeto consiste em um sistema que simula uma partida de RPG de turnos baseado em cartas, com a temática de Pokémon

### Principais funcionalidades

    Este jogo conta com efeitos sonoros. Aumente o volume para uma melhor experiência

    Sistema de batalha baseado em turnos alternados, nos quais o jogador, na sua vez, pode utilizar cartas até que sua energia do turno acabe.

    Inimigo anuncia a sua intenção de movimento antes da jogada do jogador.

    Na mão do jogador podem ter até 4 cartas, o deck do jogador podem ter até 9 cartas. 
    
    No começo de todo turno, após o turno inicial, o jogador pode comprar cartas do deck até que sua mão tenha 4 cartas.

    Possibilidade de personalização da partida, alterando atributos à vontade.
    NOTA: É recomendado jogar, inicialmente, uma partida clássica, a fim de compreender a dinâmica do jogo.

### Interface

O programa interage com o usuário via Terminal, contando também com efeitos sonoros.

### Instruções para a Compilação

Para compilar este projeto, você precisará de um compilador de java 25 instalado.

    Abra o terminal na pasta raiz do projeto.

    Execute o comando de compilação:

    javac -d bin $(find src -name "*.java")

### Instruções para a Execução

Após a compilação, para rodar o programa, utilize o seguinte comando via terminal, ainda na pasta root do projeto:

    java -cp bin App

Siga as instruções que aparecerão no terminal para interagir com a aplicação.

### Requisitos Mínimos

    JDK 25

### Sistema Operacional

    Linux