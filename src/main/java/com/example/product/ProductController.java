package com.example.product;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final String UPLOAD_DIR = "uploads/";

    @Autowired
    private ProductRepository productRepository;

    // Hiển thị danh sách sản phẩm
    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("content", "pages/product/list :: content");
        return "Layout/layout";
    }

    // Form thêm mới
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("content", "pages/product/add :: content");
        return "Layout/layout";
    }

    // Xử lý lưu + upload ảnh
    @PostMapping("/add")
    public String save(
            @RequestParam("name") String name,
            @RequestParam("price") Double price,
            @RequestParam("quantity") Integer quantity,
            @RequestParam("image") MultipartFile imageFile
    ) {
        String fileName = "";
        if (!imageFile.isEmpty()) {
            try {
                fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                Path path = Paths.get(UPLOAD_DIR + fileName);
                Files.createDirectories(path.getParent());
                Files.write(path, imageFile.getBytes());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setQuantity(quantity);
        product.setImage(fileName);
        productRepository.save(product);

        return "redirect:/products";
    }

    // Xóa sản phẩm
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        productRepository.deleteById(id);
        return "redirect:/products";
    }

    // Form sửa sản phẩm
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Integer id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));
        model.addAttribute("product", product);
        model.addAttribute("content", "pages/product/edit :: content");
        return "Layout/layout";
    }

    // Xử lý lưu cập nhật
    @PostMapping("/edit/{id}")
    public String update(
            @PathVariable("id") Integer id,
            @RequestParam("name") String name,
            @RequestParam("price") Double price,
            @RequestParam("quantity") Integer quantity,
            @RequestParam("image") MultipartFile imageFile
    ) {
        Product product = productRepository.findById(id).orElse(null);

        if (product != null) {
            product.setName(name);
            product.setPrice(price);
            product.setQuantity(quantity);
            if (!imageFile.isEmpty()) {
                try {
                    String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                    Path path = Paths.get(UPLOAD_DIR + fileName);
                    Files.createDirectories(path.getParent());
                    Files.write(path, imageFile.getBytes());
                    product.setImage(fileName);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            productRepository.save(product);
        }

        return "redirect:/products";
    }
}
