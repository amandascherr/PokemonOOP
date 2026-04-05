package tools;

import java.io.File;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * Classe utilitária responsável por operações de áudio
 * 
 * <p>Todos os métodos são estáticos e podem ser utilizados sem instanciar a classe.</p>
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class SoundEffect {

    private static Clip clip;

    /**
     * Toca um arquivo .wav
     *
     * @param path local do arquivo .wav a ser reproduzido
     * @throws Exception caso não seja possível tocar o arquivo
     */
    public static void playSound(String path){
        try {
            File file = new File("../" + path);
            clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(file));
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("[SoundEffect]: Não foi possível tocar a música");
        }
    }

    /**
     * Para a reprodução do arquivo .wav tocado atualmente
     */
    public static void stopSound(){
        clip.stop();
    }
}
