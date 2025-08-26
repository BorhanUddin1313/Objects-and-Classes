public class Car {
    private String brand;
    private String model;
    private int year;
    private double price;




    /// Constructors
    @Override
    public String toString(){
        return "Brand: " +brand + "\nModel: "+ model + "\nYear: "+ year  + "\nPrice: "+ price  ;
    }

   Car(String brand, String model, int year, String Color, double price){
        setBrand(brand);
        setModel(model);
        setYear(year);
        setPrice(price);
    }



/// Getters
    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }

    public int getYear(){
        return year;
    }

    public double getPrice(){
        return price;
    }

/// Setters
    public void setBrand(String brand){
        this.brand=brand;
    }

    public void setModel(String model){
        this.model=model;
    }

    public void setYear(int year){
        this.year=year;
    }

    public void setPrice(double price){
        validatePrice(price);
        this.price=price;

    }

    private void validatePrice(double price){
        if(price<0.0){
            throw new IllegalArgumentException("Invalid");
        }



    }













    Car(){

    }



//    static void start(){
//         System.out.println("car moving");
//         inGear();
//    }
//    static void inGear(){
//        System.out.println("Is on first gear");
//    }
//    static void drive(){
//    }
//    static void brake(){
//    }

}
