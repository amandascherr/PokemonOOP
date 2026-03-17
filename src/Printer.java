// package src;

public class Printer {

    // Fornece um efeito de digitação à string selecionada
    public static void typingEffect(String string) {
        try {
            for (int i = 0; i < string.length(); i++) {
                System.out.print(string.charAt(i));
                Thread.sleep(30);
            }
        } catch (InterruptedException e) {
            
        }
    }

    public static void typingEffect(String string, int time) {
        try {
            for (int i = 0; i < string.length(); i++) {
                System.out.print(string.charAt(i));
                Thread.sleep(time);
            }
        } catch (InterruptedException e) {
        }
    }
}