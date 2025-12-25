import java.util.Scanner;

public class Phone extends Texchnigue {

    public String twoGIS;

    public Phone() {
    }

    public Phone(String name, String brand, double version, String twoGIS) {
        super(name, brand, version);
        this.twoGIS = twoGIS;
    }

    public String getTwoGIS() {
        return twoGIS;
    }

    public void setTwoGIS(String twoGIS) {
        this.twoGIS = twoGIS;
    }


    @Override
    public String turnoOnOff(String onOff) {
        String passwort = "em12345";
        if (onOff.equals("on")) {
            System.out.println("jandy");
            System.out.println("Passwort jaz");
            String consolPasbort = new Scanner(System.in).nextLine();
            if (consolPasbort.equals(passwort)) {
                return "kal\n" +
                        "zameti\n" +
                        "Mbabk\n";
            } else {
                return "pas tyyr emes";
            }
        } else if (onOff.equals("off")) {
            return "telefonn oshty";
        }
        return "";
    }

    @Override
    public String toString() {
        return "Phone{" +
                "twoGIS='" + twoGIS + '\'' +
                '}' + super.toString();
    }

    @Override
    public String toString(String onOff) {
        return "";
    }


}