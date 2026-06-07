package sistemforumdiskusi_19.controller;

import sistemforumdiskusi_19.gui.LoginFrame;
import sistemforumdiskusi_19.gui.MainFrame;
import sistemforumdiskusi_19.model.User;

// SOLID - Single Responsibility Principle (SRP): Kelas ini hanya bertanggung jawab untuk mengatur navigasi antar frame (halaman) UI aplikasi.
// Urusan login, data, atau logika forum diserahkan ke kelas lain — ControllerMain hanya fokus pada perpindahan tampilan.
public class ControllerMain {

    // OOP Pilar - Encapsulation: Menyimpan referensi ke ForumController secara private agar hanya diakses internal kelas ini.
    private ForumController forumController;

    // OOP Pilar - Encapsulation (Constructor Injection): Menerima ForumController sebagai dependensi eksternal saat objek dibuat.
    // Ini memungkinkan ControllerMain tetap fleksibel dan mudah diuji secara terpisah.
    public ControllerMain(ForumController forumController) {
        this.forumController = forumController;
    }

    // OOP Pilar - Encapsulation (Behavioral Method): Membuka LoginFrame sebagai titik masuk awal UI aplikasi.
    // Menyembunyikan detail konstruksi frame dari kelas pemanggil.
    public void openLoginFrame() {
        LoginFrame loginFrame = new LoginFrame(forumController);
        loginFrame.setVisible(true);
    }

    // OOP Pilar - Encapsulation (Behavioral Method): Membuka MainFrame hanya jika sudah ada user yang login.
    // Logika validasi tersimpan di dalam method ini, tidak diekspos ke luar.
    public void openMainFrame() {
        User currentUser = forumController.getCurrentUser();
        if (currentUser == null) {
            throw new IllegalStateException("Tidak dapat membuka MainFrame: user belum login.");
        }
        MainFrame mainFrame = new MainFrame(forumController);
        mainFrame.setVisible(true);
    }

    // OOP Pilar - Encapsulation (Behavioral Method): Mendelegasikan proses kembali ke login melalui method internal openLoginFrame().
    // Kelas luar tidak perlu tahu detail implementasi perpindahan frame.
    public void backToLogin() {
        openLoginFrame();
    }
}
