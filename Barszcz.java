import java.util.Random;

public class Barszcz extends Roslina{
    public Barszcz(Swiat mojS, int x, int y) {
        super(mojS,10,0,x,y);
    }
    @Override
    public void akcja() {
        Random random1 = new Random();
        if(random1.nextInt(100) < 5){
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
        int kXY[][] = { {-1,0},{1,0},{0,-1},{0,1},{-1,1},{1,1},{1,-1},{-1,-1} };
        int i =0;
        while(i<8){
            if (this.mojS.sprLok(kXY[i][0],kXY[i][1])==2) {
                if(this.mojS.getOrg(kXY[i][0],kXY[i][1]).GetIni() > 0)mojS.zabijOrganizm(mojS.getOrg(kXY[i][0],kXY[i][1]));
            }
            i++;
        }
        //if (this->mojS->getOrg(x - 1, y)->GetIni() > 0)mojS->zabijOrganizm(mojS->getOrg(x - 1, y));
        //if (this->mojS->getOrg(x , y+1)->GetIni() > 0)mojS->zabijOrganizm(mojS->getOrg(x , y+1));
        //if (this->mojS->getOrg(x , y-1)->GetIni() > 0)mojS->zabijOrganizm(mojS->getOrg(x, y-1));
        //chodzi
        
    }

    
    public void kolizja(Organizm org, int mx, int my) {
        if (org.GetIni() > 0)mojS.zabijOrganizm(org);
    }
    public void rozmnazanie(int mx,int my) {
        this.mojS.dodajOrganizm(new Barszcz(mojS, mx, my));
        //robi nowa trawe
    }
    public String rysowanie() {
        return "Ba";
    }
    public String gatunek() {
        return "barszcz";
    }
}
