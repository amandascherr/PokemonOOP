package tools;

/**
 * Classe utilitária responsável por operações de saída no terminal
 * 
 * <p>Todos os métodos são estáticos e podem ser utilizados sem instanciar a classe.</p>
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class Printer {

    /**
     * Construtor padrão da classe Printer
     */
    public Printer() {
    }

    /**
     * Interrompe o fluxo de execução por dado período
     *
     * @param time tempo de pausa em milissegundos
     */
    public static void sleep(int time){
        try {
            Thread.sleep(time/100); 
            
        } catch (InterruptedException e) {
        }
    }

    /**
     * Fornece um efeito de digitação a uma string.
     *
     * @param string string a ser impressa
     * @param time tempo em milissegundos 
     */
    public static void typingEffect(String string, int time) {
            for (int i = 0; i < string.length(); i++) {
                System.out.print(string.charAt(i));
                sleep(time);
            }
    }

    /**
     * Limpa o terminal, deixando a interação com o usuário mais clara
     */
    public static void clearTerminal() {
        for (int i = 0; i <= 50; i++) {
            System.out.println();
        }
    }
}