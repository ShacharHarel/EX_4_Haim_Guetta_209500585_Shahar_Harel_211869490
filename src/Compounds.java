// Haim Guetta- 209500585  ,Shahar Harel-211869490
public class Compounds {
    private int haycount=0;
    private int waterCount=0;
    private final int[] cowState;

    public Compounds(int n){
        cowState=new int[n];
    }

    public synchronized void eat (int id){
        if(haycount>=5) System.out.println("ERROR: More then 5 cow in hay");
        haycount++;
        cowState[id]=1;
        System.out.print("cow "+id+" eat hay, ");
        System.out.println("hay count: "+haycount);
    }
    public synchronized void finishEating(){
        haycount--;
    }
    public synchronized void drink(int id){
        if(cowState[id]==0) System.out.println("ERROR: Cow "+id+" is not eating");
        if(waterCount>=3) System.out.println("ERROR: More then 3 cow in water");
        waterCount++;
        cowState[id]=2;
        System.out.print("cow "+id+" drink water, ");
        System.out.println("water count: "+waterCount);
    }
    public synchronized void finishDrinking(){
        waterCount--;
    }
    public synchronized void walk(int id){
        if (cowState[id]<2) System.out.println("ERROR: Cow "+id+" is not drinking or eating");
        System.out.println("cow "+id+" walk");
    }
}


