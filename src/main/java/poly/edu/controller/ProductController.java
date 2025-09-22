package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class ProductController {

    @GetMapping("/product/form")
    public String form(Model model) {
        Product p = new Product();
        p.setName("iPhone 30");
        p.setPrice(5000.0);

        /*?1*/
        model.addAttribute("p", p);

        return "product/form";
    }

    @PostMapping("/product/save")
    public String save(@ModelAttribute("p") Product p, Model model) {
        /*?2*/
        model.addAttribute("p", p);

        return "product/form";
    }

    /*?3*/
    @ModelAttribute("items")
    public List<Product> getItems() {
        return Arrays.asList(
                new Product("A", 1),
                new Product("B", 12)
        );
    }
}