public class Medication{
    private String name;
    private String [] allergies;
    private int cnt = 0;
    public Medication(String name) {
        this.name = name;
    }

    public void addAllergen(String str){
        allergies[cnt++] = str;
    }

    public String getName() {
        return name;
    }

    
}