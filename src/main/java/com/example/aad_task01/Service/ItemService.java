package com.example.aad_task01.Service;

import com.example.aad_task01.dto.ItemDTO;
import com.example.aad_task01.entity.Item;

import java.util.List;

public interface ItemService {
    void saveItem(ItemDTO itemDTO);

    List<ItemDTO> filterItems(String itemName);

}
