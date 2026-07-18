package main.java.com.hexchool.projectmanagement;
import java.util.Scanner;
import main.java.com.hexchool.projectmanagement.models.Project;
import main.java.com.hexchool.projectmanagement.repositories.ProjectRepository;
import main.java.com.hexchool.projectmanagement.services.ProjectService;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int menu = 0; // Simulasi input menu dari user

        System.out.println("Selamat datang di Project Management App!");
        System.out.println("Pilih menu:");
        System.out.println("1. Input Project");
        System.out.println("2. Input Task");
        System.out.println("3. Lihat Task");
        System.out.println("4. Exit");
        System.out.println("Masukkan pilihan menu (1-4): ");
        menu = Integer.parseInt(scanner.nextLine()); // Simulasi input menu dari user
        

        while (menu != 4) {
            switch (menu) {
                case 1:
                    // Logic untuk input project
                    System.out.println("Tambah Data Project");
                    System.out.println("Nama Project: ");
                    String projectName = scanner.nextLine();
                    System.out.println("ID: ");
                    Integer projectId = Integer.parseInt(scanner.nextLine());

                    // Buat objek Project
                    Project project = new Project(projectId, projectName);


                    // Panggil service untuk menyimpan project
                    ProjectService projectService = new ProjectService(new ProjectRepository());
                    projectService.create(project);
                    System.out.println("Project berhasil ditambahkan!");
                    break;
                case 2:
                    // Logic untuk input task
                    System.out.println("Input Task dipilih.");
                    break;
                case 3:
                    // Logic untuk lihat task
                    System.out.println("Lihat Task dipilih.");
                    break;
                case 4:
                    System.out.println("Keluar dari aplikasi.");
                    break;
                default:
                    System.out.println("Menu tidak valid. Silakan pilih menu yang tersedia.");
            }
        }
    }
}
