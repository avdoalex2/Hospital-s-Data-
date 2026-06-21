import java.util.*;

// Klasi pou diaxeirizetai ola ta menou tis efarmogis kai tin epikoinwnia me ton xristi
public class MenuList {

    Scanner in = new Scanner(System.in);
    // Antistoixia sto DataManager gia prosvasi sta dedomena
    private DataManager data;

    // Constructor - lamvanei to DataManager gia na exei prosvasi sta dedomena
    public MenuList(DataManager data) {
        this.data = data;
    }

    // Elegxei an i hmerominia einai egkyri (format DD:MM:YYYY kai logikes times)
    protected Boolean dateChecker(String date) {
        String[] dateL;
        dateL = date.split(":");

        // Elegxos oti i hmerominia exei akrivws 3 tmimata
        if (dateL.length != 3) return false;

        // Elegxos oti imera <= 31, minas <= 12 kai xronos <= 2026
        return (Integer.parseInt(dateL[0]) <= 31 &&
                Integer.parseInt(dateL[1]) <= 12 &&
                Integer.parseInt(dateL[2]) <= 2026);
    }


    // Kyrio menou - emfanizei tis epiloges kai kateuthynei ston katallilo ypomenou
    public boolean mainMenu(){
        boolean exitProgram = false;
        int selection;

        while(!exitProgram){
            System.out.println("===Medical Diagnostic Centre Menu===");
            System.out.println("1. Doctors");
            System.out.println("2. Patients");
            System.out.println("3. Examinations");
            System.out.println("4. Appointments");
            System.out.println("5. Statistics");
            System.out.println("0. Exit");
            System.out.println("\nSelect: ");

            // Epanalipsi mexri o xristis dwsei egkyri epilogi (0-5)
            do {
                selection = Integer.parseInt(in.nextLine());
                if (selection > 5 || selection < 0){
                 System.out.println("Invalid selection. Please select again: ");
                }
            } while (selection > 5 || selection < 0);

            // Kateuthynsi ston antistoixo ypomenou me vasi tin epilogi
            switch (selection) {
                case 1:
                    doctorMenu();
                    break;
                case 2:
                    patientMenu();
                    break;
                case 3:
                    examMenu();
                    break;
                case 4:
                    appointmentMenu();
                    break;
                case 5:
                    statisticsMenu();
                    break;
                case 0:
                    exitProgram = true;
            }
        }
        return exitProgram;
    }

