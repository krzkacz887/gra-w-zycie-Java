
public class Jagody extends Roslina{
    public Jagody(Swiat mojS, int x, int y) {
        super(mojS,99,0,x,y);
    }
    public void rozmnazanie(int mx,int my) {
        this.mojS.dodajOrganizm(new Jagody(mojS, mx, my));
        //robi nowa trawe
    }
    public String rysowanie() {
        return "Ja";
    }
    public String gatunek() {
        return "jagody";
    }
}

