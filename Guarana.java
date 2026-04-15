
public class Guarana extends Roslina{
    public Guarana(Swiat mojS, int x, int y) {
        super(mojS,0,0,x,y);
    }

    public void kolizja(Organizm org, int mx, int my) {
        if (org.GetIni() > 0)org.SetSila(org.GetSila() + 3);
    }
    public void rozmnazanie(int mx,int my) {
        this.mojS.dodajOrganizm(new Guarana(mojS, mx, my));
        //robi nowa trawe
    }
    public String rysowanie() {
        return "Gu";
    }
    public String gatunek() {
        return "guarana";
    }
}

