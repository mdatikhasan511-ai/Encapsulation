public class Person {
    
    private String name;
    private int age;
    private String country;

    
    public Person(String name, int age, String country) {
        this.name = name;
        this.age = age;
        this.country = country;
    }

    
    public String getName() {
        return name;
    }

   
    public void setName(String name) {
        this.name = name;
    }

    
    public int getAge() {
        return age;
    }

   
    public void setAge(int age) {
        if (age > 0) {  // basic validation
            this.age = age;
        } else {
            System.out.println("Age must be positive.");
        }
    }

    
    public String getCountry() {
        return country;
    }

    
    public void setCountry(String country) {
        this.country = country;
    }

    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Country: " + country);
    }

    
    public static void main(String[] args) {
        
        Person person1 = new Person("Alice", 25, "USA");

        System.out.println("Initial details:");
        person1.displayInfo();

        
        person1.setName("Bob");
        person1.setAge(30);
        person1.setCountry("Canada");

        
        System.out.println("\nUpdated details:");
        person1.displayInfo();
    }
}