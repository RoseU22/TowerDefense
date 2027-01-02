import java.awt.Color;

public class ArcherTower extends Tower{
    public static final int COST = 50;
    public static final Color COLOR = new Color(60, 170, 80);

    public ArcherTower(int x, int y){
        super(x, y, COST, 120, 15, 30, COLOR, false);
    }
}
