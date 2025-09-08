package com.project.Careerly.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HomeController {

    // Trang chủ
    @GetMapping({"/", "/index", "/index.html"})
    public String home() {
        return "index"; // trả về index.html trong templates
    }

    // Mapping cho các trang cụ thể
    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/blog")
    public String blog() {
        return "blog";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/faq")
    public String faq() {
        return "FAQ"; // chú ý đúng tên file FAQ.html
    }

    @GetMapping("/feature")
    public String feature() {
        return "feature";
    }

    @GetMapping("/service")
    public String service() {
        return "service"; // file service.html
    }

    @GetMapping("/team")
    public String team() {
        return "team";
    }

    @GetMapping("/testimonial")
    public String testimonial() {
        return "testimonial";
    }

    // Trang 404 cho các URL không hợp lệ
    @GetMapping("/404")
    public String notFound() {
        return "404";
    }

    // Nếu bạn vẫn muốn giữ dynamic mapping
    @GetMapping("/{page}")
    public String renderPage(@PathVariable("page") String page) {
        switch (page.toLowerCase()) {
            case "about": return "about";
            case "blog": return "blog";
            case "contact": return "contact";
            case "faq": return "FAQ";
            case "feature": return "feature";
            case "service": return "service";
            case "team": return "team";
            case "testimonial": return "testimonial";
            default: return "404"; // fallback
        }
    }
}
