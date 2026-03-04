package com.bot.telegram.service;

import com.bot.telegram.model.ServiceNail;
import org.springframework.stereotype.Service;

@Service
public interface ServiceNailService {
    void saveService(ServiceNail service);
    void updateService(ServiceNail service);
    ServiceNail getServiceById(Long id);
    void deleteService(Long id);
}
