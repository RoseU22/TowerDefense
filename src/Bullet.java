import java.awt.*;

public class Bullet{
    private static final double SPEED = 8;

    private double x;
    private double y;
    private Enemy target;
    private int damage;
    private boolean slows;
    private Color color;
    private boolean active = true;

    public Bullet(double x, double y, Enemy target, int damage, boolean slows, Color color){
        this.x = x;
        this.y = y;
        this.target = target;
        this.damage = damage;
        this.slows = slows;
        this.color = color;
    }

    public void update(){
        //Ja ienaidnieks jau ir pazudis, tad lode arī pazūd
        if(target.isDead() || target.hasReachedEnd()){
            active = false;
            return;
        }

        double dx = target.getX() - x;
        double dy = target.getY() - y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if(distance <= SPEED){
            target.takeDamage(damage);
            if(slows){
                target.slow();
            }
            active = false;
        }else{
            x += dx / distance * SPEED;
            y += dy / distance * SPEED;
        }
    }

    public boolean isActive(){
        return active;
    }

    public void draw(Graphics2D g){
        g.setColor(color);
        g.fillOval((int) x - 5, (int) y - 5, 10, 10);
        g.setColor(Color.WHITE);
        g.drawOval((int) x - 5, (int) y - 5, 10, 10);
    }
}