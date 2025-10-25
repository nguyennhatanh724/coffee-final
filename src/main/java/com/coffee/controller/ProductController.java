package com.coffee.controller;

import com.coffee.entity.Product;
import com.coffee.service.CategoryService;
import com.coffee.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/products")
    public String showList(Model model) {

        model.addAttribute("products", productService.getAllProducts());

        return "products";

    }

    @GetMapping("/products/edit/{id}")
    public String edit(@PathVariable("id") String id, Model model) {

        model.addAttribute("selectedOne", productService.getProductById(id));

        model.addAttribute("cates", categoryService.getAllCategories());


        return "product-form";
    }


    @GetMapping("/products/new")
    public String create(Model model) {
        model.addAttribute("selectedOne", new Product());

        model.addAttribute("cates", categoryService.getAllCategories() );

        return "product-form";

    }


    @PostMapping("/products/save")public String save(@Valid @ModelAttribute("selectedOne") Product prod, BindingResult result, Model model) {

        if (result.hasErrors()) {

            model.addAttribute("cates", categoryService.getAllCategories() );

            return "product-form";
        }

        productService.saveProduct(prod);

        return "redirect:/products";
    }


    @GetMapping("/products/delete/{id}")
    public String edit(@PathVariable("id") String id) {

        productService.deleteProduct(id);

        return "redirect:/products";
    }

}
