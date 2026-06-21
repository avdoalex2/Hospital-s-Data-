// Klasi pou antiproswpeuei mia mikrobiologiki exetasi (px. PCR, Urine Culture)
// Klironomei apo tin abstract klasi Exam
public class MicrobiologicalExam extends Exam {

    // Typos deigmatos pou xrisimopoieitai gia tin exetasi (p.x. Blood, Urine, Swab)
    private String sampleType;
    // Pososto ayxisis kostous se periptwsi grigorwn apotelesmatwn (20%)
    private final double costIncrRate = 0.20;

    // Constructor gia nea mikrobiologiki exetasi - to ID dinetai aytomata
    public MicrobiologicalExam(String name, int maxSlotsPerDay, double baseCost, int doctorId, String sampleType){
        super(name, maxSlotsPerDay, baseCost, doctorId);
        this.sampleType = sampleType;
    }
    
    // Constructor gia fortwsi mikrobiologikis exetasis apo yfistamena dedomena (p.x. apo text file)
    public MicrobiologicalExam(int examId, String name, int maxSlotsPerDay, double baseCost, int doctorId, String sampleType){
        super(examId, name, maxSlotsPerDay, baseCost, doctorId);
        this.sampleType = sampleType;
    }

    // Ypologismos telikou kostous - an thelei grigora apotelesmata prosthetei to pososto ayxisis
    @Override
    public double getCost(boolean fastResults){
        if (fastResults){  
            return getBaseCost() + (getBaseCost() * costIncrRate); // Vasiko kostos + 20%
        }else{  
            return getBaseCost(); // Mono to vasiko kostos
        }
    }

    // Epistrefei ton typo tou deigmatos pou xrisimopoieitai
    public String getSampleType(){
        return sampleType;
    }

    // Allazei ton typo tou deigmatos
    public void setSampleType(String newSample){
        sampleType = newSample;
    }

    // Emfanisi twn stoixeiwn tis mikrobiologikis exetasis se morfi string
    @Override
    public String toString() {
    
    return "Exam ID: " + getExamId() + 
           " | Exam Name: " + getName() + 
           " | Category: " + "Microbiological" + 
           " | Sample: " + getSampleType() + 
           " | Max Slots: " + getMaxSlotsPerDay() + 
           " | Cost: " + getBaseCost() +
           " | Doctor ID: " + getDoctorId() ;
    }
    
}