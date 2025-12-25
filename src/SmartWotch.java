import java.util.Scanner;

public class SmartWotch extends Texchnigue {

    private String pyls;

    public SmartWotch() {
    }

    public SmartWotch(String name, String brand, double version, String pyls) {
        super(name, brand, version);
        this.pyls = pyls;
    }

    public String getPyls() {
        return pyls;
    }

    public void setPyls(String pyls) {
        this.pyls = pyls;
    }

    @Override
    public String toString() {
        return "SmartWotch{" +
                "pyls='" + pyls + '\'' +
                super.toString();
    }

    @Override
    public String toString(String onOff) {
        String passwort = "SWART12345";
        if (onOff.equals("on")) {
            System.out.println("jandy");
            System.out.println("PASSWORT KIRGIZ:");
            String consolPasbort = new Scanner(System.in).nextLine();
            if (consolPasbort.equals(passwort)) {
                return "1-PUIS\n" +
                        "2-IGRA\n" +
                        "3-SHAC\n";
            } else {
                return "PASSWORT tyyr BOLDY";
            }
        } else if (onOff.equals("off")) {
            return " SmartWotch oshty";
        }
        return "";

    }

}

