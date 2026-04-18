package com.example.product.service;

import com.example.product.model.DanhMuc;
import com.example.product.repository.DanhMucRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DanhMucService {
    private DanhMucRepository repo;

    public DanhMucService(DanhMucRepository repo) {
        this.repo = repo;
    }

    public List<DanhMuc> getAll() {
        return repo.findAll();
    }
}
