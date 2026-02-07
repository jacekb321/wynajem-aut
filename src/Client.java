public class Client {
    private String name;
    private String surname;
    private String drivingLicense;

    public Client(String name, String surname, String drivingLicense){
        this.name = name;
        this.surname = surname;
        this.drivingLicense = drivingLicense;
    }

    public String toString(){
        return name + surname + drivingLicense;
    }
}
