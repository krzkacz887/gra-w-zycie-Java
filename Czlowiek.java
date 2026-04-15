public class Czlowiek extends Zwierze{
    private int zx,zy;
    public Czlowiek(Swiat mojS,int x, int y){
        super(mojS,5,4,x,y);
    }
    public void rozmnazanie(int mx,int my) {
        lok loka = znajdzMnoz(x, y, mx, my);
        if (loka.x > 0 && loka.y > 0)this.mojS.dodajOrganizm(new Wilk(mojS, loka.x, loka.y));
        //robi nowego wilka
    }
    @Override
    public int czyOdstrasza(Organizm org) {
        if (mojS.GetStan() == 2) return 1;
        else return 0;
    }
    public String gatunek(){
        return "czlowiek";
    }
    public String rysowanie() {
        return "Cz";
    }
    public int GetzX(){
        return zx;
    }
    public int GetzY(){
        return zy;
    }
    public void ruch(int zx,int zy) {
        int mx = zx + x, my = zy + y;
        int wyn = mojS.sprLok(mx, my);
        if (wyn == 2) {//jest inne zwierze
            if (mojS.getOrg(mx, my).gatunek() == gatunek()) this.rozmnazanie(mx, my);//jest w kazdym zwierzu
            else kolizja(this.mojS.getOrg(mx, my), mx, my);
        }
        else if (wyn == 0) {//jest puste
            x = mx;
            y = my;
        }
        //chodzi
    }
    @Override
    public void akcja(){}
}
