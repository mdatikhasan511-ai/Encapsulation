public class Desktop {
    private String brand;
    private String processor;
    private int ramSize;

    public Desktop(String brand, String processor, int ramSize) {
        this.brand = brand;
        this.processor = processor;
        this.ramSize = ramSize;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public int getRamSize() {
        return ramSize;
    }

    public void setRamSize(int ramSize) {
        if (ramSize >= 0) {
            this.ramSize = ramSize;
        } else {
            System.out.println("RAM size cannot be negative.");
        }
    }

    public void upgradeRam(int additionalRam) {
        if (additionalRam > 0) {
            ramSize += additionalRam;
        } else {
            System.out.println("Additional RAM must be positive.");
        }
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Processor: " + processor);
        System.out.println("RAM Size: " + ramSize + " GB");
    }

    public static void main(String[] args) {
        Desktop desktop = new Desktop("Dell", "Intel i5", 8);
        System.out.println("Initial Desktop Details:");
        desktop.displayDetails();

        desktop.upgradeRam(8);
        System.out.println("\nAfter Upgrading RAM:");
        desktop.displayDetails();

        desktop.setBrand("HP");
        desktop.setProcessor("Intel i7");
        desktop.setRamSize(16);
        System.out.println("\nUpdated Desktop Details:");
        desktop.displayDetails();
    }
}