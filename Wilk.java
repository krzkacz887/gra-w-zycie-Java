public class Wilk extends Zwierze{
    public Wilk(Swiat mojS,int x, int y){
        super(mojS,9,5,x,y);
    }
    public void rozmnazanie(int mx,int my) {
        lok loka = znajdzMnoz(x, y, mx, my);
        if (loka.x > 0 && loka.y > 0)this.mojS.dodajOrganizm(new Wilk(mojS, loka.x, loka.y));
        //robi nowego wilka
    }
    public String gatunek(){
        return "wilk";
    }
    public String rysowanie() {
        return "Wi";
    }
}
