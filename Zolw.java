import java.util.Random;

public class Zolw extends Zwierze{
    public Zolw(Swiat mojS, int x, int y) {
        super(mojS, 2, 1, x, y);
    }
    @Override
    public void akcja() {
        Random random1 = new Random();
        if(random1.nextInt(4)==0){
        Random random = new Random();
        int zm = random.nextInt(4);
        int xy[][] = { {-1,0},{1,0},{0,-1},{0,1} };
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
    }
    public void rozmnazanie(int mx,int my) {
        lok loka = znajdzMnoz(x, y, mx, my);
        if (loka.x > 0 && loka.y > 0)this.mojS.dodajOrganizm(new Zolw(mojS, loka.x, loka.y));
        //robi zolw
    }
    public String rysowanie() {
        return "Zl";
    }
    public String gatunek() {
        return "zolw";
    }
    public int czyOdstrasza(Organizm org) {
        if (org.GetSila() <= 5) return 1;
        else return 0;
    }
}
