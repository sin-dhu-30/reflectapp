package reflect;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.sound.sampled.*;
import java.net.URL;

public class MusicPlayerPage extends JFrame {

    private Clip clip;

    public MusicPlayerPage(String genre, String soundName) {
        setTitle("ReflectApp " + genre);
        setSize(500, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 240, 245));
        setLayout(null);

        JLabel label = new JLabel("Playing: " + soundName, SwingConstants.CENTER);
        label.setBounds(50, 30, 400, 50);
        label.setFont(new Font("Arial", Font.BOLD, 22));
        add(label);

        JButton playBtn = new JButton(" Play ");
        playBtn.setBounds(150, 150, 200, 70);
        playBtn.setFont(new Font("Arial", Font.BOLD, 18));
        playBtn.setBackground(new Color(255, 193, 204));
        playBtn.setForeground(Color.WHITE);
        playBtn.setFocusPainted(false);
        playBtn.setBorderPainted(false);
        playBtn.setOpaque(true);
        add(playBtn);

        JButton stopBtn = new JButton( "Stop");
        stopBtn.setBounds(150, 250, 200, 70);
        stopBtn.setFont(new Font("Arial", Font.BOLD, 18));
        stopBtn.setBackground(new Color(255, 193, 204));
        stopBtn.setForeground(Color.WHITE);
        stopBtn.setFocusPainted(false);
        stopBtn.setBorderPainted(false);
        stopBtn.setOpaque(true);
        add(stopBtn);

        // Map button to file name inside resources folder
        String fileName = "";
        switch (soundName) {
            case "Calm Meditation": fileName = "walking-meditation.wav"; break;
            case "Rain": fileName = "walking-meditation.wav"; break;
            case "Ocean": fileName = "walking-meditation.wav"; break;
            case "Forest": fileName = "walking-meditation.wav"; break;
            case "Sleep Sounds": fileName = "walking-meditation.wav"; break;
        }

        
        final String soundFile = fileName;  // make it effectively final
        playBtn.addActionListener(e -> playWav(soundFile));
        stopBtn.addActionListener(e -> stopWav());

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(150, 600, 200, 50);
        backBtn.setBackground(new Color(255, 193, 204));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Arial", Font.BOLD, 18));
        backBtn.addActionListener(e -> {
            SuggestionPage sp = new SuggestionPage(genre);
            sp.setVisible(true);
            stopWav();
            dispose();
        });
        add(backBtn);
        addWindowListener(new java.awt.event.WindowAdapter() {
    @Override
    public void windowClosing(java.awt.event.WindowEvent e) {
        stopWav();
    }
});

    }

    private void playWav(String fileName) {
    try {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }

        // Load the file
        File f = new File("C:\\Users\\Admin\\Documents\\NetBeansProjects\\ReflectApps\\resources\\walking-meditation.wav" );
        AudioInputStream audio = AudioSystem.getAudioInputStream(f);

        // use the class-level clip
        clip = AudioSystem.getClip();
        clip.open(audio);
        clip.start();
        clip.loop(Clip.LOOP_CONTINUOUSLY);

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error playing sound!");
    }
}


    private void stopWav() {
    if (clip != null) {
        clip.stop();
        clip.close();
    }
}

}
