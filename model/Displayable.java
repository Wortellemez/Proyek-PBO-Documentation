package sistemforumdiskusi_19.model;

// SOLID - Interface Segregation Principle (ISP): Interface ini sangat spesifik hanya memiliki satu fungsi getDisplayText.
// Kelas lain yang hanya perlu menampilkan teks tidak dipaksa mengimplementasikan method yang tidak mereka butuhkan.
// OOP Pilar - Abstraction: Digunakan untuk menyembunyikan detail implementasi dari bagaimana teks ditampilkan.
// Abstraksi ini mendefinisikan kontrak bahwa objek yang mengimplementasikannya harus bisa direpresentasikan sebagai teks.
public interface Displayable {
    // OOP Pilar - Abstraction: Deklarasi method tanpa body sebagai kontrak/blueprint perilaku yang wajib diimplementasikan.
    String getDisplayText();
}
