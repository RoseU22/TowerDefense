import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

public class FastEnemy extends Enemy{
    public FastEnemy(ArrayList<Point> waypoints, int wave){
        super(waypoints, scaleHealth(60, wave), 2.5, 12, 22, new Color(240, 190, 40));
    }
}
