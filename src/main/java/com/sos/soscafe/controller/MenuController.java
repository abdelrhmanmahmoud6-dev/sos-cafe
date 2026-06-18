package com.sos.soscafe.controller;

import com.sos.soscafe.model.MenuItem;
import com.sos.soscafe.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class MenuController {

    @Autowired
    private MenuItemRepository menuItemRepository;

    // 1. شاشة الزبون الرئيسية - بتعرض المنيو بالأسعار الحقيقية
    @GetMapping("/")
    public String viewMenu(Model model) {
        List<MenuItem> items = menuItemRepository.findAll();
        model.addAttribute("items", items);
        return "index"; // دي هيكون اسم صفحة الزبون اللي هنعملها
    }

    // 2. لوحة تحكم الأدمن - بتعرض كل المنتجات وجنبها أزرار التعديل والحذف
    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        List<MenuItem> items = menuItemRepository.findAll();
        model.addAttribute("items", items);
        return "admin"; // دي صفحة الأدمن اللي هنعملها من الصفر
    }

    // 3. استقبال طلب تعديل سعر منتج من الأدمن
    @PostMapping("/admin/update-price")
    public String updatePrice(@RequestParam("id") String id, @RequestParam("price") BigDecimal price) {
        MenuItem item = menuItemRepository.findById(id).orElse(null);
        if (item != null) {
            item.setPrice(price);
            menuItemRepository.save(item); // حفظ السعر الجديد في الداتا بيز
        }
        return "redirect:/admin"; // يرجعه تاني للوحة التحكم بعد التعديل
    }

    // 4. استقبال طلب حذف منتج من المنيو
    @GetMapping("/admin/delete/{id}")
    public String deleteItem(@PathVariable("id") String id) {
        menuItemRepository.deleteById(id);
        return "redirect:/admin";
    }

    // 5. استقبال طلب إضافة منتج جديد تماماً
    @PostMapping("/admin/add")
    public String addItem(@ModelAttribute MenuItem newItem) {
        menuItemRepository.save(newItem);
        return "redirect:/admin";
    }
}