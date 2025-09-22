//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo(10);
        Pfleger pfleger = new Pfleger();
        Loewe loewe1 = new Loewe();
        Affe affe1 = new Affe();
        Papagei papagei1 = new Papagei();
        zoo.tierHinzufuegen(papagei1);
        zoo.tierHinzufuegen(loewe1);
        zoo.tierHinzufuegen(affe1);
        zoo.starteTagesablauf();
        System.out.println("--- Fütterungszeit ---");
        zoo.starteFuetterung(pfleger);
    }
}