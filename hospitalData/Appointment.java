// Klasi pou anaparista ena rantevou se sistima diaxeirisis iatrikwn exetasewn
public class Appointment {

    // Statikos metritis gia auto-increment ID se kathe neo rantevou
    private static int nextAppointment = 0;
    // Monadiko ID tou rantevou
    private int appointmentId;
    // ID tou astheni pou exei to rantevou
    private int patientId;
    // ID tis exetasis pou antistoixei sto rantevou
    private int examId;
    // An o asthenis thelei grigora apotelesmata (ektakti exetasi)
    private boolean fastResults;
    // Hmerominia tou rantevou
    private String date;
    // Flag gia soft delete - an to rantevou exei diagrafei logika
    private boolean isDeleted;

    // Constructor gia neo rantevou - to ID dinetai aytomata
    public Appointment(int patientId, int examId, boolean fastResults, String date, boolean isDeleted){
        this.appointmentId = ++nextAppointment; // Ayxanei ton metriti kai anathetei to neo ID
        this.patientId = patientId;
        this.examId = examId;
        this.fastResults = fastResults;
        this.date = date;
        this.isDeleted = isDeleted;
    }
    
    // Constructor gia fortwsi rantevou apo yfistamena dedomena (p.x. apo arxeio/vasi)
    public Appointment(int appointmentId, int patientId, int examId, boolean fastResults, String date, boolean isDeleted){
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.examId = examId;
        this.fastResults = fastResults;
        this.date = date;
        this.isDeleted = isDeleted;
        // Enimerwsi tou nextAppointment gia na min ksanadimiourgisei ID pou idi yparxei
        if (appointmentId > nextAppointment) nextAppointment = appointmentId;
    }

    // Epistrefei to monadiko ID tou rantevou
    public int getAppointmentId(){
        return appointmentId;
    }
    
    // Epistrefei to ID tou astheni
    public int getPatientId(){
        return patientId;
    }

    // Epistrefei to ID tis exetasis
    public int getExamId(){
        return examId;
    }

    // Epistrefei an einai ektakti exetasi (grigora apotelesmata)
    public boolean getIsFast(){
        return fastResults;
    }

    // Epistrefei tin imerominia tou rantevou
    public String getDate(){
        return date;
    }

    // Thetei to rantevou ws diagrammeno i oxi (soft delete)
    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    // Epistrefei an to rantevou exei diagrafei logika
    public boolean getDeleted(){
        return isDeleted;
    }

    // Emfanisi twn stoixeiwn tou rantevou se morfi string
    @Override
    public String toString() {
    
    return "Appointment ID: " + getAppointmentId() + 
           " | Patient ID: " + getPatientId() + 
           " | Exam ID: " + getExamId() + 
           " | Emergency Exam: " + fastResults + 
           " | Date: " + getDate() +
           " | Deleted: " + getDeleted();
    }

}