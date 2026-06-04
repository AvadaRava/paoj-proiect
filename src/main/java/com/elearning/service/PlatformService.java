package com.elearning.service;

import com.elearning.model.*;
import java.util.*;

public class PlatformService {
    // Colectiile platformei
    private List<Course> courses = new ArrayList<>();
    private Set<Student> students = new TreeSet<>(); 
    private List<Instructor> instructors = new ArrayList<>();
    private List<Enrollment> enrollments = new ArrayList<>();
    private List<QuizResult> quizResults = new ArrayList<>();
    
    // Serviciul de audit Singleton
    private AuditService auditService = AuditService.getInstance();

    // --- OPERATII DE BAZA (Etapa I) ---

    public void addStudent(Student student) {
        students.add(student);
        auditService.logAction("ADD_STUDENT");
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
        auditService.logAction("ADD_INSTRUCTOR");
    }

    public void createCourse(Course course) {
        courses.add(course);
        auditService.logAction("CREATE_COURSE");
    }

    public void enrollStudent(Student student, Course course) {
        enrollments.add(new Enrollment(enrollments.size() + 1, student, course));
        auditService.logAction("ENROLL_STUDENT");
    }


    // --- OPERATII PENTRU TESTE/QUIZURI ---

    public void submitQuizResult(Student student, Quiz quiz, double score) {
        quizResults.add(new QuizResult(student, quiz, score));
        auditService.logAction("SUBMIT_QUIZ");
    }

    // --- RAPOARTE SI STATISTICI ---

    public void showGradesForStudent(int studentId) {
        System.out.println("--- Notele studentului cu ID " + studentId + " ---");
        for (QuizResult result : quizResults) {
            if (result.getStudent().getId() == studentId) {
                System.out.println(result);
            }
        }
        auditService.logAction("VIEW_STUDENT_GRADES");
    }

    public double getStudentAverage(int studentId) {
        double sum = 0;
        int count = 0;
        for (QuizResult result : quizResults) {
            if (result.getStudent().getId() == studentId) {
                sum += result.getScore();
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }

    public double getQuizAverage(int quizId) {
        double sum = 0;
        int count = 0;
        for (QuizResult result : quizResults) {
            if (result.getQuiz().getId() == quizId) {
                sum += result.getScore();
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }

    public int getStudentsCountForInstructor(int instructorId) {
        Set<Integer> uniqueStudentIds = new HashSet<>(); 
        for (Enrollment e : enrollments) {
            if (e.getCourse().getInstructor().getId() == instructorId) {
                uniqueStudentIds.add(e.getStudent().getId());
            }
        }
        return uniqueStudentIds.size();
    }

    public void showPlatformDashboard() {
        System.out.println("\n============= DASHBOARD PLATFORMA =============");
        System.out.println("Total Studenti inscrisi pe platforma: " + students.size());
        System.out.println("Total Instructori inregistrati: " + instructors.size());
        System.out.println("Total Teste (Quiz-uri) completate: " + quizResults.size());
        
        double totalPlatformScore = 0;
        for (QuizResult res : quizResults) {
            totalPlatformScore += res.getScore();
        }
        double platformAvg = quizResults.isEmpty() ? 0 : totalPlatformScore / quizResults.size();
        System.out.printf("Media generala a platformei (toate testele): %.2f\n", platformAvg);
        System.out.println("===============================================");
        auditService.logAction("VIEW_DASHBOARD");
    }
}