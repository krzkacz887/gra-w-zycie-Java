import java.util.Random;

public abstract class Roslina extends Organizm{
    public Roslina(Swiat mojS, int sila, int ini, int x, int y){
        super(mojS,sila,ini,x,y);
    }

    public void akcja(){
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
    public int czyOdstrasza(Organizm org) {
        return 0;
    }
    public int ucieczka() {
        return 0;
    }
    public void kolizja(Organizm org,int mx,int my) {
		if (sila >= org.GetSila()) {
			if (org.ucieczka()==1) {
					if (this.mojS.sprLok(x, y + 1) == 0) {
						org.SetY(org.GetY()+1);
					}
					else if (this.mojS.sprLok(x + 1, y) == 0) {
						org.SetX(org.GetX() + 1);
					}
					else if (this.mojS.sprLok(x - 1, y) == 0) {
						org.SetX(org.GetX() -1);
					}
					else if (this.mojS.sprLok(x, y - 1) == 0) {
						org.SetY(org.GetY() - 1);
					}
					else mojS.zabijOrganizm(org);
					rozmnazanie(mx, my);
			}
			else
			{
				mojS.zabijOrganizm(org);
				rozmnazanie(mx, my);
			}
		}
		else mojS.zabijOrganizm(this);
	//walka
}

}

