package com.Item.management.ItemManagement.service.imple;


import com.Item.management.ItemManagement.dtos.ItemRequestDTO;
import com.Item.management.ItemManagement.dtos.ItemResponseDTO;
import com.Item.management.ItemManagement.entity.Item;
import com.Item.management.ItemManagement.exception.ItemNotFoundException;
import com.Item.management.ItemManagement.service.ItemService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemServiceImpl implements ItemService {

    private final List<Item> items = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    @Override
    public ItemResponseDTO createItem(ItemRequestDTO dto) {
        Item item = new Item();
        item.setId(counter.incrementAndGet()); // Assign a unique ID
        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());

        items.add(item);
        return mapToResponse(item);
    }


    @Override
    public ItemResponseDTO getItemById(Long id) {
        return mapToResponse(findItem(id));
    }

    @Override
    public List<ItemResponseDTO> getAllItems() {
        return items.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ItemResponseDTO updateItem(Long id, ItemRequestDTO dto) {
        Item item = findItem(id);
        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());
        return mapToResponse(item);
    }

    @Override
    public void deleteItem(Long id) {
        Item item = findItem(id);
        items.remove(item);
    }

    private Item findItem(Long id) {
        return items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ItemNotFoundException("Item not found with id: " + id));
    }

    private ItemResponseDTO mapToResponse(Item item) {
        return new ItemResponseDTO(
                item.getId(),
                item.getName(),
                item.getDescription(),
                item.getPrice()
        );
    }
}