    // Ypomenou diaxeirisis iatrwn - prosthiki, emfanisi olwn, emfanisi sygkekrimenou
    public void doctorMenu() {
        while (true) {
            int selection;
            System.out.println("\n1. Insert doctor");
            System.out.println("2. View all doctors");
            System.out.println("3. View specific doctor");
            System.out.println("4. View doctor's appointments");
            System.out.println("0. Return to Main menu");
            System.out.println("\nSelect: ");

            // Epanalipsi mexri o xristis dwsei egkyri epilogi (0-4)
            do {
                selection = Integer.parseInt(in.nextLine());
                if (selection > 4 || selection < 0){
                System.out.println("Invalid selection. Please select again: ");
                }
            } while (selection > 4 || selection < 0);

            switch (selection) {
                case 1:
                    // Eisagwgi stoixeiwn neou iatrou apo ton xristi
                    System.out.println("\n--Inserting doctor--");

                    System.out.println("Name: ");
                    String name = in.nextLine();

                    System.out.println("Phone: ");
                    String phone = in.nextLine();

                    System.out.println("Years of experience: ");
                    int years = Integer.parseInt(in.nextLine());

                    System.out.println("Select specialty:");
                    System.out.println("1. Cardiology");
                    System.out.println("2. Radiology");
                    System.out.println("3. Microbiology");
                    System.out.println("4. Neurology");
                    System.out.println("\nSelect: ");

                    int specSelection = Integer.parseInt(in.nextLine());
                    while (specSelection > 4 || specSelection < 1){
                        System.out.println("Invalid selection. Please select again: ");
                        specSelection = Integer.parseInt(in.nextLine());
                    }
                    

                    // Metafora tis arithmitikis epilogis se string eidikotitas
                    String specialty = "";
                    switch (specSelection) {
                        case 1:
                            specialty = "Cardiology";
                            break;
                        case 2:
                            specialty = "Radiology";
                            break;
                        case 3:
                            specialty = "Microbiology";
                            break;
                        case 4:
                            specialty = "Neurology";
                            break;
                        default:
                            specialty = "Unknown";
                            break;
                    }
                    // Prosthiki neou iatrou sti lista
                    data.getDoctors().add(new Doctor(name, phone, specialty, years));
                    break;

                case 2:
                    // Emfanisi olwn twn iatrwn
                    System.out.println("\n---Doctors List---");
                    if (data.getDoctors().isEmpty()) {
                        System.out.println("List is empty.");
                    }
                    for (Doctor d : data.getDoctors()) {
                        System.out.println(d);
                    }
                    break;

                case 3:
                    // Emfanisi exetasewn sygkekrimenou iatrou me vasi to ID
                    System.out.println("\n---Doctors List---");
                    if (data.getDoctors().isEmpty()) {
                        System.out.println("List is empty.");
                    }else{
                        for (Doctor d : data.getDoctors()) {
                            System.out.println(d);
                        }

                        System.out.println("Select doctor based on their ID number: ");
                        selection = Integer.parseInt(in.nextLine());

                        // Emfanisi mono twn exetasewn pou anikoun ston epilegmeno iatro
                        System.out.println("Selected doctor's exams: ");
                        for (Exam e : data.getExams()) {
                            if (e.getDoctorId() == selection) {
                                System.out.println(e);
                            }
                        }
                    }
                    break;

                case 4:
                    // Emfanisi rantevou sygkekrimenou iatrou (mono ta mi diagrammena)
                    System.out.println("\n---Doctors List---");
                    if (data.getDoctors().isEmpty()) {
                        System.out.println("List is empty.");
                    }else{
                        for (Doctor d : data.getDoctors()) {
                            System.out.println(d);
                        }
                        System.out.println("Select doctor based on their ID number: ");
                        selection = Integer.parseInt(in.nextLine());

                        // Elegxos an to rantevou antistoixei se exetasi tou iatrou kai den einai diagrammeno
                        for (Appointment a : data.getAppointments()) {
                            for (Exam e : data.getExams()) {
                                if (e.getDoctorId() == selection && e.getExamId() == a.getExamId() && !a.getDeleted()) {
                                    System.out.println(a);
                                }
                            }
                        }
                    }
                    break;
                case 0:
                    return;
            }
        }
    }

    // Ypomenou diaxeirisis asthenwn - prosthiki, emfanisi olwn, emfanisi sygkekrimenou
    public void patientMenu() {
            while (true) {
            int selection;
            System.out.println("\n1. Admit patient");
            System.out.println("2. View all patients");
            System.out.println("3. View specific patient");
            System.out.println("0. Return to Main menu");
            System.out.println("\nSelect: ");

            // Epanalipsi mexri o xristis dwsei egkyri epilogi (0-3)
            do {
                selection = Integer.parseInt(in.nextLine());
                if (selection > 3 || selection < 0){
                System.out.println("Invalid selection. Please select again: ");
                }
            } while (selection > 3 || selection < 0);

            switch (selection) {
                case 1:
                    // Eisagwgi stoixeiwn neou astheni apo ton xristi
                    System.out.println("Name: ");
                    String name = in.nextLine();

                    System.out.println("Phone: ");
                    String phone = in.nextLine();

                    System.out.println("Email: ");
                    String email = in.nextLine();

                    // Prosthiki neou astheni sti lista
                    data.getPatients().add(new Patient(name, phone, email));
                    break;

                case 2:
                    // Emfanisi olwn twn asthenwn
                    System.out.println("\n---Patients List---");
                    if (data.getPatients().isEmpty()) {
                        System.out.println("List is empty.");
                    }
                    for (Patient p : data.getPatients()) {
                        System.out.println(p);
                    }
                    break;

                case 3:
                    // Emfanisi rantevou sygkekrimenou astheni me vasi to ID (mono ta mi diagrammena)
                    System.out.println("\n---Patients List---");
                    if (data.getPatients().isEmpty()) {
                        System.out.println("List is empty.");
                    }else{
                        for (Patient p : data.getPatients()) {
                            System.out.println(p);
                        }

                        System.out.println("Select patient based on their ID number: ");
                        selection = Integer.parseInt(in.nextLine());

                        // Emfanisi mono twn rantevou tou epilegmenou astheni pou den einai diagrammena
                        for (Appointment a : data.getAppointments()) {
                            if (a.getPatientId() == selection && !a.getDeleted()) {
                                System.out.println(a);
                            }
                        }
                    }
                    break;
                case 0:
                    return;
            }
        }
    }

