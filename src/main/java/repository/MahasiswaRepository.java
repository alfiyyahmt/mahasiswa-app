package id.ac.stis.mahasiswa.repository;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MahasiswaRepository
        extends JpaRepository<Mahasiswa, String> {

    List<Mahasiswa> findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(
            String nim, String nama
    );

    // BARU: menghitung jumlah jurusan yang berbeda
    @Query("SELECT COUNT(DISTINCT m.jurusan) FROM Mahasiswa m")
    long countDistinctJurusan();
}
