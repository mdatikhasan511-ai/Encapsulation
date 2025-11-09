public class Smartphone {
    private String brand;
    private String model;
    private int storageCapacity;

    public Smartphone(String brand, String model, int storageCapacity) {
        this.brand = brand;
        this.model = model;
        this.storageCapacity = storageCapacity;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    public void setStorageCapacity(int storageCapacity) {
        if (storageCapacity >= 0) {
            this.storageCapacity = storageCapacity;
        } else {
            System.out.println("Storage capacity cannot be negative.");
        }
    }

    public void increaseStorage(int additionalStorage) {
        if (additionalStorage > 0) {
            storageCapacity += additionalStorage;
        } else {
            System.out.println("Additional storage must be positive.");
        }
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Storage Capacity: " + storageCapacity + " GB");
    }

    public static void main(String[] args) {
        Smartphone phone = new Smartphone("Apple", "iPhone 14", 128);
        System.out.println("Initial Smartphone Details:");
        phone.displayDetails();

        phone.increaseStorage(64);
        System.out.println("\nAfter Increasing Storage:");
        phone.displayDetails();

        phone.setBrand("Samsung");
        phone.setModel("Galaxy S23");
        phone.setStorageCapacity(256);
        System.out.println("\nUpdated Smartphone Details:");
        phone.displayDetails();
    }
}