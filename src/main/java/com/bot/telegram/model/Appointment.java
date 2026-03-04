package com.bot.telegram.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import org.springframework.stereotype.Component;

@Entity
@Component
@Data
@Table(name = "appointments")
public class Appointment {
    @Id
    private Long id;
    @ManyToOne
    @JoinColumn(name = "client_id")
    private User client;
    @ManyToOne
    @JoinColumn(name = "master_id")
    private User master;
    @ManyToOne
    @JoinColumn(name = "service_id")
    private ServiceNail serviceNail;

    private String date;
    private Enum status;
}
