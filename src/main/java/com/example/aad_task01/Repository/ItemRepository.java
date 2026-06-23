package com.example.aad_task01.Repository;

import com.example.aad_task01.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {


    @Query(value = "SELECT * FROM item WHERE (?1 IS NULL OR itemName LIKE %?1%)", nativeQuery = true)
    List<Item> filterItems(String itemName);
    //Filtration ekakin nitharama return karanne List ekak kiyala puruddak widihata mathaka thiyaaganna
    //Filtration waladi bypass machanism eka(IS NULL) use karanawa
    //(?1 IS NULL OR itemName LIKE %?1%) - 1st paramiter eka null da kiyala balanawa ehema nathnam itemName eka paramiter ekata match wenna ona kiyala balanawa
}
