package com.priya.service.impl;

import com.priya.dto.CategoryDTO;
import com.priya.dto.SalonDTO;
import com.priya.dto.ServiceDTO;
import com.priya.model.ServiceOffering;
import com.priya.repository.ServiceOfferingRepository;
import com.priya.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service

public class ServiceOfferingServiceImpl implements ServiceOfferingService {

    @Autowired
    private ServiceOfferingRepository serviceOfferingRepository;

    @Override
    public ServiceOffering createService(SalonDTO salonDTO, ServiceDTO serviceDTO, CategoryDTO categoryDTO) {
        ServiceOffering serviceOffering = new ServiceOffering();
        serviceOffering.setImage(serviceDTO.getImage());
        serviceOffering.setSalonId(salonDTO.getId());
        serviceOffering.setName(serviceDTO.getName());
        serviceOffering.setDescription(serviceDTO.getDescription());
        serviceOffering.setCategoryId(categoryDTO.getId());
        serviceOffering.setPrice(serviceDTO.getPrice());
        serviceOffering.setDuration(serviceDTO.getDuration());

        return serviceOfferingRepository.save(serviceOffering);
    }

    @Override
    public ServiceOffering updateService(Long serviceId, ServiceOffering serviceOffering) throws Exception {
        ServiceOffering serviceOffering1 = serviceOfferingRepository.findById(serviceId).orElse(null);

        if (serviceOffering1 == null){
            throw new Exception("Service not exit with id "+serviceId);
        }
        serviceOffering1.setImage(serviceOffering.getImage());
        serviceOffering1.setName(serviceOffering.getName());
        serviceOffering1.setDescription(serviceOffering.getDescription());
        serviceOffering1.setPrice(serviceOffering.getPrice());
        serviceOffering1.setDuration(serviceOffering.getDuration());

        return serviceOfferingRepository.save(serviceOffering1);
    }

    @Override
    public Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId) {
     Set<ServiceOffering> services =   serviceOfferingRepository.findBySalonId(salonId);
     if (categoryId != null){
         services = services.stream().filter((service)->service.getCategoryId() != null && service.getCategoryId()==categoryId).collect(Collectors.toSet());
     }
     return services;
    }

    @Override
    public Set<ServiceOffering> getServiceByIds(Set<Long> ids) {
        List<ServiceOffering> services = serviceOfferingRepository.findAllById(ids);

        return new HashSet<>(services) ;
    }

    @Override
    public ServiceOffering getServiceById(Long id) throws Exception {
        ServiceOffering serviceOffering = serviceOfferingRepository.findById(id).orElse(null);

        if (serviceOffering == null){
            throw new Exception("Service not exit with id "+id);
        }
        return serviceOffering;
    }
}
