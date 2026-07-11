package com.asdf.hamburgerkiosk.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(
        indexes = {
                @Index(name = "index_name", columnList = "name")
        }
)
public class Menu {
    @Id
    private String name;

    @Column(nullable = false)
    private int price;

    @Column
    private String src;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Menus menu;
}
