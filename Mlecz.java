import java.util.Random;

public class Mlecz extends Roslina{
    public Mlecz(Swiat mojS, int x, int y) {
        super(mojS,0,0,x,y);
    }
    @Override
    public void akcja(){
        for (int i = 0; i < 3; i++) {
        Random random1 = new Random();
        if(random1.nextInt(10)==0){
            Random random = new Random();
            int zm = random.nextInt(4);
            int xy[][] = { {-1,0},{1,0},{0,-1},{0,1} };
            int mx = x+xy[zm][0], my = y+xy[zm][1];
            int wyn = mojS.sprLok(mx,my);
            if (wyn == 2) {//jest inne zwierze
                if(this.gatunek()!= this.mojS.getOrg(mx, my).gatunek())kolizja(this.mojS.getOrg(mx, my), mx, my);
            }
        else if (wyn == 0) {//jest puste
            rozmnazanie(mx, my);
        }
    }
    }
    }
    public void rozmnazanie(int mx,int my) {
        this.mojS.dodajOrganizm(new Mlecz(mojS, mx, my));
        //robi nowa trawe
    }
    public String rysowanie() {
        return "Ml";
    }
    public String gatunek() {
        return "mlecz";
    }
}