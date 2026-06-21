// Klasi pou antiproswpeuei enan astheni sto systima
public class Patient {
    
    // Statikos metritis gia auto-increment ID se kathe neo astheni
    private static int nextPatient = 0;
    // Monadiko ID tou astheni
    private int patientId;
    // Onoma tou astheni
    private String patientName;
    // Tilefono tou astheni
    private String patientPhone;
    // Email tou astheni
    private String email;

    // Constructor gia neo astheni - to ID dinetai aytomata
    public Patient(String patientName, String patientPhone, String email){
        this.patientId = ++nextPatient; // Ayxanei ton metriti kai anathetei to neo ID
        this.patientName = patientName;
        this.patientPhone = patientPhone;
        this.email = email;
    }

    // Constructor gia fortwsi astheni apo yfistamena dedomena (p.x. apo text file)
    public Patient(int patientId, String patientName, String patientPhone, String email){
        this.patientId = patientId;
        this.patientName = patientName;
        this.patientPhone = patientPhone;
        this.email = email;
        // Enimerwsi tou nextPatient gia na min ksanadimiourgisei ID pou idi yparxei
        if (patientId > nextPatient) nextPatient = patientId;
    }
    
    // Epistrefei to monadiko ID tou astheni
    public int getPatientId(){
        return patientId;
    }

    // Epistrefei to onoma tou astheni
    public String getPatientName(){
        return patientName;
    }

    // Epistrefei to tilefono tou astheni
    public String getPatientPhone(){
        return patientPhone;
    }

    // Epistrefei to email tou astheni
    public String getEmail(){
        return email;
    }

    // Emfanisi twn stoixeiwn tou astheni se morfi string
    @Override
    public String toString() {
    
    return "ID: " + getPatientId() + 
           " | Name: " + getPatientName() + 
           " | Phone: " + getPatientPhone() + 
           " | Email: " + email;
}

}