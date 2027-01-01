import java.awt.Point;
import java.util.ArrayList;

public class WaveManager {
    public static final int TOTAL_WAVES = 10;
    private static final int SPAWN_DELAY = 40;

    private ArrayList<Point> waypoints;
    private int currentWave = 0;
    private boolean waveActive = false;
    private int enemiesToSpawn = 0;
    private int enemiesSpawned = 0;
    private int spawnTimer = 0;

    public WaveManager(ArrayList<Point> waypoints){
        this.waypoints = waypoints;
    }

    public void startNextWave(){
        if(waveActive || currentWave >= TOTAL_WAVES){
            return;
        }
        currentWave++;
        enemiesToSpawn = 5 + currentWave * 2;
        enemiesSpawned = 0;
        spawnTimer = 0;
        waveActive = true;
    }

    //Pievienos jaunu ienaidnieku kad spawn timer beidzās
    public void update(ArrayList<Enemy> enemies){
        if(!waveActive || enemiesSpawned >= enemiesToSpawn){
            return;
        }
        spawnTimer--;
        if(spawnTimer <= 0){
            enemies.add(createEnemy(enemiesSpawned));
            enemiesSpawned++;
            spawnTimer = SPAWN_DELAY;
        }
    }

    //Izvēlās ienaidnieku tipu balstoties uz wave numuru
    private Enemy createEnemy(int index){
        if(currentWave >= 5 && index % 4 == 0){
            return new TankEnemy(waypoints, currentWave);
        }
        if(currentWave >= 3 && index % 3 == 0){
            return new FastEnemy(waypoints, currentWave);
        }
        return new NormalEnemy(waypoints, currentWave);
    }

    public void finishWave(){
        waveActive = false;
    }

    public boolean isWaveActive(){
        return waveActive;
    }

    public boolean allEnemiesSpawned(){
        return enemiesSpawned >= enemiesToSpawn;
    }

    public int getCurrentWave(){
        return currentWave;
    }
}
