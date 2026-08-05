package com.zaewe.cbims.controller;

import com.zaewe.cbims.exception.ItemNotFoundException;
import com.zaewe.cbims.model.item;
import com.zaewe.cbims.repo.ItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
public class itemController {

    @Autowired
    private ItemRepo itemRepo;

    // Add Item
    @PostMapping("/item")
    item newItem (@RequestBody item newItem) {
        return itemRepo.save(newItem);
    }

    // Get Item List
    @GetMapping("/items")
    List<item> getAllUser() {
        return itemRepo.findAll();
    }

    // Get Item By ID
    @GetMapping("/item/{id}")
    item getItemById(@PathVariable Long id) {
        return itemRepo.findById(id)
                .orElseThrow(()-> new ItemNotFoundException(id));
    }

    // Update Item Information
    @PutMapping("/item/{id}")
    item updateUser(@RequestBody item newItem, @PathVariable Long id) {
        return itemRepo.findById(id)
                .map(item -> {
                    item.setItemCode(newItem.getItemCode());
                    item.setItemName(newItem.getItemName());
                    item.setUnit(newItem.getUnit());
                    item.setUnitWeight(newItem.getUnitWeight());
                    item.setUnitPrice(newItem.getUnitPrice());
                    return itemRepo.save(item);
                }).orElseThrow(()-> new ItemNotFoundException(id));
    }

    // Delete Item by ID
    @DeleteMapping("/item/{id}")
    String deleteUser(@PathVariable Long id) {
        if(!itemRepo.existsById(id)) {
            throw new ItemNotFoundException(id);
        }
        itemRepo.deleteById(id);
        return "Item with Id: " + id + " has been deleted successfully";
    }
}
