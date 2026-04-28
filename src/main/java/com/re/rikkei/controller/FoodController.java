package com.re.rikkei.controller;

import com.re.rikkei.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static List<Food> foodList = new ArrayList<>();

    @GetMapping("/add")
    public String showForm() {
        return "addFood";
    }

    @PostMapping("/add")
    public String addFood(
            @RequestParam String name,
            @RequestParam String category,
            @RequestParam double price,
            @RequestParam("image") MultipartFile file,
            Model model
    ) {

        if (file.isEmpty()) {
            model.addAttribute("error", "Bạn chưa chọn ảnh!");
            return "addFood";
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null ||
                !(fileName.endsWith(".jpg") ||
                        fileName.endsWith(".png") ||
                        fileName.endsWith(".jpeg"))) {
            model.addAttribute("error", "Chỉ chấp nhận file ảnh (.jpg, .png, .jpeg)");
            return "addFood";
        }

        if (price < 0) {
            model.addAttribute("error", "Giá phải >= 0");
            return "addFood";
        }

        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String filePath = uploadDir + fileName;
            file.transferTo(new File(filePath));

            Food food = new Food(name, category, price, filePath);
            foodList.add(food);

            System.out.println("Món vừa thêm: " + name);
            System.out.println("Tổng số món: " + foodList.size());

            model.addAttribute("message", "Thêm món thành công!");

        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Lỗi upload file");
        }

        return "addFood";
    }
}