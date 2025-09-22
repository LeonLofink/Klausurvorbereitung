public class Zoo {
    private Tier[] tiere;
    private int anzahlTiere;
    private Loewe loewe;
    private Affe affe;
    private Papagei papagei;
    public Zoo(int maximaleAnzahl){
        tiere = new Tier[maximaleAnzahl];
        anzahlTiere = 0;
    }
    public boolean tierHinzufuegen(Tier tier){
        if(anzahlTiere < tiere.length){
            tiere[anzahlTiere] = tier;
            anzahlTiere++;
            return true;
        }else {
            return false;
        }
    }
    public void starteTagesablauf(){
        for(int i = 0; i < anzahlTiere; i++){
            Tier tier = tiere[i];
            tier.macheGeraeusch();
        }
    }
    public void starteFuetterung(Pfleger pfleger){
        for(int i = 0; i < anzahlTiere; i++){
            Tier tier = tiere[i];
            if(tier instanceof Loewe){
                pfleger.fuettern(loewe);
            }
            if(tier instanceof Affe){
                pfleger.fuettern(affe);
            }
            if(tier instanceof Papagei){
                pfleger.fuettern(papagei);
            }
        }
    }
}
