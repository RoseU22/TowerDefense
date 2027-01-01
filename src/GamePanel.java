import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GamePanel extends JPanel implements ActionListener{
    public static final int MAP_WIDTH = GameMap.COLS * GameMap.TILE_SIZE;
    public static final int MAP_HEIGTH = GameMap.ROWS * GameMap.TILE_SIZE;

    private Timer timer;
    private GameMap map;
    private WaveManager waveManager;
    private ArrayList<Enemy> enemies;

    public GamePanel(){
        setPreferredSize(new Dimension(MAP_WIDTH, MAP_HEIGTH));
        setFocusable(true);

        map = new GameMap();
        enemies = new ArrayList<>();
        waveManager = new WaveManager(map.getWaypoints());

        addKeyListener(new KeyAdapter(){
            @Override
            public void keyPressed(KeyEvent e){
                if(e.getKeyCode() == KeyEvent.VK_SPACE){
                    waveManager.startNextWave();
                }
            }
        });

        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e){
        update();
        repaint();
    }

    private void update(){
        waveManager.update(enemies);

        for(Enemy enemy : enemies){
            enemy.update();
        }

        enemies.removeIf(enemy -> enemy.hasReachedEnd());

        if(waveManager.isWaveActive() && waveManager.allEnemiesSpawned() && enemies.isEmpty()){
            waveManager.finishWave();
        }
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        map.draw(g2);

        for(Enemy enemy : enemies){
            enemy.draw(g2);
        }

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.drawString("Wave: " + waveManager.getCurrentWave() + "   (press SPACE to start next wave)", 10, 490);
    }
}