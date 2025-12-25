import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        boolean izTyry = true;
        while (izTyry) {
            System.out.println("""
                    1-Phon
                    2-Laptop
                    3-SmartWotch
                    4-EXIT""");
            int choice = new Scanner(System.in).nextInt();
            switch (choice) {
                case 1:
                    System.out.println("On OFF");
                    String onOff = new Scanner(System.in).nextLine();
                    Phone phone = new Phone("Iphone", "APPLE", 13, "wloc");
                    System.out.println(phone.turnoOnOff(onOff));
                    break;
                case 2:
                    System.out.println("On OFF");
                    String onOffL = new Scanner(System.in).nextLine();
                    Laptop laptop = new Laptop("ASER", "WINDOYS", 11, "RISYNOC");
                    System.out.println(laptop.toString(onOffL));
                    break;
                case 3:
                    System.out.println("On OFF");
                    String onOffS = new Scanner(System.in).nextLine();
                    SmartWotch smartWotch = new SmartWotch("SmartWotch", "APPLE", 11, "JACSHY");
                    System.out.println(smartWotch.toString(onOffS));
                    break;
                case 4: izTyry = false;


            }


        }





    }
}