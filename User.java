package TrainBookingSystem;

public class User {
    private String userID;
    private String name;
    private int age;
    private String gender;
    public User(String userID, String name, int age, String gender) {
        this.userID = userID;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    // Getters
    public String getUserID() {
        return userID;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public void printUserDetails() {
        System.out.println("User ID: " + userID);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
}
