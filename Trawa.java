public class Trawa extends Roslina{
    public Trawa(Swiat mojS, int x, int y) {
        super(mojS,0,0,x,y);
    }
    public void rozmnazanie(int mx,int my) {
        this.mojS.dodajOrganizm(new Trawa(mojS, mx, my));
        //robi nowa trawe
    }
    public String rysowanie() {
        return "Tr";
    }
    public String gatunek() {
        return "trawa";
    }
}
