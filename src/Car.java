public class Car {
    private String brand;
    private String model;
    private int manufactureYear;
    private int priceForDay;
    private boolean isAvailable;

    private Client client;

    public Car (String brand, String model, int manufactureYear,
                int priceForDay, boolean isAvailable){
        this.brand=brand;
        this.model=model;
        this.manufactureYear=manufactureYear;
        this.priceForDay=priceForDay;
        this.isAvailable=isAvailable;
    }

    public void setBrand(String brand){
        this.brand=brand;
    }

    public String getBrand(){
        return brand;
    }

    public void setModel(String model){
        this.model = model;
    }

    public String getModel(){
        return model;
    }

    public void setManufactureYear(int manufactureYear){
        this.manufactureYear = manufactureYear;
    }

    public int getManufactureYear(){
        return manufactureYear;
    }

    public void setPriceForDay(int priceForDay){
        this.priceForDay = priceForDay;
    }

    public int getPriceForDay(){
        return priceForDay;
    }

    public void IsAvailable(boolean isAvailable){
        this.isAvailable = isAvailable;
    }

    public boolean IsAvailable(){
        return isAvailable;
    }

    public String toString(){
        return brand + model +manufactureYear+priceForDay+isAvailable;
    }

    public void rent(Client client){
        if (this.isAvailable == true){
            System.out.println("U can rent this car");
            this.isAvailable = false;
            this.client = client;

        }else{
            System.out.println("already rent");
        }
    }

    public void returnTheCar(){
        this.isAvailable = true;
        this.client = null;
    }

}
