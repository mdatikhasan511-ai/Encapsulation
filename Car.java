public class Car {
    private String company_name;
    private String model_name;
    private int year;
    private double mileage;

    public Car(String company_name, String model_name, int year, double mileage) {
        this.company_name = company_name;
        this.model_name = model_name;
        this.year = year;
        this.mileage = mileage;
    }

    public String getCompanyName() {
        return company_name;
    }

    public void setCompanyName(String company_name) {
        this.company_name = company_name;
    }

    public String getModelName() {
        return model_name;
    }

    public void setModelName(String model_name) {
        this.model_name = model_name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 1885) {
            this.year = year;
        } else {
            System.out.println("Year must be valid (after 1885).");
        }
    }

    public double getMileage() {
        return mileage;
    }

    public void displayDetails() {
        System.out.println("Company Name: " + company_name);
        System.out.println("Model Name: " + model_name);
        System.out.println("Year: " + year);
        System.out.println("Mileage: " + mileage + " km/l");
    }

    public static void main(String[] args) {
        Car car = new Car("Toyota", "Camry", 2022, 18.5);
        System.out.println("Initial Car Details:");
        car.displayDetails();

        car.setCompanyName("Honda");
        car.setModelName("Civic");
        car.setYear(2023);

        System.out.println("\nUpdated Car Details:");
        car.displayDetails();

        car.setYear(1800);
    }
}