
import java.util.Random;
public abstract class Organizm{

    protected int sila;
    protected int ini;
    protected int x,y;
    protected Swiat mojS;
    protected int wiek;
    
    public Organizm(Swiat mojS, int sila, int ini, int x, int y) {
        this.mojS = mojS;
        this.sila = sila;
        this.ini = ini;
        this.wiek = 0;
        this.x = x;
        this.y = y;
    }
    public abstract void akcja();
    public abstract void kolizja(Organizm org,int mx,int my);
    public abstract String rysowanie();
    public abstract String gatunek();
    public int GetSila(){
        return this.sila;
    };
    public void SetWiek(int wiek){
        this.wiek = wiek;
    };
    public int GetWiek(){
        return this.wiek;
    };
    public void SetSila(int sila){
        this.sila = sila;
    };
    public int GetIni(){
        return this.ini;
    };
    public int GetX(){
        return this.x;
    };
    public void SetX(int x){
        this.x = x;
    };
    public int GetY(){
        return this.y;
    };
    public void SetY(int y){
        this.y = y;
    };

    public void ruch(int x, int y){};
    public abstract int czyOdstrasza(Organizm org);
    public abstract int ucieczka();
    public abstract void rozmnazanie(int mx, int my);
    public lok znajdzMnoz(int x, int y, int mx, int my){
        int xk = -1, yk = -1;
        int i = 0;
        Random random = new Random();
        int zm = random.nextInt(4);
        int xy[][] = { {-1,0},{1,0},{0,-1},{0,1} };
        while (i<4){
	        if (mojS.sprLok(x + xy[zm][0], y + xy[zm][1]) == 0) {
		        xk = x + xy[zm][0];
		        yk = y + xy[zm][1];
	        }
	        i++;
	        zm = (zm + i) % 4;
        }
        lok wyn = new lok(xk,yk);
        return wyn;
    };
}