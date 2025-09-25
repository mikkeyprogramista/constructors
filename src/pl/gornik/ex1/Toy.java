package pl.gornik.ex1;

public class Toy {
    private String name;
    private String manufacture;
    private int requiredAge;
    private boolean isElectric;
    private int numberOfElements;

    public Toy(
            String name,
            String manufacture,
            int requiredAge,
            boolean isElectric,
            int numberOfElements) {
        this(name, manufacture, isElectric);
        this.requiredAge = requiredAge;
        this.numberOfElements = numberOfElements;
    }

    public Toy(
            String name,
            String manufacture,
            boolean isElectric) {
        this.name = name;
        this.manufacture = manufacture;
        this.isElectric = isElectric;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacture() {
        return manufacture;
    }

    public void setManufacture(String manufacture) {
        this.manufacture = manufacture;
    }

    public int getRequiredAge() {
        return requiredAge;
    }

    public void setRequiredAge(int requiredAge) {
        this.requiredAge = requiredAge;
    }

    public boolean isElectric() {
        return isElectric;
    }

    public void setElectric(boolean electric) {
        isElectric = electric;
    }

    public int getNumberOfElements() {
        return numberOfElements;
    }

    public void setNumberOfElements(int numberOfElements) {
        this.numberOfElements = numberOfElements;
    }

    @Override
    public String toString() {
        return "Toy{" +
                "name='" + name + '\'' +
                ", manufacture='" + manufacture + '\'' +
                ", requiredAge=" + requiredAge +
                ", isElectric=" + isElectric +
                ", numberOfElements=" + numberOfElements +
                '}';
    }
}
