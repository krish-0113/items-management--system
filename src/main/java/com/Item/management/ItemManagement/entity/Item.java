package com.Item.management.ItemManagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Setter
@Getter
@Entity
public class Item {
    @Id
    private Long id;
    @Column
    private String name;
    @Column
    private String description;
    @Column
    private Double price;

}
