import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class Ekran {
    //private static int wiel = 3;
    public static JPanel info = new JPanel(); // panel na komunikaty

    public void Start(Swiat mojS){
        int wiel = mojS.GetX();
    SwingUtilities.invokeLater(() -> {
        okno(mojS,wiel);
    });
    }
    public static void tekstD(JPanel info,String gatunek){
        JLabel msg = new JLabel("zabito "+ gatunek);
        info.add(msg);
    }
    public static void tekstU(JPanel info,String gatunek){
        JLabel msg = new JLabel("urodzono "+ gatunek);
        info.add(msg);
    }
    private JButton createSquareButton(String text, int size) {
        JButton button = new JButton(text);
        Dimension squareSize = new Dimension(size, size);
        button.setPreferredSize(squareSize);
        button.setMinimumSize(squareSize);
        button.setMaximumSize(squareSize);
        return button;
    }
    public void dodajK(Swiat mojS,int a,int b){
            String org = JOptionPane.showInputDialog(null, "podaj gatunek", "dodaj na pole", JOptionPane.PLAIN_MESSAGE);
                if (org.equals("antylopa")) mojS.dodajOrganizm(new Antylopa(mojS,a,b));
				if (org.equals("barszcz")) mojS.dodajOrganizm(new Barszcz(mojS,a,b));
				if (org.equals("guarana")) mojS.dodajOrganizm(new Guarana(mojS,a,b));
				if (org.equals("jagody")) mojS.dodajOrganizm(new Jagody(mojS,a,b));
				if (org.equals("lis")) mojS.dodajOrganizm(new Lis(mojS,a,b));
				if (org.equals("mlecz")) mojS.dodajOrganizm(new Mlecz(mojS,a,b));
				if (org.equals("owca")) mojS.dodajOrganizm(new Owca(mojS,a,b));
				if (org.equals("trawa")) mojS.dodajOrganizm(new Trawa(mojS,a,b));
				if (org.equals("wilk")) mojS.dodajOrganizm(new Wilk(mojS,a,b));
				if (org.equals("zolw")) mojS.dodajOrganizm(new Zolw(mojS,a,b));
    }
    public void Rplansze(JPanel mapa,int x,Swiat mojS){ // rysowanie mapy gry
        for (int i = 0; i < x; i++) {
            for (int j = 0;j<x;j++){
                String txt = " ";
            if(mojS.sprLok(j,i)==2){ txt=mojS.getOrg(j,i).rysowanie(); }
            JButton button = createSquareButton(txt,1);
            int a=j,b=i;
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if(mojS.sprLok(a,b)==0){
                        dodajK(mojS,a,b);
                    }
                    System.out.println(a+"."+b); // dodawanie 
                }
            });
            button.setBounds(0, 0, 0, 0); // x, y, width, height
            mapa.add(button);
            }
        }
        mapa.setBounds(x,x,70*x,32*x);
    }
    public void stanM(Swiat mojS, JPanel opcje){
        JLabel licz = new JLabel("tarcza azula "+mojS.GetLicznik()+" stan "+mojS.GetStan());
        opcje.add(licz);
        
    }
    public void zapisP(Swiat mojS){
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("gra.txt"))) {
            	for (int i = 0; i < mojS.GetLenOrg(); i++) {
                    bw.write(mojS.getOrg(i).gatunek()+" "+mojS.getOrg(i).GetY()+" "+mojS.getOrg(i).GetX());
                    bw.newLine();
                }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void wczytP(Swiat mojS){
        try (BufferedReader br = new BufferedReader(new FileReader("gra.txt"))) {
            String line;
            int dl = mojS.GetLenOrg();
            for (int i = 0; i < dl; i++) {
                System.out.println(mojS.getOrg(0).gatunek());
                mojS.zabijOrganizm(0);
            }
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                String org = parts[0];
                if (org.equals("czlowiek")) {
                    System.out.println(org);
					mojS.dodajOrganizm(new Czlowiek(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
					mojS.SetCzlowiek(mojS.getOrg(Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				}
				if (org.equals("antylopa")) mojS.dodajOrganizm(new Antylopa(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				if (org.equals("barszcz")) mojS.dodajOrganizm(new Barszcz(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				if (org.equals("guarana")) mojS.dodajOrganizm(new Guarana(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				if (org.equals("jagody")) mojS.dodajOrganizm(new Jagody(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				if (org.equals("lis")) mojS.dodajOrganizm(new Lis(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				if (org.equals("mlecz")) mojS.dodajOrganizm(new Mlecz(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				if (org.equals("owca")) mojS.dodajOrganizm(new Owca(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				if (org.equals("trawa")) mojS.dodajOrganizm(new Trawa(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				if (org.equals("wilk")) mojS.dodajOrganizm(new Wilk(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
				if (org.equals("zolw")) mojS.dodajOrganizm(new Zolw(mojS,Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void okno(Swiat mojS,int wiel) {
        JFrame frame = new JFrame("Symulator gry");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(null);

        JPanel panel = new JPanel(new GridLayout(wiel, wiel, 1, 1)); //panel na mape

        Rplansze(panel,wiel,mojS);
        ////////////////////////////////////////////////////////
        JPanel plik = new JPanel(); //panel na opcje
        plik.setBorder(BorderFactory.createLineBorder(Color.black));
        plik.setBounds(1600,700,200,40);
        JButton zapis = new JButton("zapisz");
        zapis.addActionListener(new ActionListener() {//ruch gracza
            @Override
            public void actionPerformed(ActionEvent e) {
                zapisP(mojS);
            }
        });
        JButton wczyt = new JButton("wczytaj");
        wczyt.addActionListener(new ActionListener() {//ruch gracza
            @Override
            public void actionPerformed(ActionEvent e) {
                wczytP(mojS);
            }
        });
        plik.add(zapis);
        plik.add(wczyt);
        frame.add(plik);
        ///////////////////////////////////////////////////////////////
        JPanel opcje = new JPanel(); //panel na opcje
        opcje.setBorder(BorderFactory.createLineBorder(Color.black));
        JButton ruch = new JButton("ruch");
        JButton lewo = new JButton("<");
        JButton prawo = new JButton(">");
        JButton gora = new JButton("^");
        JButton dol = new JButton("v");
        JButton moc = new JButton("moc");
        JLabel licz = new JLabel("tarcza azula "+mojS.GetLicznik()+" stan "+mojS.GetStan());
        opcje.add(ruch);
        opcje.add(gora);
        opcje.add(moc);
        opcje.add(lewo);
        opcje.add(dol);
        opcje.add(prawo);
        opcje.add(licz);
        ruch.addActionListener(new ActionListener() {//ruch gracza
            @Override
            public void actionPerformed(ActionEvent e) {
                opcje.remove(6);
                info.removeAll();
                info.revalidate();
                info.repaint();
                mojS.wykonajTure();
                panel.removeAll();
                Rplansze(panel,wiel,mojS);
                panel.revalidate();
                panel.repaint();
                stanM(mojS,opcje);
            }
        });
        gora.addActionListener(new ActionListener() {//ruch gracza
            @Override
            public void actionPerformed(ActionEvent e) {
                opcje.remove(6);
                info.removeAll();
                info.revalidate();
                info.repaint();
                mojS.getCzlowiek().ruch(0, -1);
                mojS.wykonajTure();
                panel.removeAll();
                Rplansze(panel,wiel,mojS);
                panel.revalidate();
                panel.repaint();
                stanM(mojS,opcje);

            }
        });
        dol.addActionListener(new ActionListener() {//ruch gracza
            @Override
            public void actionPerformed(ActionEvent e) {
                opcje.remove(6);
                info.removeAll();
                info.revalidate();
                info.repaint();
                mojS.getCzlowiek().ruch(0, 1);
                mojS.wykonajTure();
                panel.removeAll();
                Rplansze(panel,wiel,mojS);
                panel.revalidate();
                panel.repaint();
                stanM(mojS,opcje);
            }
        });
        lewo.addActionListener(new ActionListener() {//ruch gracza
            @Override
            public void actionPerformed(ActionEvent e) {
                opcje.remove(6);
                info.removeAll();
                info.revalidate();
                info.repaint();
                mojS.getCzlowiek().ruch(-1, 0);
                mojS.wykonajTure();
                panel.removeAll();
                Rplansze(panel,wiel,mojS);
                panel.revalidate();
                panel.repaint();
                stanM(mojS,opcje);
            }
        });
        prawo.addActionListener(new ActionListener() {//ruch gracza
            @Override
            public void actionPerformed(ActionEvent e) {
                info.removeAll();
                opcje.remove(6);
                info.revalidate();
                info.repaint();
                mojS.getCzlowiek().ruch(1, 0);
                mojS.wykonajTure();
                panel.removeAll();
                Rplansze(panel,wiel,mojS);
                panel.revalidate();
                panel.repaint();
                stanM(mojS,opcje);
            }
        });
        moc.addActionListener(new ActionListener() {//ruch gracza
            @Override
            public void actionPerformed(ActionEvent e) {
                opcje.remove(6);
                info.removeAll();
                info.revalidate();
                info.repaint();
                mojS.startP();
                mojS.wykonajTure();
                panel.removeAll();
                Rplansze(panel,wiel,mojS);
                panel.revalidate();
                panel.repaint();
                stanM(mojS,opcje);
            }
        });


        opcje.setBounds(1600,100,200,120);

        info.setBounds(1600,300,100,300);
        frame.add(info);
        frame.add(opcje);
        frame.add(panel);
        frame.setVisible(true);
    }
    
}
