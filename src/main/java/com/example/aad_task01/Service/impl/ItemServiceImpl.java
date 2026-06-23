package com.example.aad_task01.Service.impl;

import com.example.aad_task01.Repository.ItemRepository;
import com.example.aad_task01.Service.ItemService;
import com.example.aad_task01.dto.ItemDTO;
import com.example.aad_task01.entity.Item;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {


    private final ItemRepository itemRepository;

    @Override
    public void saveItem(ItemDTO itemDTO) {
        log.info("Execute method saveItem");
        try {
            if(itemDTO.getItemId() == null)
                throw new Exception("Item id is null");

            Item item = new Item();
            item.setItemName(itemDTO.getItemName());
            item.setItemPrice(itemDTO.getItemPrice());
            item.setItemId(itemDTO.getItemId());

            itemRepository.save(item);

        } catch (Exception e) {
            log.error("Error while saving item" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ItemDTO> filterItems(String itemName) {
        log.info("Execute method filterItems");
        try {
            //jpa repo eke inbuild funtion ekak na itemName eka filter karaganna
            //customize method ekak hadanna eka nisa item repository eke

            List<ItemDTO> responseList = new ArrayList<>();

            List<Item> itemList = itemRepository.filterItems(itemName);

            //one by one item aragena item dto ekata set karanawa
            for (Item item : itemList) {
                ItemDTO dto = new ItemDTO();
                dto.setItemId(item.getItemId());
                dto.setItemName(item.getItemName());
                dto.setItemPrice(item.getItemPrice());

                responseList.add(dto);
            }
            return responseList;

        } catch (Exception e) {
            log.error("Error while filtering item",e);
            throw new RuntimeException(e);
        }
    }

}
