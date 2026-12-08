package id.ac.stis.mahasiswa.service;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import id.ac.stis.mahasiswa.repository.MahasiswaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MahasiswaService {

    private final MahasiswaRepository repository;

    public MahasiswaService(MahasiswaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Mahasiswa> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Mahasiswa findByNim(String nim) {
        return repository.findById(nim)
                .orElseThrow(() ->
                        new MahasiswaNotFoundException("Mahasiswa tidak ditemukan: " + nim));
    }

    public Mahasiswa save(Mahasiswa mahasiswa) {
        return repository.save(mahasiswa);
    }

    public void deleteByNim(String nim) {
        Mahasiswa mahasiswa = findByNim(nim);
        repository.delete(mahasiswa);
    }

    @Transactional(readOnly = true)
    public List<Mahasiswa> search(String keyword) {
        return repository.findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(
                keyword, keyword
        );
    }

    // BARU: total seluruh mahasiswa
    @Transactional(readOnly = true)
    public long count() {
        return repository.count();
    }

    // BARU: jumlah jurusan
    @Transactional(readOnly = true)
    public long countJurusan() {
        return repository.countDistinctJurusan();
    }
}
