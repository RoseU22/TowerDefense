import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePanel extends JPanel implements ActionListener{
    public static final int MAP_WIDTH = GameMap.COLS * GameMap.TILE_SIZE;
    public static final int MAP_HEIGTH = GameMap.ROWS * GameMap.TILE_SIZE;

    private Timer timer;
    private GameMap map;

    public GamePanel(){
        setPreferredSize(new Dimension(MAP_WIDTH, MAP_HEIGTH));
        setFocusable(true);

        map = new GameMap();

        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e){
        update();
        repaint();
    }

    private void update(){
        //Spēles loģika
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        map.draw(g2);
    }
}