public class Doctor extends Person implements Prescribable {
    private int doctorID;
    private String[] lOS;
    private int lOSCnt = 0;


    public Doctor(String name, int age, String gender, String contactInfo, int doctorID) {
        super(name, age, gender, contactInfo);
        this.doctorID = doctorID;
    }

    public boolean isCertifiedFor(String procedureName){
        for(String str : lOS)
            if(str.equals(procedureName))
                return true;
        return false;
    }
    public void addSpecialization(String s){
        lOS[lOSCnt++] = s;
    }
    //@Override
    public void prescribe(Patient p, Medication m){
        if(!p.hasAllergy(m.getName()))
            System.out.println("doctor prescribes");
            //System.out.println("Doctor " + this.getName() + " prescribes " + m.getName() + " to " + p.getName());
        
    }

    // public void prescribe(Patient, Medication);
    // public void prescribe( ptent, med){
    //     System.out.println("Doctor " + this.getName() + " prescribes " + med.getName() + " to " + ptent.getName());
    // }

}
