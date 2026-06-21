// Klasi pou anaparista enan iatro sto systima
public class Doctor {
    
    // Statikos metritis gia auto-increment ID se kathe neo iatro
    private static int nextDoc = 0;
    // Monadiko ID tou iatrou
    private int doctorId;
    // Onoma tou iatrou
    private String doctorName;
    // Tilefono tou iatrou
    private String doctorPhone;
    // Eidikotita tou iatrou
    private String specialty;
    // Xronia empeirias tou iatrou
    private int years;
    
    // Constructor gia neo iatro - to ID dinetai aytomata
    public Doctor(String doctorName, String doctorPhone, String specialty, int years){
        this.doctorId = ++nextDoc; // Ayxanei ton metriti kai anathetei to neo ID
        this.doctorName = doctorName;
        this.doctorPhone = doctorPhone;
        this.specialty = specialty;
        this.years = years;
    }

    // Constructor gia fortwsi iatrou apo yfistamena dedomena (p.x. apo text file)
    public Doctor(int doctorId, String doctorName, String doctorPhone, String specialty, int years){
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.doctorPhone = doctorPhone;
        this.specialty = specialty;
        this.years = years;
        // Enimerwsi tou nextDoc gia na min ksanadimiourgisei ID pou idi yparxei
        if (doctorId > nextDoc) nextDoc = doctorId;
    }

    // Epistrefei to monadiko ID tou iatrou
    public int getDocId(){
        return doctorId;
    }

    // Epistrefei to onoma tou iatrou
    public String getDocName(){
        return doctorName;
    }

    // Epistrefei to tilefono tou iatrou
    public String getDocPhone(){
        return doctorPhone;
    }

    // Epistrefei tin eidikotita tou iatrou
    public String getSpecialty(){
        return specialty;
    }

    // Epistrefei ta xronia empeirias tou iatrou
    public int getYears(){
        return years;
    }

    // Emfanisi twn stoixeiwn tou iatrou se morfi string
    @Override
    public String toString() {
    
    return "ID: " + getDocId() + 
           " | Name: Dr. " + getDocName() + 
           " | Phone: " + getDocPhone() + 
           " | Specialty: " + specialty + 
           " | Experience: " + years + " years";
}

}