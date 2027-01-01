import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;;

public class TankEnemy extends Enemy{
    public TankEnemy(ArrayList<Point> waypoints, int wave){
        super(waypoints, scaleHealth(300, wave), 0.9, 25, 36, new Color(110, 60, 150));
    }
}