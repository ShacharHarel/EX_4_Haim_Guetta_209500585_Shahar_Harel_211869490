// Haim Guetta- 209500585  ,Shahar Harel-211869490
import java.util.Random;
public class CowThread extends Thread {
    private final int id;
    private final SharedResources resources;
    private final Random random = new Random();
    private final Compounds compounds;
    public CowThread(int id, SharedResources resources, Compounds compounds) {
        this.id = id;
        this.resources = resources;
        this.compounds = compounds;
    }
    private void randomSleep() throws InterruptedException {
        Thread.sleep((random.nextInt(9) + 2) * 1000);
    }
    @Override
    public void run() {
        try {
            resources.hay.acquire();
            compounds.eat(id);
            randomSleep();
            compounds.finishEating();
            resources.hay.release();

            resources.hay.acquire();
            compounds.drink(id);
            randomSleep();
            compounds.finishDrinking();
            resources.hay.release();

            resources.walk.acquire();
            compounds.walk(id);
            resources.walk.release();
            randomSleep();

            resources.mutex.acquire();
            resources.finishedCows++;
            if (resources.finishedCows==resources.N) resources.walk.release();
            resources.mutex.release();

        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
