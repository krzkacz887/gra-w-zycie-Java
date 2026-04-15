import java.util.Random;

public class Lis extends Zwierze{
    public Lis(Swiat mojS, int x, int y) {
        super(mojS, 3, 7, x, y);
    }
    @Override
    public void akcja() {
        Random random = new Random();
        int zm = random.nextInt(4);
        int xy[][] = { {-1,0},{1,0},{0,-1},{0,1} };
        int mx = x+xy[zm][0], my = y+xy[zm][1];
        int wyn = mojS.sprLok(mx,my);
        if (wyn == 2) {//jest inne zwierze
            if (mojS.getOrg(mx, my).gatunek() == gatunek()) this.rozmnazanie(mx, my);//jest w kazdym zwierzu
            else if(this.mojS.getOrg(mx, my).GetSila()<=sila) kolizja(this.mojS.getOrg(mx, my), mx, my);
        }
        else if (wyn == 0) {//jest puste
            x = mx;
            y = my;
        }
    }
    public void rozmnazanie(int mx,int my) {
        lok loka = znajdzMnoz(x, y, mx, my);
        if (loka.x > 0 && loka.y > 0)this.mojS.dodajOrganizm(new Lis(mojS, loka.x, loka.y));
        //robi nowa antylope
    }
    public String rysowanie() {
        return "Li";
    }
    public String gatunek() {
        return "lis";
    }
}
