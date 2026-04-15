public class Owca extends Zwierze{
    public Owca(Swiat mojS,int x, int y){
        super(mojS,4,4,x,y);
    }
    public void rozmnazanie(int mx,int my) {
        lok loka = znajdzMnoz(x, y, mx, my);
        if (loka.x > 0 && loka.y > 0)this.mojS.dodajOrganizm(new Owca(mojS, loka.x, loka.y));
        //robi nowego wilka
    }
    public String gatunek(){
        return "owca";
    }
    public String rysowanie() {
        return "Ow";
    }
}
