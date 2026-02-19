
/**
 * Write a description of class Hra here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Hra {
    private Karty karty;
    private Hrac hrac;
    private Pocitac pocitac;
    
    public Hra(Karty aktualneKarty, Hrac aktualnyHrac, Pocitac aktualnyPocitac) {
        this.karty = aktualneKarty;
        this.hrac = aktualnyHrac;
        this.pocitac = aktualnyPocitac;
    }
    
    public void zacniHrat() {
        this.hrac.dostanKarty();
        this.pocitac.dostanKarty();
        this.hrac.zobrazRuku();
        this.karty.nastredNahodnuKartu();
        this.karty.nastredVypisKartu();
        this.hrac.vypisMoznosti();
    }
    
    public void tahajKartu() {
        this.hrac.tahajKartu();
    }
    
    public void dajKartu(String menoKarty) {
        this.hrac.dajKartu(menoKarty);
    }
    
}
