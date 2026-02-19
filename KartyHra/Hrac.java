import java.util.Random;
import java.util.ArrayList;
/**
 * Write a description of class Hrac here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Hrac {
    private Karty karty;
    private Random nahodne;
    private int nahodneCislo;
    private String symbol;
    private String cislo;
    private String porovnanieSymbol;
    private String porovnanieCislo;
    private String[] casti;
    private boolean znova;
    private ArrayList<String> aktualneKarty;
    private ArrayList<String> spravneKarty;
    public Hrac(Karty hracieKarty) {
        this.karty = hracieKarty;
        this.aktualneKarty = new ArrayList<String>();
        this.spravneKarty = new ArrayList<String>();
        this.nahodne = new Random();
    }
    
    public void dostanKarty() {
        this.karty.vytvorKrabicku();
        int i;
        for (i = 1; i <= 5; i++) {
            this.nahodneCislo = nahodne.nextInt(this.karty.kolkoKariet());
            this.aktualneKarty.add(this.karty.dajKartu(this.nahodneCislo));
            this.karty.vyberKartu(this.nahodneCislo);
        }
    }
    
    public void zobrazRuku() {
        int i = 1;
        for (String karta : aktualneKarty) {
            System.out.println("Toto je "+ i + ". " + karta);
            i++;
        }
    }
    
    public void tahajKartu() {
        this.nahodneCislo = nahodne.nextInt(this.karty.kolkoKariet());
        this.aktualneKarty.add(this.karty.dajKartu(this.nahodneCislo));
        this.karty.vyberKartu(this.nahodneCislo);
        this.spravneKarty.clear();
        this.karty.nastredNahodnuKartu();
        this.zobrazRuku();
        this.karty.nastredVypisKartu();
        this.vypisMoznosti();
    }
    
    public void vypisMoznosti() {
        for (String karta : aktualneKarty) {
            this.casti = karta.split(" ");
            this.symbol = casti[0];
            this.cislo = casti[1];
            if (this.symbol.equals(karty.getSymbolStred())) {
                this.spravneKarty.add(karta);
            } else if (this.cislo.equals(karty.getCisloStred())) {
                this.spravneKarty.add(karta);
            }
        }
        for (String karta : this.spravneKarty) {
            System.out.println("Mozes dat tuto kartu: " + karta);
        }
    }
    
    public void dajKartu(String nazovKarty) {
        if(!this.spravneKarty.isEmpty()) {
            if (spravneKarty.contains(nazovKarty)) {
                //this.karty.nastavKartu(nazovKarty);
                this.aktualneKarty.remove(nazovKarty);
                this.spravneKarty.remove(nazovKarty);
                this.casti = nazovKarty.split(" ");
                this.porovnanieCislo = casti[1];
                for (String karta : spravneKarty) {
                    this.casti = karta.split(" ");
                    this.cislo = casti[1];
                    if (this.cislo.equals(this.porovnanieCislo)) {
                        this.znova = true;
                    } 
                }
                if (znova) {
                    this.karty.nastredNastavKartu(nazovKarty);
                    this.zobrazRuku();
                    this.spravneKarty.clear();
                    this.karty.nastredVypisKartu();
                    this.vypisMoznosti();
                    //Ak je znova true, tak idem ja 
                } else {
                    this.karty.nastredNastavKartu(nazovKarty);
                    this.zobrazRuku();
                    this.spravneKarty.clear();
                    this.karty.nastredVypisKartu();
                    this.vypisMoznosti();
                    //Ak je znova false, ide pocitac to treba potom dplnit
                }
            } else {
                System.out.println("Zle si zadal kartu!");
                this.spravneKarty.clear();
                this.karty.nastredVypisKartu();
                this.zobrazRuku();
                this.vypisMoznosti();
            }
        } else {
            System.out.println("Musis si tahat!");   
        }
    }
}