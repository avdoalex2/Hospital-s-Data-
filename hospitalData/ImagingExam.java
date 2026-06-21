// Klasi pou antiproswpeuei mia exetasi apeikonisis (px. X-Ray, MRI, CT)
// Klironomei apo tin abstract klasi Exam
public class ImagingExam extends Exam {

    // Typos mixanimatos pou xrisimopoieitai gia tin exetasi (p.x. X-Ray, MRI, CT)
    private String machineType;
    // Pososto ayxisis kostous se periptwsi grigorwn apotelesmatwn (10%)
    private final double costIncrRate = 0.10;

    // Constructor gia nea exetasi apeikonisis - to ID dinetai aytomata
    public ImagingExam(String name, int maxSlotsPerDay, double baseCost, int doctorId, String machineType){
        super(name, maxSlotsPerDay, baseCost, doctorId);
        this.machineType = machineType;
    }
    
    // Constructor gia fortwsi exetasis apeikonisis apo yfistamena dedomena (p.x. apo text file)
    public ImagingExam(int examId, String name, int maxSlotsPerDay, double baseCost, int doctorId, String machineType){
        super(examId, name, maxSlotsPerDay, baseCost, doctorId);
        this.machineType = machineType;
    }

    // Ypologismos telikou kostous - an thelei grigora apotelesmata prosthetei to pososto ayxisis
    @Override
    public double getCost(boolean fastResults){
        if (fastResults){  
            return getBaseCost() + (getBaseCost() * costIncrRate); // Vasiko kostos + 10%
        }else{  
            return getBaseCost(); // Mono to vasiko kostos
        }
    }

    // Epistrefei ton typo tou mixanimatos pou xrisimopoieitai
    public String getMachineType(){
        return machineType;
    }

    // Allazei ton typo tou mixanimatos
    public void setMachineType(String newMachine){
        machineType = newMachine;
    }

    // Emfanisi twn stoixeiwn tis exetasis apeikonisis se morfi string
    @Override
    public String toString() {
    
    return "Exam ID: " + getExamId() + 
           " | Exam Name: " + getName() + 
           " | Category: " + "Imaging" + 
           " | Machine: " + getMachineType() + 
           " | Max Slots: " + getMaxSlotsPerDay() + 
           " | Cost: " + getBaseCost() +
           " | Doctor ID: " + getDoctorId() ;
    }
}