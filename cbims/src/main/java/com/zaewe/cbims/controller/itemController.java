package com.zaewe.cbims.controller;

import com.zaewe.cbims.exception.ItemNotFoundException;
import com.zaewe.cbims.model.Item;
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
    Item newItem (@RequestBody Item newItem) {
        return itemRepo.save(newItem);
    }

    // Get Item List
    @GetMapping("/items")
    List<Item> getAllItems() {
        return itemRepo.findAll();
    }

    // Get Item By ID
    @GetMapping("/item/{id}")
    Item getItemById(@PathVariable Long id) {
        return itemRepo.findById(id)
                .orElseThrow(()-> new ItemNotFoundException(id));
    }

    // Update Item Information
    @PutMapping("/item/{id}")
    Item updateItem(@RequestBody Item newItem, @PathVariable Long id) {
        return itemRepo.findById(id)
                .map(Item -> {
                    Item.setItemCode(newItem.getItemCode());
                    Item.setItemName(newItem.getItemName());
                    Item.setUnit(newItem.getUnit());
                    Item.setUnitWeight(newItem.getUnitWeight());
                    Item.setUnitPrice(newItem.getUnitPrice());
                    return itemRepo.save(Item);
                }).orElseThrow(()-> new ItemNotFoundException(id));
    }

    // Delete Item by ID
    @DeleteMapping("/item/{id}")
    String deleteItem(@PathVariable Long id) {
        if(!itemRepo.existsById(id)) {
            throw new ItemNotFoundException(id);
        }
        itemRepo.deleteById(id);
        return "Item with Id: " + id + " has been deleted successfully";
    }
}
