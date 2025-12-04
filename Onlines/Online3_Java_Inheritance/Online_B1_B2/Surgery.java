
public class Surgery extends MedicalProcedure {
    boolean isCertifiedFor;

    public Surgery(String procedureId, String procedureName, String scheduledTime, Doctor performedBy,
            boolean isCertifiedFor) {
        super(procedureId, procedureName, scheduledTime, performedBy);
        this.isCertifiedFor = isCertifiedFor;
    }

    
    
}
