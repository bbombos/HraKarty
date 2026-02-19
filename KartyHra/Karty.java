import java.util.ArrayList;
import java.util.Random;
/**
 * Write a description of class Karty here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Karty {
    private String[] znaky;
    private String[] cisla;
    private String[] specialne;
    private String[] casti;
    private ArrayList<String> balikKariet;
    private Random nahodne;
    private String stredKarta;
    private String symbol;
    private String cislo;
    public Karty() {
        this.znaky = new String[]{"Zalud","Zelen","Srdce","Gula"};
        this.cisla = new String[]{"X","IX","VIII","VII"};
        this.specialne = new String[]{"Dolnik","Hornik","Kral","Eso"};
        this.balikKariet = new ArrayList<String>();
        this.nahodne = new Random();
    }
    
    public void vytvorKrabicku() {
        this.balikKariet.clear();
        for (String znak : znaky) {
            for (String cislo : cisla) {
                this.balikKariet.add(znak + " " + cislo);
            }
            for (String special : specialne) {
                this.balikKariet.add(znak + " " + special);
            }
        }
    }
    
    public void vypisKrabicku() {
        for (String karta : balikKariet) {
            System.out.println(karta);
        }
        System.out.println(this.balikKariet.size());
    }
    
    public int kolkoKariet() {
        return this.balikKariet.size();
    }
    
    public String dajKartu(int cislo) {
        return this.balikKariet.get(cislo);
    }
    
    public void vyberKartu(int cislo) {
        this.balikKariet.remove(cislo);
    }
    
    public String getSymbolStred() {
        this.casti = this.stredKarta.split(" ");
        this.symbol = casti[0];
        return this.symbol;
    }
    
    public String getCisloStred() {
        this.casti = this.stredKarta.split(" ");
        this.cislo = casti[1];
        return this.cislo;
    }
    
    public void nastredNahodnuKartu() {
        this.stredKarta = this.balikKariet.get(this.nahodne.nextInt(kolkoKariet()));
    }
    
    public void nastredNastavKartu(String nazovKarty) {
        this.stredKarta = nazovKarty;
    }
    
    public void nastredVypisKartu() {
        System.out.println("V strede je karta: " + this.stredKarta);
    }
}
