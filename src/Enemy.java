import java.awt.*;
import java.util.ArrayList;

public class Enemy{
    private ArrayList<Point> waypoints;
    private double x;
    private double y;
    private int targetIndex = 1;
    private int health;
    private int maxHealth;
    private double speed;
    private int reward;
    private int size;
    private Color color;
    private int slowTimer = 0;
    private boolean reachedEnd = false;

    public Enemy(ArrayList<Point> waypoints, int health, double speed, int reward, int size, Color color){
        this.waypoints = waypoints;
        this.health = health;
        this.maxHealth = health;
        this.speed = speed;
        this.reward = reward;
        this.size = size;
        this.color = color;
        this.x = waypoints.get(0).x;
        this.y = waypoints.get(0).y;
    }

    //Ienaidnieki kļūst stiprāki katru wave
    protected static int scaleHealth(int baseHealth, int wave){
        return (int) (baseHealth * (1 + 0.15 * (wave - 1)));
    }

    public void update(){
        if(reachedEnd){
            return;
        }

        double currentSpeed = speed;
        if(slowTimer > 0){
            currentSpeed = speed * 0.5;
            slowTimer--;
        }

        Point target = waypoints.get(targetIndex);
        double dx = target.x - x;
        double dy = target.y - y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if(distance <= currentSpeed){
            //Tika pie waypoint un aiziet uz nākošo
            x = target.x;
            y = target.y;
            targetIndex++;
            if(targetIndex >= waypoints.size()){
                reachedEnd = true;
            }
        }else{
            x += dx / distance * currentSpeed;
            y += dy / distance * currentSpeed;
        }
    }

    public void takeDamage(int damage){
        health -= damage;
    }

    //Slow efekts
    public void slow(){
        slowTimer = 90; //1.5 sekundes
    }

    public boolean isDead(){
        return health <= 0;
    }

    public boolean hasReachedEnd(){
        return reachedEnd;
    }

    public int getReward(){
        return reward;
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public void draw(Graphics2D g){
        int px = (int) x;
        int py = (int) y;

        //Ēna
        g.setColor(new Color(0, 0, 0, 60));
        g.fillOval(px - size / 2 + 2, py - size / 2 + 4, size, size);

        //Ķermenis
        g.setColor(color);
        g.fillOval(px - size / 2, py - size / 2, size, size);

        //Outline (Zils kad ir Slowed)
        if(slowTimer > 0){
            g.setColor(new Color(120, 220, 255));
        }else{
            g.setColor(color.darker());
        }
        g.setStroke(new BasicStroke(3));
        g.drawOval(px - size / 2, py - size / 2, size, size);
        g.setStroke(new BasicStroke(1));

        //Acis
        g.setColor(Color.WHITE);
        g.fillOval(px - 7, py - 6, 6, 6);
        g.fillOval(px + 1, py - 6, 6, 6);
        g.setColor(Color.BLACK);
        g.fillOval(px - 5, py - 4, 3, 3);
        g.fillOval(px + 3, py - 4, 3, 3);

        //Health bar
        int barY = py - size / 2 - 10;
        g.setColor(Color.DARK_GRAY);
        g.fillRect(px - size / 2, barY, size, 5);
        g.setColor(new Color(60, 200, 60));
        g.fillRect(px - size / 2, barY, (int) (size * health / (double) maxHealth), 5);
    }
}