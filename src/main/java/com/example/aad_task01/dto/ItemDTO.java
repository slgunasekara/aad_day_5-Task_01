package com.example.aad_task01.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemDTO {
    private Long itemId;
    private String itemName;
    private double itemPrice;

    //item ekak save karanakota item id eka awashya na,
    //eka nisa api ekata customize contructor ekak hadanawa
    ItemDTO(String itemName, double itemPrice) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
    }
    //meka nathnam front end eken dto class ekata eya me 3ma illanawa
    // me awasthawedi hadanna puluwan object jaathi 2i thiyenne
                 //1. no arg constructor - default constructor
                 //2. all args Constructor - all argumant thiyena constructor eka

    //data ewanakota frontend eken back end ekenuth allaganna puluwan object jaathi 2i ethakota thiyenne
                 //1. frontend eken empty object ekak ewanakota
                 //2. frontend eken eme paramiters siyall(3) daala jason object ekak ewanna ona

    //api save karanakota aluthe id ekak awashya nane eka auto genarate wenna dala aluthe id ekakne create wnene

    //customize Constructor ekak nathi awasthaawakadi front end eken aniwaaren itemId=0 kiyana eka ewanna wenawa
    //e amathara dat eka wada id eka ewanne nathuwa awashya data tika front end eken ewanna api customize constraructor ekak haduwa

    //dan object 3k thiyenawa
                 //1. no arg constructor - default constructor
                 //2. all args Constructor - all argumant thiyena constructor eka
                 //3. customize constructor - itemId nathuwa itemName saha itemPrice thiyena constructor eka


}
