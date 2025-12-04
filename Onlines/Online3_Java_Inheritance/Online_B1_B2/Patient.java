
public class Patient extends Person {
    private String patientId;
    private String[] allergies;
    private int allrgCnt = 0;
    private Medication[] medications;
    private int mdctnCnt = 0;
    private MedicalProcedure[] medicalProcedures;
    private int mdclpcdrCnt = 0;
   
    public Patient(String name, int age, String gender, String contactInfo, String patientId) {
        super(name, age, gender, contactInfo);
        this.patientId = patientId;
    }


    public void addMedicalProcedure(MedicalProcedure mdclpcdr){
        medicalProcedures[mdclpcdrCnt++] = mdclpcdr;
    }

    public  void addAllergy(String s) {
        allergies[allrgCnt++] = s;
    }

    public boolean hasAllergy(String str){
        for(String s:allergies){
            if(s.equals(str))
                return true;
        }
        return false;
    }
}
