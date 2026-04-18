package com.example.product.controller;

import com.example.product.model.DanhMuc;
import com.example.product.repository.DanhMucRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/danhmuc")
public class DanhMucWebController {

    private final String UPLOAD_DIR = "uploads/";

    @Autowired
    private DanhMucRepository danhMucRepository;

    // Danh sách danh mục
    @GetMapping
    public String list(Model model) {
        List<DanhMuc> listdm = danhMucRepository.findAll();
        model.addAttribute("listdm", listdm);
        model.addAttribute("content", "pages/danhmuc/index :: content");
        return "Layout/layout";
    }

    // Form thêm danh mục
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("content", "pages/danhmuc/add :: content");
        return "Layout/layout";
    }

    // Lưu danh mục + upload hình
    @PostMapping("/add")
    public String save(
            @RequestParam("ten_dm") String tenDm,
            @RequestParam("file") MultipartFile file
    ) {
        try {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get(UPLOAD_DIR + fileName);
            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());

            DanhMuc dm = new DanhMuc();
            dm.setCategoryName(tenDm);
            dm.setHinhAnh(fileName);
            danhMucRepository.save(dm);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "redirect:/danhmuc";
    }
}
