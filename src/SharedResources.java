// Haim Guetta- 209500585  ,Shahar Harel-211869490
import java.util.concurrent.Semaphore;
public class SharedResources {
    public final Semaphore hay = new Semaphore(5);
    public final Semaphore water = new Semaphore(3);
    public final Semaphore mutex = new Semaphore(1);
    public final Semaphore walk = new Semaphore(1);

    public int finishedCows = 0;
    public int N;

    public SharedResources(int N) {
        this.N = N;
    }
}
