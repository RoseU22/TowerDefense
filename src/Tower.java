import java.awt.*;
import java.util.ArrayList;

public class Tower {
    private int x;
    private int y;
    private int cost;
    private int range;
    private int damage;
    private int cooldown;
    private Color color;
    private boolean slows;
    private int cooldownTimer = 0;
    private double angle = 0;

    public Tower(int x, int y, int cost, int range, int damage, int cooldown, Color color, boolean slows){
        this.x = x;
        this.y = y;
        this.cost = cost;
        this.range = range;
        this.damage = damage;
        this.cooldown = cooldown;
        this.color = color;
        this.slows = slows;
    }

    public void update(ArrayList<Enemy> enemies, ArrayList<Bullet> bullets){
        if(cooldownTimer > 0){
            cooldownTimer--;
        }

        Enemy target = findTarget(enemies);
        if(target == null){
            return;
        }

        //Pagriež ieroci pret ienaidnieku
        angle = Math.atan2(target.getY() - y, target.getX() - x);

        if(cooldownTimer == 0){
            bullets.add(new Bullet(x, y, target, damage, slows, color));
            cooldownTimer = cooldown;
        }
    }

    //Atrod tuvāko ienaidnieku iekšā savā range
    private Enemy findTarget(ArrayList<Enemy> enemies){
        Enemy closest = null;
        double closestDistance = range;

        for(Enemy enemy : enemies){
            if(enemy.isDead()){
                continue;
            }
            double distance = Math.hypot(enemy.getX() - x, enemy.getY() - y);
            
            if(distance <= closestDistance){
                closest = enemy;
                closestDistance = distance;
            }
        }
        return closest;
    }

    public int getCol(){
        return x / GameMap.TILE_SIZE;
    }

    public int getRow(){
        return y / GameMap.TILE_SIZE;
    }

    //Pārdošana atdod 70% atpakaļ
    public int getSellValue(){
        return (int) (cost * 0.7);
    }

    public void drawRange(Graphics2D g){
        g.setColor(new Color(255, 255, 255, 40));
        g.fillOval(x - range, y - range, range * 2, range * 2);
        g.setColor(new Color(255, 255, 255, 120));
        g.drawOval(x - range, y - range, range * 2, range * 2);
    }

    public void draw(Graphics2D g){
        //base
        g.setColor(new Color(95, 95, 100));
        g.fillRoundRect(x - 20, y - 20, 40, 40, 10, 10);

        //barrel
        g.setColor(color.darker());
        g.setStroke(new BasicStroke(7));
        g.drawLine(x, y, (int) (x + Math.cos(angle) * 22), (int) (y + Math.sin(angle) * 22));
        g.setStroke(new BasicStroke(1));

        //top
        g.setColor(color);
        g.fillOval(x - 14, y - 14, 28, 28);
        g.setColor(Color.WHITE);
        g.fillOval(x - 4, y - 4, 8, 8);
    }
}