    // Ypomenou diaxeirisis exetasewn - prosthiki, emfanisi olwn, emfanisi sygkekrimenis
    public void examMenu() {
        while (true){
            int selection;
            System.out.println("\n1. Insert Exam");
            System.out.println("2. View all exams ");
            System.out.println("3. View specific exam ");
            System.out.println("0. Return to Main menu");

            // Epanalipsi mexri o xristis dwsei egkyri epilogi (0-3)
            do {
                selection = Integer.parseInt(in.nextLine());
                if (selection > 3 || selection < 0){
                System.out.println("Invalid selection. Please select again: ");
                }
            } while (selection > 3 || selection < 0);

            switch (selection) {
                case 1:
                    // Eisagwgi stoixeiwn neas exetasis apo ton xristi
                    System.out.println("Enter Max Slots per Day: ");
                    int slots = Integer.parseInt(in.nextLine());

                    System.out.println("Enter base cost:");
                    double cost = Double.parseDouble(in.nextLine());

                    // Emfanisi iatrwn gia epilogi
                    for (Doctor d : data.getDoctors()) {
                        System.out.println(d);
                    }

                    boolean validDoctor = false;
                    int docId = -1;

                    while (!validDoctor) {
                        System.out.println("Enter doctor's ID: ");
                        docId = Integer.parseInt(in.nextLine());

                        // Psaxnoume an yparxei o giatros sth lista
                        for (Doctor d : data.getDoctors()) {
                            if (d.getDocId() == docId) {
                                validDoctor = true;
                                break;
                            }
                        }

                        if (!validDoctor) {
                            System.out.println("Error: Doctor ID not found! Please enter a valid ID from the list above.");
                        }
                    }

                    System.out.println("Enter Exam name: ");
                    String name = in.nextLine();

                    System.out.println("Select Exam category: ");
                    System.out.println("1. Imaging Exam");
                    System.out.println("2. Microbiological Exam");
                    System.out.println("3. Specialized Exam");

                    // Epanalipsi mexri o xristis dwsei egkyri epilogi katigorias (1-3)
                    do {
                        selection = Integer.parseInt(in.nextLine());
                        if (selection > 3 || selection < 0){
                            System.out.println("Invalid selection. Please select again: ");
                        }
                    } while (selection > 3 || selection < 0);

                    String type;
                    switch (selection) {
                        case 1:
                            // Epilogi typou mixanimatos gia ImagingExam
                            System.out.println("Select machine type: ");
                            System.out.println("1. MRI");
                            System.out.println("2. CT");
                            System.out.println("3. X-RAY");
                            selection = Integer.parseInt(in.nextLine());
                            switch (selection) {
                                case 1:
                                    type = "MRI";
                                    break;
                                case 2:
                                    type = "CT";
                                    break;
                                case 3:
                                    type = "X-RAY";
                                    break;
                                default:
                                    type = "Unknown";
                            }
                            // Prosthiki neas ImagingExam sti lista
                            data.getExams().add(new ImagingExam(name, slots, cost, docId, type));
                            break;

                        case 2:
                            // Epilogi typou deigmatos gia MicrobiologicalExam
                            System.out.println("Enter sample type: ");
                            System.out.println("1. Blood");
                            System.out.println("2. Urine");
                            System.out.println("3. Swab");
                            selection = Integer.parseInt(in.nextLine());
                            switch (selection) {
                                case 1:
                                    type = "Blood";
                                    break;
                                case 2:
                                    type = "Urine";
                                    break;
                                case 3:
                                    type = "Swab";
                                    break;
                                default:
                                    type = "Unknown";
                            }
                            // Prosthiki neas MicrobiologicalExam sti lista
                            data.getExams().add(new MicrobiologicalExam(name, slots, cost, docId, type));
                            break;

                        case 3:
                            // Epilogi eidikotitas gia SpecializedExam
                            System.out.println("Enter Specialty: ");
                            System.out.println("1. Cardiology");
                            System.out.println("2. Neurology");
                            System.out.println("3. Pulmonology");
                            selection = Integer.parseInt(in.nextLine());
                            switch (selection) {
                                case 1:
                                    type = "Cardiology";
                                    break;
                                case 2:
                                    type = "Neurology";
                                    break;
                                case 3:
                                    type = "Pulmonology";
                                    break;
                                default:
                                    type = "Unknown";
                            }
                            // Prosthiki neas SpecializedExam sti lista
                            data.getExams().add(new SpecializedExam(name, slots, cost, docId, type));
                            break;
                    }
                    break;

                case 2:
                    // Emfanisi olwn twn exetasewn alfavitiika me vasi to onoma
                    System.out.println("\n---Exams List---");
                    if (data.getExams().isEmpty()) {
                        System.out.println("List is empty.");
                    }else{
                        data.getExams().stream().sorted(Comparator.comparing(Exam::getName, String.CASE_INSENSITIVE_ORDER))
                            .forEach(System.out::println);
                    }
                    break;

                case 3:
                    // Emfanisi rantevou sygkekrimenis exetasis me vasi to ID (mono ta mi diagrammena)
                    System.out.println("\n---Exams List---");
                    if (data.getExams().isEmpty()) {
                        System.out.println("List is empty.");
                    }else{
                        // Emfanisi exetasewn alfavitiika gia epilogi
                        data.getExams().stream().sorted(Comparator.comparing(Exam::getName, String.CASE_INSENSITIVE_ORDER))
                            .forEach(System.out::println);

                        System.out.println("Enter exam ID: ");
                        int exId = Integer.parseInt(in.nextLine());

                        // Emfanisi mono twn rantevou tis epilegmenis exetasis pou den einai diagrammena
                        for (Appointment a : data.getAppointments()) {
                            if (a.getExamId() == exId && !a.getDeleted()) {
                                System.out.println(a);
                            }
                        }
                    }
                    break;
                case 0:
                    return;
            }
        }
    }

