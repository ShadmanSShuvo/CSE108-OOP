
public class LabTest extends MedicalProcedure {
    String labName;

    public LabTest(String procedureId, String procedureName, String scheduledTime, Doctor performedBy, String labName) {
        super(procedureId, procedureName, scheduledTime, performedBy);
        this.labName = labName;
    }

    
}
