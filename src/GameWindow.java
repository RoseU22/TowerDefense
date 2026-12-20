import javax.swing.JFrame;

public class GameWindow extends JFrame{
    public GameWindow(){
        GamePanel gamePanel = new GamePanel();

        setTitle("Tower Defense");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(gamePanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        gamePanel.requestFocusInWindow();
    }
}
