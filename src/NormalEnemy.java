import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

public class NormalEnemy extends Enemy{
    public NormalEnemy(ArrayList<Point> waypoints, int wave){
        super(waypoints, scaleHealth(100, wave), 1.5, 10, 28, new Color(200, 50, 50));
    }
}
