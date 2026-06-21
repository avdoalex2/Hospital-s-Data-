// Abstract klasi pou antiproswpeuei mia geniki exetasi - vasi gia oles tis eidikes exetaseis
public abstract class Exam {

    // Statikos metritis gia auto-increment ID se kathe nea exetasi
    private static int nextExam = 0;
    // Monadiko ID tis exetasis
    private int examId;
    // Onoma tis exetasis
    private String name;
    // Megisto plithos rantevou pou epitrepetai tin idia mera
    private int maxSlotsPerDay;
    // Vasiko kostos tis exetasis
    private double baseCost;
    // ID tou iatrou pou einai ypeuthinos gia tin exetasi
    private int doctorId;

    // Constructor gia nea exetasi - to ID dinetai aytomata
    public Exam(String name, int maxSlotsPerDay, double baseCost, int doctorId){
        this.examId = ++nextExam; // Ayxanei ton metriti kai anathetei to neo ID
        this.name = name;
        this.maxSlotsPerDay = maxSlotsPerDay;
        this.baseCost = baseCost;
        this.doctorId = doctorId;
    }

    // Constructor gia fortwsi exetasis apo yfistamena dedomena (p.x. apo text file)
    public Exam(int examId, String name, int maxSlotsPerDay, double baseCost, int doctorId){
        this.examId = examId;
        this.name = name;
        this.maxSlotsPerDay = maxSlotsPerDay;
        this.baseCost = baseCost;
        this.doctorId = doctorId;
        // Enimerwsi tou nextExam gia na min ksanadimiourgisei ID pou idi yparxei
        if (examId > nextExam) nextExam = examId;
    }

    // Epistrefei to monadiko ID tis exetasis
    public int getExamId(){
        return examId;
    }

    // Epistrefei to onoma tis exetasis
    public String getName(){
        return name;
    }

    // Epistrefei to megisto plithos rantevou tin idia mera
    public int getMaxSlotsPerDay(){
        return maxSlotsPerDay;
    }

    // Epistrefei to ID tou iatrou pou einai ypeuthinos
    public int getDoctorId(){
        return doctorId;
    }

    // Epistrefei to vasiko kostos tis exetasis
    public double getBaseCost(){
        return baseCost;
    }

    // Abstract methodos - kathe upoklasi ulopoiei to diko tis tropo ypologismou kostous
    // fastResults: an o asthenis thelei grigora apotelesmata (epireazei to teliko kostos)
    public abstract double getCost(boolean fastResults);

    // Allazei to onoma tis exetasis
    public void setName(String newName){
        name = newName;
    }

    // Allazei to megisto plithos rantevou tin idia mera
    public void setMaxSlotsPerDay(int slots){
        maxSlotsPerDay = slots;
    }

    // Allazei to vasiko kostos tis exetasis
    public void setBaseCost(double cost){
        baseCost = cost;
    }

    // Allazei ton iatro pou einai ypeuthinos gia tin exetasi
    public void setDoctorId(int newId){
        doctorId = newId;
    }
    
}