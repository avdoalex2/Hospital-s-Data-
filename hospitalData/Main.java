/*
Mouratidis Marios   3250138   p3250138@aueb.gr
Avdo Alex           3250001   p3250001@aueb.gr
*/


import java.io.*;
import java.util.*;


class Main {

    public static void main(String[] args) {
        
        // Arxikopoiisi scanner gia eisagogi apo ton xristi, DataManager kai MenuList
        Scanner in = new Scanner(System.in);
        DataManager dm = new DataManager();
        MenuList menu = new MenuList(dm);

        // Orizontai ta paths kai ta File antikeimena gia kathe text file
        String docPath = "doctors.txt";
        File docFile = new File(docPath);

        String patPath = "patients.txt";
        File patFile = new File(patPath);

        String examPath = "exams.txt";
        File examFile = new File(examPath);

        String appointmentPath = "appointments.txt";
        File appointmentFile = new File(appointmentPath);

        System.out.println("Initializing...");

        // An den yparxei to arxeio iatrwn, dimiourgeitai kai gemizei me dummy dedomena
        if (!docFile.exists()) {
            System.out.println("Doctors file does not exist. Creating file..");
            try{
                if (docFile.createNewFile()){
                    dm.generateDummyDoctors();
                    dm.storeFile(docPath, dm.getDoctors());
                }
            }catch (IOException e){
                System.out.println("An error occured.");
            }
        // An yparxei to arxeio iatrwn, fortwnontai ta dedomena apo auto
        }else if (docFile.exists()) {

            System.out.println("\nLoading doctors data...");
            dm.loadFile(docPath);

        }

        // An den yparxei to arxeio asthenwn, dimiourgeitai kai gemizei me dummy dedomena
        if (!patFile.exists()) {
            System.out.println("Patients file does not exist. Creating file..");
            try{
                if (patFile.createNewFile()){
                    dm.generateDummyPatients();
                    dm.storeFile(patPath, dm.getPatients());
                }
            }catch (IOException e){
                System.out.println("An error occured.");
            }
        // An yparxei to arxeio asthenwn, fortwnontai ta dedomena apo auto
        }else if (patFile.exists()) {

            System.out.println("\nLoading patients data...");
            dm.loadFile(patPath);

        }

        // An den yparxei to arxeio exetasewn, dimiourgeitai kai gemizei me dummy dedomena
        if (!examFile.exists()) {
            System.out.println("Exams file does not exist. Creating file..");
            try{
                if (examFile.createNewFile()){
                    dm.generateDummyExams();
                    dm.storeFile(examPath, dm.getExams());
                }
            }catch (IOException e){
                System.out.println("An error occured.");
            }
        // An yparxei to arxeio exetasewn, fortwnontai ta dedomena apo auto
        }else if (examFile.exists()) {

            System.out.println("\nLoading exams data...");
            dm.loadFile(examPath);

        }

        // An den yparxei to arxeio rantevou, dimiourgeitai kai gemizei me dummy dedomena
        if (!appointmentFile.exists()) {
            System.out.println("Appointments file does not exist. Creating file..");
            try{
                if (appointmentFile.createNewFile()){
                    dm.generateDummyAppointments();
                    dm.storeFile(appointmentPath, dm.getAppointments());
                }
            }catch (IOException e){
                System.out.println("An error occured.");
            }
        // An yparxei to arxeio rantevou, fortwnontai ta dedomena apo auto
        }else if (appointmentFile.exists()) {

            System.out.println("\nLoading appointments...");
            dm.loadFile(appointmentPath);

        }

        // Ektelesi tou main menu - an o xristis epilexei exit, apothikeuontai ola ta dedomena
        if (menu.mainMenu()) {
            dm.storeFile(docPath, dm.getDoctors());
            dm.storeFile(patPath, dm.getPatients());
            dm.storeFile(examPath, dm.getExams());
            dm.storeFile(appointmentPath, dm.getAppointments());
            System.out.println("Saved successfully");
            System.out.println("Exiting...");
        }

    }
    
}