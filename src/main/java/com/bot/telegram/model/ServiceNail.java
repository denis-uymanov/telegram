package com.bot.telegram.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.springframework.stereotype.Component;

@Entity
@Table(name = "service")
@Data
@Component
public class ServiceNail {
    @Id
    private Long id;
    @Column
    private String name;
    @Column
    private int duration;

}
