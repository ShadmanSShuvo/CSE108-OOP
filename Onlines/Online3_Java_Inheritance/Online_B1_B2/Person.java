public abstract class Person {
    private String name;
    private int age;
    private String gender;
    private String contactInfo;

    
    public Person(String name, int age, String gender, String contactInfo) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactInfo = contactInfo;
    }

    

    public abstract void showInfo();

}
