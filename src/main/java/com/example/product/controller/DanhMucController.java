package com.example.product.controller;

import com.example.product.model.DanhMuc;
import com.example.product.service.DanhMucService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/danhmuc")
public class DanhMucController {
    private DanhMucService service;

    public DanhMucController(DanhMucService service) {
        this.service = service;
    }

    @GetMapping
    public List<DanhMuc> getAll() {
        return service.getAll();
    }
}
