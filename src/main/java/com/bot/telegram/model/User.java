package com.bot.telegram.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.springframework.stereotype.Component;

@Entity
@Data
@Table(name = "user")
@Component
public class User {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "chat_id")
    private Long chatId;
    @Column
    private String username;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "is_master")
    private boolean isMaster;

}
