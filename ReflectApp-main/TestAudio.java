/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


import javax.sound.sampled.*;
import java.io.File;

public class TestAudio {
    public static void main(String[] args) throws Exception {
        File f = new File("C:\\Users\\Admin\\Documents\\NetBeansProjects\\ReflectApps\\resources\\walking-meditation.wav");
        AudioInputStream audio = AudioSystem.getAudioInputStream(f);
        Clip clip = AudioSystem.getClip();
        clip.open(audio);
        clip.start();
        Thread.sleep(5000);
    }
}
