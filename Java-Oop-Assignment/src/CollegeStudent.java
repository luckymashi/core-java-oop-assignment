public class CollegeStudent extends Student {
    String collegeName;

    void displayCollegeStudent() {
        displayStudent(); // Parent method
        System.out.println("College Name: " + collegeName);
    }
}