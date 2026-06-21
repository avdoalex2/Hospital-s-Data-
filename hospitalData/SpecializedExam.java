// Klasi pou antiproswpeuei mia eidikevmeni exetasi (px. Stress, Holter, EEG)
// Klironomei apo tin abstract klasi Exam
public class SpecializedExam extends Exam {

    // Eidikotita pou antistoixei stin exetasi (px. Cardiology, Neurology)
    private String specialty;
    // Pososto ayxisis kostous se periptwsi grigorwn apotelesmatwn (30%)
    private final double costIncrRate = 0.30;

    // Constructor gia nea eidikevmeni exetasi - to ID dinetai aytomata
    public SpecializedExam(String name, int maxSlotsPerDay, double baseCost, int doctorId, String specialty){
        super(name, maxSlotsPerDay, baseCost, doctorId);
        this.specialty = specialty;
    }
    
    // Constructor gia fortwsi eidikevmenis exetasis apo yfistamena dedomena (p.x. apo text file)
    public SpecializedExam(int examId, String name, int maxSlotsPerDay, double baseCost, int doctorId, String specialty){
        super(examId, name, maxSlotsPerDay, baseCost, doctorId);
        this.specialty = specialty;
    }

    // Ypologismos telikou kostous - an thelei grigora apotelesmata prosthetei to pososto ayxisis
    @Override
    public double getCost(boolean fastResults){
        if (fastResults){  
            return getBaseCost() + (getBaseCost() * costIncrRate); // Vasiko kostos + 30%
        }else{  
            return getBaseCost(); // Mono to vasiko kostos
        }
    }

    // Epistrefei tin eidikotita tis exetasis
    public String getSpecialty(){
        return specialty;
    }

    // Allazei tin eidikotita tis exetasis
    public void setSpecialty(String newSpecialty){
        specialty = newSpecialty;
    }

    // Emfanisi twn stoixeiwn tis eidikevmenis exetasis se morfi string
    @Override
    public String toString() {
    
    return "Exam ID: " + getExamId() + 
           " | Exam Name: " + getName() + 
           " | Category: " + "Specialized" + 
           " | Specialty: " + getSpecialty() + 
           " | Max Slots: " + getMaxSlotsPerDay() + 
           " | Cost: " + getBaseCost() +
           " | Doctor ID: " + getDoctorId() ;
    }
    
}