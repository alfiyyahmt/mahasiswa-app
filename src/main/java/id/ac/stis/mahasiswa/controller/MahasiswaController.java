package id.ac.stis.mahasiswa.controller;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import id.ac.stis.mahasiswa.service.MahasiswaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/mahasiswa")
public class MahasiswaController {

    private final MahasiswaService service;

    public MahasiswaController(MahasiswaService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       Model model) {
        model.addAttribute("mahasiswaList",
                (keyword == null || keyword.isBlank())
                        ? service.findAll() : service.search(keyword));
        model.addAttribute("keyword", keyword == null ? "" : keyword);

        // BARU: data untuk kartu statistik
        model.addAttribute("totalMahasiswa", service.count());
        model.addAttribute("totalJurusan", service.countJurusan());
        return "mahasiswa/list";
    }

    @GetMapping("/baru")
    public String createForm(Model model) {
        model.addAttribute("mahasiswa", new Mahasiswa());
        model.addAttribute("formTitle", "Tambah Mahasiswa");
        return "mahasiswa/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("mahasiswa") Mahasiswa mahasiswa,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Form Mahasiswa");
            return "mahasiswa/form";
        }
        service.save(mahasiswa);
        redirect.addFlashAttribute("success", "Data mahasiswa berhasil disimpan.");
        return "redirect:/mahasiswa";
    }

    @GetMapping("/{nim}")
    public String detail(@PathVariable String nim, Model model) {
        model.addAttribute("mahasiswa", service.findByNim(nim));
        return "mahasiswa/detail";
    }

    @GetMapping("/{nim}/edit")
    public String editForm(@PathVariable String nim, Model model) {
        model.addAttribute("mahasiswa", service.findByNim(nim));
        model.addAttribute("formTitle", "Edit Mahasiswa");
        return "mahasiswa/form";
    }

    @PostMapping("/{nim}/hapus")
    public String delete(@PathVariable String nim,
                         RedirectAttributes redirect) {
        service.deleteByNim(nim);
        redirect.addFlashAttribute("success", "Data mahasiswa berhasil dihapus.");
        return "redirect:/mahasiswa";
    }
}
