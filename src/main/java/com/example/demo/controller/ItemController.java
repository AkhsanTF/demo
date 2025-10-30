package com.example.demo.controller;

import com.example.demo.model.Item;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Controller
@RequestMapping("/items")
public class ItemController {

    private List<Item> items = new ArrayList<>();
    private int nextId = 1;

    @GetMapping
    public String listItems(Model model) {
        model.addAttribute("items", items);
        return "items";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("item", new Item());
        return "add-item";
    }

    @PostMapping("/add")
    public String addItem(@ModelAttribute Item item) {
        item.setId(nextId++);
        items.add(item);
        return "redirect:/items";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        Item item = items.stream().filter(i -> i.getId() == id).findFirst().orElse(null);
        model.addAttribute("item", item);
        return "edit-item";
    }

    @PostMapping("/edit")
    public String updateItem(@ModelAttribute Item item) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == item.getId()) {
                items.set(i, item);
                break;
            }
        }
        return "redirect:/items";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable int id) {
        items.removeIf(i -> i.getId() == id);
        return "redirect:/items";
    }
}
