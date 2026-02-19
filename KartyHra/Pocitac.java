import java.util.ArrayList;
import java.util.Random;
/**
 * Write a description of class Pocitac here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pocitac {
    private Karty karty;
    private String symbol;
    private String cislo;
    private String porovnanieSymbol;
    private String porovnanieCislo;
    private String[] casti;
    private int nahodneCislo;
    private boolean znova;
    private Random nahodne;
    private ArrayList<String> aktualneKarty;
    private ArrayList<String> spravneKarty;
    public Pocitac(Karty hracieKarty) {
        this.karty = hracieKarty;
        this.nahodne = new Random();
        this.aktualneKarty = new ArrayList<String>();
        this.spravneKarty = new ArrayList<String>();
    }
    
    public void dostanKarty() {
        int i;
        for (i = 1; i <= 5; i++) {
            this.nahodneCislo = nahodne.nextInt(this.karty.kolkoKariet());
            this.aktualneKarty.add(this.karty.dajKartu(this.nahodneCislo));
            this.karty.vyberKartu(this.nahodneCislo);
        }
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
            System.out.println("Pocitac moze dat tuto kartu: " + karta);
        }
    }
    
    public void kombinacieKariet() {
        for (String karta : this.spravneKarty) {
            this.casti = karta.split(" ");
            this.symbol = casti[0];
            this.cislo = casti[1];
            if (this.cislo.equals(_anObject_)) {
                
            }
        }
    }
    
    public void dajKartu() {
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
            System.out.println("Pocitac si musi tahat!");   
        }  
    }
}
