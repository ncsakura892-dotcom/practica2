public abstract class Texchnigue {

    private String name;
    private String brand;
    private double version;

    public Texchnigue() {
    }

    public Texchnigue(String name, String brand, double version) {
        this.name = name;
        this.brand = brand;
        this.version = version;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getVersion() {
        return version;
    }

    public void setVersion(double version) {
        this.version = version;
    }




    public String turnoOnOff (String onOff) {

        return "";
    }


    @Override
    public String toString() {
        return "Texchnigue{" +
                "name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", version=" + version +
                '}';
    }


    public abstract String toString(String onOff);
}
