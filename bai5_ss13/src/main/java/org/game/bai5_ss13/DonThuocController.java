package org.game.bai5_ss13;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/don-thuoc")
public class DonThuocController {
    @Autowired
    private DonThuocRepository donThuocRepo;

    @GetMapping("/danh-sach")
    public String list(Model model, @RequestParam(name = "search", required = false) String search) {
        List<DonThuoc> ds;
        if (search != null && !search.isEmpty()) {
            ds = donThuocRepo.searchByMaBenhNhan(search);
        } else {
            ds = donThuocRepo.getAll();
        }
        model.addAttribute("dsDonThuoc", ds);
        return "list";
    }

    @GetMapping("/them")
    public String showAddForm(Model model) {
        model.addAttribute("donThuoc", new DonThuoc());
        return "add";
    }

    @PostMapping("/them")
    public String processAdd(@Valid @ModelAttribute("donThuoc") DonThuoc donThuoc,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "add";
        }
        donThuocRepo.save(donThuoc);
        return "redirect:/don-thuoc/danh-sach";
    }
}
