
import java.util.ArrayList;

import javax.swing.JPanel;

public class Swiat {
    private int x,y;
    private int czyZyje;
    private JPanel info;
    private int stanB = 1;
    private int licznik = 5;
    private ArrayList<Organizm> Organizmy;
    private Organizm czlek;
    public Swiat(int x, int y, JPanel info) {
        this.x = x;
        this.y = y;
        this.info = info;
        this.czlek = null;
    }
    public Organizm getCzlowiek() {
        return czlek;
    }
    public void SetCzlowiek(Organizm czlek){
        this.czlek = czlek;
    }
    public int GetCzyZyje(){
        return czyZyje;
    }
    public int GetLenOrg(){
        return Organizmy.size();
    }
    public int GetX(){
        return x;
    }
    public int GetStan(){
        return stanB;
    } 
    public void setStan(int stan){
        this.stanB=stan;
    }
    public int GetLicznik(){
        return licznik;
    }
    public void setLicznik(int licznik){
        this.licznik = licznik;
    }
    public void startP() {
        if (GetStan() == 1) {
            setStan(2);
        }
    }
    public void SetX(int x) {
        this.x = x;
    }
    public int GetY(){
        return y;
    }
    public void SetY(int y) {
        this.y = y;
    }
    public int sprLok(int x, int y){
        if (x<0 || y<0 || x>=this.x || y>=this.y) {
            return 1;
        }
        for (int i = 0; i < Organizmy.size(); i++) {
            if (Organizmy.get(i).GetY() == y && Organizmy.get(i).GetX() == x) {
                return 2;
            }
        }
        return 0;
    }
    public void kolejnosc(){
        for (int i = 0; i < Organizmy.size(); i++) {
            for (int j = i+1; j < Organizmy.size(); j++) {
                Organizm tmp=Organizmy.get(i);
                if (Organizmy.get(j).GetSila() > Organizmy.get(i).GetSila()) {
                    Organizmy.set(i,Organizmy.get(j));
                    Organizmy.set(j,tmp);
                }
            }
        }
    }
    public Organizm getOrg(int x, int y) {
        for (int i = 0; i < Organizmy.size(); i++) {
            Organizm org = Organizmy.get(i);
            if (org.GetY() == y && org.GetX() == x) {
                return org;
            }
        }
        return null;
    }
    public Organizm getOrg(int nr) {
        Organizm org = Organizmy.get(nr);
        return org;
    }
    public void zabijOrganizm(Organizm org) {
        int i=0;
        for (i = 0; i < Organizmy.size(); i++) {
            if (Organizmy.get(i).GetY() == org.GetY() && Organizmy.get(i).GetX() == org.GetX()) {
                Ekran.tekstD(info,Organizmy.get(i).gatunek());
                Organizmy.remove(i);
                break;
            }
        }
        if (org.gatunek() == "czlowiek")czyZyje = 0;
        org = null;
    }
    public void zabijOrganizm(int nr) {
        Organizmy.remove(nr);
    }
    public void dodajOrganizm(Organizm org) {
        Organizmy.add(org);
        Ekran.tekstU(info,org.gatunek());
    }
    public void wykonajTure(){
        kolejnosc();
        for (int i = 0; i < Organizmy.size(); i++) {
            Organizmy.get(i).SetWiek(Organizmy.get(i).GetWiek()+1);
            Organizmy.get(i).akcja();
        }
        if (czyZyje == 1) {
            //ruchy gracza
        }
        //wypisz opcje, menu
        if (GetStan() == 2) {
            setLicznik(GetLicznik() - 1);
            if (GetLicznik() == 0) setStan(0);
        }
        if (GetStan() == 0) {
            setLicznik(GetLicznik() + 1);
            if (GetLicznik() == 5) setStan(1);
        }
    }
    public void basic(){
    Organizmy = new ArrayList<>();
    Organizmy.add(new Czlowiek(this,6, 6));
    czlek = Organizmy.get(0);
    Organizmy.add(new Owca(this,0, 0));
	Organizmy.add(new Owca(this,1, 1));
	Organizmy.add(new Wilk(this,2, 2));
     
	Organizmy.add(new Lis(this, 6, 5));
	Organizmy.add(new Antylopa(this, 9, 1));
	Organizmy.add(new Zolw(this, 9, 5));
	Organizmy.add(new Mlecz(this, 9, 9));
    
    }

}
