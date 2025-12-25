import java.util.Scanner;

public class Laptop  extends Texchnigue{
    public String Wort;

    public Laptop() {

    }

    public Laptop(String wort) {
        Wort = wort;
    }

    public Laptop(String name, String brand, double version, String wort) {
        super(name, brand, version);
        Wort = wort;
    }

    public String getWort() {
        return Wort;
    }

    public void setWort(String wort) {
        Wort = wort;
    }

    @Override
    public String toString(String onOff) {
        String passwort = "Joodar12345";
        if (onOff.equals("on")) {
            System.out.println("ISHTEP BASHTADY");
            System.out.println("PAROL KIRGIZ");
            String consolPasbort = new Scanner(System.in).nextLine();
            if (consolPasbort.equals(passwort)) {
                return "1-Wort\n"+
                        "2-PowerPoint\n"+
                        "3-EXSEL\n";
            } else {
                return "PASSWORT tyyra emes kaira jaz";
            }
        } else if (onOff.equals("off")) {
            return "LEPTOP OSHTY";
        }
        return "";
    }
}
