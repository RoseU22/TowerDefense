import java.awt.*;
import java.util.ArrayList;

public class GameMap {
    public static final int TILE_SIZE = 50;
    public static final int COLS = 15;
    public static final int ROWS = 10;

    private boolean[][] pathTiles = new boolean[COLS][ROWS];
    private boolean[][] treeTiles = new boolean[COLS][ROWS];
    private ArrayList<Point> waypoints = new ArrayList<>();

    //Ceļa stūri kā {column, row}
    private int[][] corners = { {0, 1}, {12, 1}, {12, 4}, {2, 4}, {2, 7}, {14, 7} };

    //Koki kā {column, row}
    private int[][] trees = {
        {3, 0}, {8, 0}, {13, 0}, {14, 3}, {5, 2}, {9, 3}, {1, 5},
        {6, 5}, {10, 5}, {13, 5}, {0, 8}, {5, 9}, {11, 9}, {8, 8}
    };

    public GameMap(){
        buildPath();
        for (int[] tree : trees){
            treeTiles[tree[0]][tree[1]] = true;
        }
    }

    //Izveido ceļa punktus un atzīme ceļa lauciņus
    private void buildPath(){
        for (int i = 0; i < corners.length; i++){
            int col = corners[i][0];
            int row = corners[i][1];
            waypoints.add(new Point(col * TILE_SIZE + TILE_SIZE / 2, row * TILE_SIZE + TILE_SIZE / 2));
            
            if(i > 0){
                int prevCol = corners[i - 1][0];
                int prevRow = corners[i - 1][1];
                
                for(int c = Math.min(col, prevCol); c <= Math.max(col, prevCol); c++){
                    for(int r = Math.min(row, prevRow); r <= Math.max(row, prevRow); r++){
                        pathTiles[c][r] = true;
                    }
                }
            }
        }
    }

    public ArrayList<Point> getWaypoints(){
        return waypoints;
    }

    //Torni var uzbūvēt tikai tur kur nav koka
    public boolean canBuild(int col, int row){
        if(col < 0 || col >= COLS || row < 0 || row >= ROWS){
            return false;
        }
        return !pathTiles[col][row] && !treeTiles[col][row];
    }

    public void draw(Graphics2D g){
        for(int col = 0; col < COLS; col++){
            for(int row = 0; row < ROWS; row++){
                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;

                if(pathTiles[col][row]){
                    g.setColor(new Color(222, 190, 140));
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                    g.setColor(new Color(205, 170, 120));
                    g.drawRect(x, y, TILE_SIZE - 1, TILE_SIZE - 1);
                }else{
                    if((col + row) % 2 == 0){
                        g.setColor(new Color(88, 160, 70));
                    }else{
                        g.setColor(new Color(80, 150, 64));
                    }
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                }

                if(treeTiles[col][row]){
                    drawTree(g, x, y);
                }
            }
        }
        drawStart(g);
        drawBase(g);
    }

    private void drawTree(Graphics2D g, int x, int y){
        g.setColor(new Color(110, 75, 40));
        g.fillRect(x + 21, y + 28, 8, 14);
        g.setColor(new Color(30, 110, 45));
        g.fillOval(x + 9, y + 6, 32, 30);
        g.setColor(new Color(45, 140, 60));
        g.fillOval(x + 14, y + 10, 18, 16);
    }

    private void drawStart(Graphics2D g){
        Point start = waypoints.get(0);
        g.setColor(new Color(120, 80, 40));
        g.setFont(new Font("Arial", Font.BOLD, 11));
        g.drawString("START", start.x - 17, start.y + 4);
    }

    private void drawBase(Graphics2D g){
        Point base = waypoints.get(waypoints.size() - 1);
        int x = base.x - 22;
        int y = base.y - 22;

        g.setColor(new Color(130, 130, 140));
        g.fillRect(x, y + 8, 44, 36);
        g.setColor(new Color(100, 100, 110));
        for(int i = 0; i < 4; i++){
            g.fillRect(x + i * 12, y, 8, 10);
        }
        g.setColor(new Color(60, 40, 30));
        g.fillRect(base.x - 6, y + 26, 12, 18);

        g.setColor(Color.DARK_GRAY);
        g.drawLine(base.x, y - 16, base.x, y + 8);
        g.setColor(new Color(200, 40, 40));
        g.fillRect(base.x, y - 14, 14, 9);
    }
}
