package com.Item.management.ItemManagement.controller;


import com.Item.management.ItemManagement.dtos.ItemRequestDTO;
import com.Item.management.ItemManagement.dtos.ItemResponseDTO;
import com.Item.management.ItemManagement.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemResponseDTO createItem(@Valid @RequestBody ItemRequestDTO dto) {
        return itemService.createItem(dto);
    }

    @GetMapping("/{id}")
    public ItemResponseDTO getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }

    @GetMapping
    public List<ItemResponseDTO> getAllItems() {
        return itemService.getAllItems();
    }

    @PutMapping("/{id}")
    public ItemResponseDTO updateItem(
            @PathVariable Long id,
            @Valid @RequestBody ItemRequestDTO dto) {
        return itemService.updateItem(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
    }
}
