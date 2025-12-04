
public abstract class MedicalProcedure {
    private String procedureId;
    private String procedureName;
    private String scheduledTime;
    private Doctor performedBy;

    

    public MedicalProcedure(String procedureId, String procedureName, String scheduledTime, Doctor performedBy) {
        this.procedureId = procedureId;
        this.procedureName = procedureName;
        this.scheduledTime = scheduledTime;
        this.performedBy = performedBy;
    }



    public abstract boolean validate();

}
