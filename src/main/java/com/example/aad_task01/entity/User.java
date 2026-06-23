package com.example.aad_task01.entity;

import com.example.aad_task01.enumeration.UserRole;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String userName;
    private String userContact;
    private String userAddress;

    @Enumerated(EnumType.STRING) //data base eke enumarated type ekak widihata save karanawa
    private UserRole role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Order> orders;

    public User(Long userId, String userName, String userContact, String userAddress, UserRole role) {
        this.userId = userId;
        this.userName = userName;
        this.userContact = userContact;
        this.userAddress = userAddress;
        this.role = role;
    }
}
