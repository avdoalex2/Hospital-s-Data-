import java.io.*;
import java.util.*;

// Klasi pou diaxeirizetai ta dedomena tis efarmogis (doctors, patients, exams, appointments)
// Perilamvanei fortwsi/apothikeusi se text file kai dimiourgia dummy dedomenwn gia dokimes
public class DataManager {

    // Listes pou kratoun ola ta antikeimena kathe typou
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Exam> exams = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();

    // Epistrefei ti lista twn iatrwn
    public ArrayList<Doctor> getDoctors(){
        return doctors;
    }

    // Epistrefei ti lista twn asthenwn
    public ArrayList<Patient> getPatients(){
        return patients;
    }

    // Epistrefei ti lista twn exetasewn
    public ArrayList<Exam> getExams(){
        return exams;
    }

    // Epistrefei ti lista twn rantevou
    public ArrayList<Appointment> getAppointments(){
        return appointments;
    }

    // Diavazei dedomena apo text file kai ta fortwnei stis antistoixes listes
    void loadFile(String filePath) {

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;

            // Diavazei grammi-grammi to arxeio
            while ((line = reader.readLine()) != null) {

                // Spaei kathe grammi se tmimata me vasi to komma ws diaxwristiko
                String[] tokens = line.split(",");

                // Afairei kena apo ta akra kathe token
                for (int i = 0; i < tokens.length; i++) {
                    tokens[i] = tokens[i].trim();
                }

                // To prwto token orizei ton typo tou antikeimenou
                String type = tokens[0];

                // Dimiourgia Doctor apo ti grammi tou arxeiou
                if (type.equals("Doctor")) {

                    Doctor d = new Doctor(
							Integer.parseInt(tokens[1]),
                            tokens[2],
                            tokens[3],
                            tokens[4],
                            Integer.parseInt(tokens[5])
                    );

                    doctors.add(d);
                }

                // Dimiourgia Patient apo ti grammi tou arxeiou
                else if (type.equals("Patient")) {

                    Patient p = new Patient(
							Integer.parseInt(tokens[1]),
                            tokens[2],
                            tokens[3],
                            tokens[4]
                    );

                    patients.add(p);
                }

                // Dimiourgia ImagingExam apo ti grammi tou arxeiou
                else if (type.equals("Imaging Exam")) {

                    Exam e = new ImagingExam(
							Integer.parseInt(tokens[1]),
                            tokens[2],
                            Integer.parseInt(tokens[3]),
                            Double.parseDouble(tokens[4]),
                            Integer.parseInt(tokens[5]),
                            tokens[6]
                    );

                    exams.add(e);
                }

                // Dimiourgia SpecializedExam apo ti grammi tou arxeiou
                else if (type.equals("Specialized Exam")) {

                    Exam e = new SpecializedExam(
							Integer.parseInt(tokens[1]),
                            tokens[2],
                            Integer.parseInt(tokens[3]),
                            Double.parseDouble(tokens[4]),
                            Integer.parseInt(tokens[5]),
                            tokens[6]
                    );

                    exams.add(e);
                }

                // Dimiourgia MicrobiologicalExam apo ti grammi tou arxeiou
                else if (type.equals("Microbiological Exam")) {

                    Exam e = new MicrobiologicalExam(
							Integer.parseInt(tokens[1]),
                            tokens[2],
                            Integer.parseInt(tokens[3]),
                            Double.parseDouble(tokens[4]),
                            Integer.parseInt(tokens[5]),
                            tokens[6]
                    );

                    exams.add(e);
                }

                // Dimiourgia Appointment apo ti grammi tou arxeiou
                else if (type.equals("Appointment")) {

                    Appointment a = new Appointment(
							Integer.parseInt(tokens[1]),
                            Integer.parseInt(tokens[2]),
                            Integer.parseInt(tokens[3]),
                            Boolean.parseBoolean(tokens[4]),
                            tokens[5],
                            Boolean.parseBoolean(tokens[6])
                    );

                    appointments.add(a);
                }
            }

            reader.close();

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

    }


