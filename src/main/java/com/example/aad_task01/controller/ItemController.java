package com.example.aad_task01.controller;

import com.example.aad_task01.Service.ItemService;
import com.example.aad_task01.constant.CommonResponse;
import com.example.aad_task01.dto.ItemDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.example.aad_task01.constant.RespondMessage.SUCCESS;
import static com.example.aad_task01.constant.ResponseCode.OPERATION_SUCCESS;

@RestController
@RequestMapping("/api/v1/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveItem(ItemDTO itemDTO) {
        itemService.saveItem(itemDTO);
        return new CommonResponse(OPERATION_SUCCESS , SUCCESS);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterItems(
            @RequestParam(value = "itemName", required = false) String itemName
    ) {
        List<ItemDTO> itemDTOList = itemService.filterItems(itemName);
        return new CommonResponse(OPERATION_SUCCESS ,itemDTOList, SUCCESS);
    }
}
