import java.util.Random;

public class Antylopa extends Zwierze{
    public Antylopa(Swiat mojS, int x, int y) {
        super(mojS, 4, 4, x, y);
    }
    @Override
    public void akcja() {
        Random random = new Random();
        int zm = random.nextInt(4);
        int xy[][] = { {-2,0},{2,0},{0,-2},{0,2} };
        int mx = x+xy[zm][0], my = y+xy[zm][1];
        int wyn = mojS.sprLok(mx,my);
        if (wyn == 2) {//jest inne zwierze
            if (mojS.getOrg(mx, my).gatunek() == gatunek()) this.rozmnazanie(mx, my);//jest w kazdym zwierzu
            else kolizja(this.mojS.getOrg(mx, my), mx, my);
        }
        else if (wyn == 0) {//jest puste
            x = mx;
            y = my;
        }
    }
    @Override
    public int ucieczka() {
        Random random = new Random();
        int zm = random.nextInt() % 2;
        if (zm == 1) return 1;
        else return 0;
    }
    public void rozmnazanie(int mx,int my) {
        lok loka = znajdzMnoz(x, y, mx, my);
        if (loka.x > 0 && loka.y > 0)this.mojS.dodajOrganizm(new Antylopa(mojS, loka.x, loka.y));
        //robi nowa antylope
    }
    public String rysowanie() {
        return "An";
    }
    public String gatunek() {
        return "antylopa";
    }
}
