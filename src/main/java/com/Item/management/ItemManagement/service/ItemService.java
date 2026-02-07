package com.Item.management.ItemManagement.service;



import com.Item.management.ItemManagement.dtos.ItemRequestDTO;
import com.Item.management.ItemManagement.dtos.ItemResponseDTO;

import java.util.List;

public interface ItemService {

    ItemResponseDTO createItem(ItemRequestDTO dto);

    ItemResponseDTO getItemById(Long id);

    List<ItemResponseDTO> getAllItems();

    ItemResponseDTO updateItem(Long id, ItemRequestDTO dto);

    void deleteItem(Long id);
}