    // Grafei mia lista antikeimenwn se text file me katallilo format ana typo
    void storeFile(String filePath, ArrayList itemArray) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            // Epanalipsi se ola ta antikeimena tis listas
            for (Object item : itemArray) {

                // Eggrafi Doctor se grammi tou text file
                if (item instanceof Doctor) {
                    Doctor doctor = (Doctor) item;

                    writer.write("Doctor,"
                        + doctor.getDocId() + ","
                        + doctor.getDocName() + ","
                        + doctor.getDocPhone() + ","
                        + doctor.getSpecialty() + ","
                        + doctor.getYears());
                }

                // Eggrafi Patient se grammi tou text file
                else if (item instanceof Patient) {
                    Patient patient = (Patient) item;

                    writer.write("Patient,"
                        + patient.getPatientId() + ","
                        + patient.getPatientName() + ","
                        + patient.getPatientPhone() + ","
                        + patient.getEmail());
                }

                // Eggrafi Exam se grammi tou text file - elegxos gia ton akrivi typo prwta
                else if (item instanceof Exam) {

                    // Eggrafi SpecializedExam
                    if (item instanceof SpecializedExam){
                        SpecializedExam specExam = (SpecializedExam) item;

                        writer.write("Specialized Exam,"
                            + specExam.getExamId() + ","
                            + specExam.getName() + ","
                            + specExam.getMaxSlotsPerDay() + ","
                            + specExam.getBaseCost() + ","
                            + specExam.getDoctorId() + ","
                            + specExam.getSpecialty());
                    }

                    // Eggrafi ImagingExam
                    else if (item instanceof ImagingExam){
                        ImagingExam imExam = (ImagingExam) item;

                        writer.write("Imaging Exam,"
                            + imExam.getExamId() + ","
                            + imExam.getName() + ","
                            + imExam.getMaxSlotsPerDay() + ","
                            + imExam.getBaseCost() + ","
                            + imExam.getDoctorId() + ","
                            + imExam.getMachineType());
                    }

                    // Eggrafi MicrobiologicalExam
                    else if (item instanceof MicrobiologicalExam) {
                        MicrobiologicalExam microExam = (MicrobiologicalExam) item;

                        writer.write("Microbiological Exam,"
                            + microExam.getExamId() + ","
                            + microExam.getName() + ","
                            + microExam.getMaxSlotsPerDay() + ","
                            + microExam.getBaseCost() + ","
                            + microExam.getDoctorId() + ","
                            + microExam.getSampleType());
                    }

                }

                // Eggrafi Appointment se grammi tou text file
                else if (item instanceof Appointment) {
                    Appointment appointment = (Appointment) item;

                    writer.write("Appointment,"
                        + appointment.getAppointmentId() + ","
                        + appointment.getPatientId() + ","
                        + appointment.getExamId() + ","
                        + appointment.getIsFast() + ","
                        + appointment.getDate() + ","
                        + appointment.getDeleted());
                }

                // Allagi grammis meta apo kathe eggrafi
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }

    // Dimiourgia dummy iatrwn gia dokimes
    public void generateDummyDoctors() {
        System.out.println("Generating dummy doctors...");
        doctors.add(new Doctor(1, "D1", "111", "Cardiology", 10));
        doctors.add(new Doctor(2, "D2", "222", "Radiology", 8));
        doctors.add(new Doctor(3, "D3", "333", "Microbiology", 3));
        doctors.add(new Doctor(4, "D4", "444", "Neurology", 2));
    }

    // Dimiourgia dummy asthenwn gia dokimes
    public void generateDummyPatients() {
        System.out.println("Generating dummy patients...");
        patients.add(new Patient(1, "P1", "6901", "a@a.com"));
        patients.add(new Patient(2, "P2", "6902", "b@b.com"));
        patients.add(new Patient(3, "P3", "6903", "c@c.com"));
    }

    // Dimiourgia dummy exetasewn kai twn triwn typwn gia dokimes
    public void generateDummyExams() {
        System.out.println("Generating dummy exams...");
        // Imaging exams me diaforetika mixanimata apeikonisis
        exams.add(new ImagingExam(1, "XRAY", 10, 30.0, 2, "X-Ray"));
        exams.add(new ImagingExam(2, "Brain MRI", 5, 150.0, 2, "MRI"));
        exams.add(new ImagingExam(3, "Abdomen CT", 8, 100.0, 2, "CT"));

        // Microbiological exams me diaforetika deigmata
        exams.add(new MicrobiologicalExam(4, "PCR", 20, 20.0, 3, "Blood"));
        exams.add(new MicrobiologicalExam(5, "Urine Culture", 40, 15.0, 3, "Urine"));
        exams.add(new MicrobiologicalExam(6, "Covid PCR", 20, 40.0, 3, "Swab"));

        // Specialized exams apo diaforetikes eidikotites
        exams.add(new SpecializedExam(7, "Stress", 3, 80.0, 1, "Cardiology"));
        exams.add(new SpecializedExam(8, "Holter", 5, 50.0, 1, "Cardiology"));
        exams.add(new SpecializedExam(9, "EEG", 10, 20.0, 4, "Neurology"));
    }

    // Dimiourgia dummy rantevou gia dokimes
    public void generateDummyAppointments() {
        System.out.println("Generating dummy appointments...");
        appointments.add(new Appointment(1, 1, 1, true, "10:05:2026", false));
        appointments.add(new Appointment(2, 2, 2, false, "16:05:2026", false));
        appointments.add(new Appointment(3, 1, 2, false, "11:05:2026", false));
        appointments.add(new Appointment(4, 1, 3, true, "16:05:2026", false));
    }

}