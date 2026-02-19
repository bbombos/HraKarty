import java.util.ArrayList;
import java.util.Random;
/**
 * Write a description of class Kombinacie here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Kombinacie {
    private ArrayList<String> kombinacie;
    private ArrayList<String> spravneKombinacie;
    private ArrayList<String> cisla;
    private String symbol;
    private String cislo;
    private String[] casti;
    private String[] castiPrvejKarty;
    private String cisloPrvejKarty;
    private String jednaKarta;
    public Kombinacie() {
        this.kombinacie = new ArrayList<String>();
        this.spravneKombinacie = new ArrayList<String>();
        this.cisla = new ArrayList<String>();
        this.kombinacie.add("Srdce X");
        this.kombinacie.add("Gula Hornik");
        this.kombinacie.add("Zalud VII");
        this.kombinacie.add("Srdce VII");
        this.kombinacie.add("Gula VIII");
        this.kombinacie.add("Gula Dolnik");
        this.jednaKarta = this.kombinacie.get(0);
        this.kombinacie.remove(0);
        this.castiPrvejKarty = jednaKarta.split(" ");
        this.cisloPrvejKarty = this.castiPrvejKarty[1];
    }
    
    public void urobCisla() {
        for (String karta : this.kombinacie) {
            this.casti = karta.split(" ");
            this.cislo = casti[1];
            this.cisla.add(this.cislo);
        }
    }
    
    public void zistiKombinacie() {
        int index = 0;
        this.urobCisla();
        for (String cislo : this.cisla) {
            System.out.println("Pozeram cislo: " + cislo);
            if(this.cisloPrvejKarty.equals(cislo)) {
                System.out.println("Pozeram kartu: " + this.kombinacie.get(index) + " s tymto cislom: " + (this.kombinacie.get(index) + " " + this.cisloPrvejKarty));
                this.spravneKombinacie.add(this.kombinacie.get(index));
            }
            this.cisloPrvejKarty = cislo;
            index += 1;
        }
        for (String spravne : this.spravneKombinacie) {
            System.out.println("Toto ma kombinaciu: " + spravne);
        }
        }
    }
