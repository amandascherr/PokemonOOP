import java.io.File;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundEffect {

    private static Clip clip;

    public static void playSound(String path){
        try {
            File file = new File(path);
            clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(file));
            clip.start();
        } catch (Exception e) {
            System.out.println("[SoundEffect]: Não foi possível tocar a música");
        }
    }

    public static void stopSound(){
        clip.stop();
    }
}
