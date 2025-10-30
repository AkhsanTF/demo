package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PersegiController {

    // Tampilkan form input
    @GetMapping("/persegi")
    public String showForm() {
        return "persegi"; // templates/persegi.html
    }

    // Proses data dari form
    @PostMapping("/persegi")
    public String hitungPersegi(
            @RequestParam double panjang,
            @RequestParam double lebar,
            Model model) {

        double keliling = 2 * (panjang + lebar);
        double luas = panjang * lebar;

        String jenis;
        if (panjang == lebar) {
            jenis = "Bujur Sangkar";
        } else {
            jenis = "Persegi Panjang";
        }

        // kirim data ke hasil-persegi.html
        model.addAttribute("panjang", panjang);
        model.addAttribute("lebar", lebar);
        model.addAttribute("keliling", keliling);
        model.addAttribute("luas", luas);
        model.addAttribute("jenis", jenis);

        return "hasil-persegi"; // templates/hasil-persegi.html
    }
}
