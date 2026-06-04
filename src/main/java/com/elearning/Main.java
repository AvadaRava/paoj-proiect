package com.elearning;

import com.elearning.model.*;
import com.elearning.repository.*;
import com.elearning.service.PlatformService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PlatformService platform = new PlatformService();
        StudentRepo studentRepo = new StudentRepo();
        
        boolean running = true;

        System.out.println("===========================================");
        System.out.println(" BINE AI VENIT IN PLATFORMA E-LEARNING");
        System.out.println("===========================================");

        while (running) {
            System.out.println("\n--- MENIU ---");
            System.out.println("1. Adauga un Student (Memorie + Baza de Date)");
            System.out.println("2. Afiseaza toti Studentii din Baza de Date");
            System.out.println("3. Actualizeaza numele unui Student (Baza de Date)");
            System.out.println("4. Sterge un Student (Baza de Date)");
            System.out.println("5. Afiseaza Dashboard (Statistici din Memorie)");
            System.out.println("0. Iesire");
            System.out.print("-> Alege o optiune: ");

            int optiune = scanner.nextInt();
            scanner.nextLine(); 

            switch (optiune) {
                case 1:
                    System.out.print("ID Student: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("Nume Student: ");
                    String nume = scanner.nextLine();
                    
                    System.out.print("Email Student: ");
                    String email = scanner.nextLine();

                    Student s = new Student(id, nume, email);
                    
                    platform.addStudent(s);
                    studentRepo.create(s);
                    
                    System.out.println("[SUCCES] Studentul a fost adaugat!");
                    break;

                case 2:
                    System.out.println("\n--- Studenti din Baza de Date SQLite ---");
                    for (Student dbStudent : studentRepo.readAll()) {
                        System.out.println(dbStudent);
                    }
                    break;

                case 3:
                    System.out.print("Introdu ID-ul studentului de modificat: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("Noul Nume: ");
                    String numeNou = scanner.nextLine();
                    
                    System.out.print("Noul Email: ");
                    String emailNou = scanner.nextLine();

                    Student studentActualizat = new Student(updateId, numeNou, emailNou);
                    studentRepo.update(studentActualizat); 
                    System.out.println("[SUCCES] Datele au fost actualizate!");
                    break;

                case 4:
                    System.out.print("Introdu ID-ul studentului pentru stergere: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    studentRepo.delete(deleteId);
                    System.out.println("[SUCCES] Student sters din baza de date!");
                    break;

                case 5:
                    platform.showPlatformDashboard();
                    break;

                case 0:
                    running = false;
                    System.out.println("\nIesire din program. Toate actiunile s-au salvat in audit.csv.");
                    break;

                default:
                    System.out.println("[EROARE] Optiune invalida!");
            }
        }
        
        scanner.close();
    }
}