    // Ypomenou diaxeirisis rantevou - prosthiki, emfanisi, diagrafi, emfanisi ana imerominia
    public void appointmentMenu() {
            while (true){
            int selection;
            System.out.println("\n1. Insert Appointment");
            System.out.println("2. View all appointments ");
            System.out.println("3. View patient's appointment");
            System.out.println("4. Delete an appointment");
            System.out.println("5. Show appointments of specific date");
            System.out.println("0. Return to Main menu");

            // Epanalipsi mexri o xristis dwsei egkyri epilogi (0-5)
            do {
                selection = Integer.parseInt(in.nextLine());
                if (selection > 5 || selection < 0){
                    System.out.println("Invalid selection. Please select again: ");
                }
            } while (selection > 5 || selection < 0);

            String date;
            int patId;

            switch (selection) {

                case 1:
                    // Emfanisi asthenwn kai eisagwgi ID astheni
                    data.getPatients().forEach(System.out::println);
                    
                    boolean validPatient = false;
                    patId = -1;

                    while (!validPatient) {
                        System.out.println("Enter patient's ID:");
                        patId = Integer.parseInt(in.nextLine());
    
                        // Psaxnoume an yparxei o asthenis sthn lista
                        for (Patient p : data.getPatients()) {
                            if (p.getPatientId() == patId) {
                                validPatient = true; // Vrethike
                                break;
                            }
                        }
    
                        if (!validPatient) {
                            System.out.println("Error: Patient ID not found! Please enter a valid ID from the list.");
                        }
                    }

                    // Emfanisi exetasewn kai eisagwgi ID exetasis
                    data.getExams().forEach(System.out::println);

                    boolean validExam = false;
                    int exId = -1;
                    Exam selectedExam = null; // Xreiazomaste gia ton elegxo hmeromhnias parakatw

                    while (!validExam) {
                        System.out.println("Enter exam ID:");
                        exId = Integer.parseInt(in.nextLine());
                        
                        // Psaxnoume an yparxei h eksetasi sti lista
                        for (Exam ex : data.getExams()) {
                            if (ex.getExamId() == exId) {
                                validExam = true;
                                selectedExam = ex; // Tin kratame kateutheian edo
                                break;
                            }
                        }
                        
                        if (!validExam) {
                            System.out.println("Error: Exam ID not found! Please enter a valid ID from the list.");
                        }
                    }

                    // Eisagwgi kai elegxos egkyrotitas imerominias
                    System.out.println("Enter desired appointment date(DD:MM:YYYY): ");
                    date = in.nextLine();
                    while (!dateChecker(date)) {
                        System.out.println("Please enter date in the appropriate format.");
                        System.out.println("Enter desired appointment date(DD:MM:YYYY): ");
                        date = in.nextLine();
                    }


                    if (selectedExam != null) {
                        // Metraei posa rantevou yparxoun idi gia tin exetasi ti sygkekrimeni mera
                        int slotsUsed = 0;
                        for (Appointment a : data.getAppointments()) {
                            if (a.getExamId() == exId && a.getDate().equals(date) && !a.getDeleted()) {
                                slotsUsed++;
                            }
                        }
                        // An den yparxoun diathesimes theseis, zitaei nea imerominia
                        while (slotsUsed >= selectedExam.getMaxSlotsPerDay()) {
                            System.out.println("No available slots for this exam on specified date.");
                            System.out.println("Enter a new date (DD:MM:YYYY): ");
                            date = in.nextLine();
                            while (!dateChecker(date)) {
                                System.out.println("Please enter date in the appropriate format.");
                                System.out.println("Enter desired appointment date(DD:MM:YYYY): ");
                                date = in.nextLine();
                            }
                            // Epanaypologismos thesewn gia ti nea imerominia
                            slotsUsed = 0;
                            for (Appointment a : data.getAppointments()) {
                                if (a.getExamId() == exId && a.getDate().equals(date)) {
                                    slotsUsed++;
                                }
                            }
                        }
                    }

                    // Epilogi an o asthenis thelei grigora apotelesmata
                    System.out.println("Do you want fast results? (1: Yes / 2: No)");
                    int fastChoice = Integer.parseInt(in.nextLine());
                    boolean isFast = (fastChoice == 1);

                    // Prosthiki neou rantevou sti lista
                    data.getAppointments().add(new Appointment(patId, exId, isFast, date, false));
                    System.out.println("Appointment added successfully.");
                    break;

                case 2:
                    // Emfanisi olwn twn rantevou (kai diagrammenwn)
                    for (Appointment a : data.getAppointments()) {
                        System.out.println(a);
                    }
                    break;

                case 3:
                    // Emfanisi rantevou sygkekrimenou astheni me vasi to ID
                    data.getPatients().forEach(System.out::println);
                    System.out.println("Select patient's ID: ");
                    patId = Integer.parseInt(in.nextLine());

                    for (Appointment a : data.getAppointments()) {
                        if (a.getPatientId() == patId) {
                            System.out.println(a);
                        }
                    }
                    break;

                case 4:
                    // Soft delete rantevou - to simeiwnei ws diagrammeno xwris na to afairei apo ti lista
                    data.getAppointments().forEach(System.out::println);
                    System.out.println("Enter the ID of the appointment you wish to delete: ");
                    int aId = Integer.parseInt(in.nextLine());

                    for (Appointment a : data.getAppointments()) {
                        if (a.getAppointmentId() == aId) {
                            // Zitaei epivevaiwsi prin diagrapsei
                            System.out.println("Are you sure you want to delete this appointment? (1: Yes / 2: No)");
                            int confirm = Integer.parseInt(in.nextLine());
                            if (confirm == 1) {
                                a.setDeleted(true);
                                System.out.println("The appointment was deteleted successfully.");
                            } else {
                                System.out.println("Deletion cancelled.");
                            }
                            break;
                        }
                    }
                    break;

                case 5:
                    // Emfanisi olwn twn rantevou sygkekrimenis imerominias me stoixeia astheni kai exetasis
                    System.out.println("Enter date (DD:MM:YYYY): ");
                    date = in.nextLine();
                    while (!dateChecker(date)) {
                        System.out.println("Please enter date in the appropriate format. (DD:MM:YYYY)");
                        date = in.nextLine();
                    }

                    for (Appointment a : data.getAppointments()) {
                        if (a.getDate().equals(date)) {
                            System.out.println(a);
                            // Anazitisi kai emfanisi onomatos astheni kai exetasis gia kathe rantevou
                            for (Patient p : data.getPatients()) {
                                if (p.getPatientId() == a.getPatientId()) {
                                    System.out.println("Patient name: " + p.getPatientName());
                                    for (Exam ex : data.getExams()) {
                                        if (ex.getExamId() == a.getExamId()) {
                                            System.out.println("Exam name: " + ex.getName());
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 0:
                    return;
            }
        }
    }

    // Ypomenou statistikwn - esoda ana astheni, ana exetasi, ana katigoria
    public void statisticsMenu() {
        while (true){
            int selection;
            System.out.println("\n1. Total revenue per patient");
            System.out.println("2. Total revenue per exam");
            System.out.println("3. Total revenue per exam category");
            System.out.println("0. Return to Main menu");

            // Epanalipsi mexri o xristis dwsei egkyri epilogi (0-3)
            do {
                selection = Integer.parseInt(in.nextLine());
                if (selection > 3 || selection < 0){
                    System.out.println("Invalid selection. Please select again: ");
                }
            } while (selection > 3 || selection < 0);

            switch (selection) {

                case 1:
                    // Ypologismos kai emfanisi esodwn ana astheni kai synolika
                    double counter = 0;
                    double patientCounter;

                    for (Patient p : data.getPatients()) {
                        patientCounter = 0;
                        System.out.println("\n" + p);
                        System.out.println("The appointments for this patient are: ");
                        for (Appointment a : data.getAppointments()) {
                            if (a.getPatientId() == p.getPatientId()) {
                                System.out.println("    " + a);
                                // Prosthiki kostous mono gia ta mi diagrammena rantevou
                                for (Exam ex : data.getExams()) {
                                    if (ex.getExamId() == a.getExamId() && !a.getDeleted()) {
                                        patientCounter += ex.getCost(a.getIsFast());
                                    }
                                }
                            }
                        }
                        System.out.println("    Total revenue from patient: " + patientCounter);
                        counter += patientCounter;
                    }
                    System.out.println("    \n!! Total revenue from all patients :  " + counter + " !!");
                    break;

                case 2:
                    // Ypologismos kai emfanisi esodwn ana exetasi kai synolika
                    double totalCounter = 0;
                    double examCounter;

                    for (Exam ex : data.getExams()) {
                        examCounter = 0;
                        System.out.println("/n" + ex);
                        for (Appointment a : data.getAppointments()) {
                            // Prosthiki kostous mono gia ta mi diagrammena rantevou tis exetasis
                            if (ex.getExamId() == a.getExamId() && !a.getDeleted()) {
                                System.out.println("    " + a);
                                examCounter += ex.getCost(a.getIsFast());
                            }
                        }
                        System.out.println("    Total revenue from the exam: " + examCounter);
                        totalCounter += examCounter;
                    }
                    System.out.println("    \n!! Total revenue from all exams :  " + totalCounter + " !!");
                    break;

                case 3:
                    // Ypologismos kai emfanisi esodwn ana katigoria exetasis kai synolika
                    String[] categories = {"Imaging Exam", "Microbiological Exam", "Specialized Exam"};
                    double grandTotal = 0;
                    double categoryCounter;

                    for (String category : categories) {
                        categoryCounter = 0;
                        System.out.println("\nCategory: " + category);
                        for (Exam ex : data.getExams()) {
                            
                            boolean matchesCategory = 
                                (category.equals("Imaging Exam") && ex instanceof ImagingExam) ||
                                (category.equals("Microbiological Exam") && ex instanceof MicrobiologicalExam) ||
                                (category.equals("Specialized Exam") && ex instanceof SpecializedExam);

                            if (matchesCategory) {
                                for (Appointment a : data.getAppointments()) {
                                    if (ex.getExamId() == a.getExamId() && !a.getDeleted()) {
                                        System.out.println("    " + a);
                                        categoryCounter += ex.getCost(a.getIsFast());
                                    }
                                }
                            }
                        }
                        System.out.println("    Total revenue from the category: " + categoryCounter);
                        grandTotal += categoryCounter;
                    }
                    System.out.println("    \n!! Total revenue from all categories :  " + grandTotal + " !!");
                    break;
                case 0:
                    return;
            }
        }
    }
}