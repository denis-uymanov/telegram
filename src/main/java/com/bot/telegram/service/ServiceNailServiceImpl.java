package com.bot.telegram.service;

import com.bot.telegram.model.ServiceNail;
import com.bot.telegram.repository.ServiceRepository;
import org.springframework.stereotype.Service;

@Service
public class ServiceNailServiceImpl implements ServiceNailService {

    ServiceRepository serviceRepository;

    public ServiceNailServiceImpl(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    @Override
    public void saveService(ServiceNail service) {
        serviceRepository.save(service);
        System.out.println("Услуга успешно сохранена");
    }

    @Override
    public void updateService(ServiceNail service) {
        ServiceNail serviceNail = serviceRepository.findByServiceId(service.getId()).orElse(null);
        serviceNail.setName(service.getName());
        serviceNail.setDuration(service.getDuration());
        serviceRepository.save(serviceNail);
        System.out.println("Услуга успешно обновлена");
    }

    @Override
    public ServiceNail getServiceById(Long id) {
        ServiceNail serviceNail = serviceRepository.findByServiceId(id).orElse(null);
        if (serviceNail != null) {
            return serviceNail;
        }else {
            System.out.println("Услуга не найдена");
        }
        return null;
    }

    @Override
    public void deleteService(Long id) {
        ServiceNail serviceNail = serviceRepository.findByServiceId(id).orElse(null);
        if (serviceNail != null) {
            serviceRepository.delete(serviceNail);
            System.out.println("Услуга успешно удалена");
        }else {
            System.out.println("Услуга не найдена");
        }
    }
}
