package tools;

import java.io.File;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundEffect {

    private static Clip clip;

    // Toca um arquivo .wav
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

    // Para um arquivo .wav
    public static void stopSound(){
        clip.stop();
    }
}
