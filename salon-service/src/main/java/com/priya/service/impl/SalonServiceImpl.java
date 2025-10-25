package com.priya.service.impl;

import com.priya.model.Salon;
import com.priya.payload.dto.SalonDTO;
import com.priya.payload.dto.UserDTO;
import com.priya.repository.SalonRepository;
import com.priya.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {

    @Autowired
    private final SalonRepository salonRepository;

    @Override
    public Salon createSalon(SalonDTO req, UserDTO user) {
        Salon salon = new Salon();
        salon.setName(req.getName());
        salon.setAddress(req.getAddress());
        salon.setEmail(req.getEmail());
        salon.setCity(req.getCity());
        salon.setImages(req.getImages());
        salon.setOwnerId(req.getOwnerId());
        salon.setOpenTime(req.getOpenTime());
        salon.setCloseTime(req.getCloseTime());
        salon.setPhoneNumber(req.getPhoneNumber());
        return salonRepository.save(salon);
    }

    @Override
    public Salon updateSalon(SalonDTO salonDTO, UserDTO user, Long salonId) throws Exception {
        Salon existingSalon = salonRepository.findById(salonId).orElse(null);

        if (existingSalon == null) {
            throw new Exception("Salon does not exist");
        }

        // Check ownership from DB, not from request body
        if (!existingSalon.getOwnerId().equals(user.getId())) {
            throw new Exception("You don't have permission to update this salon");
        }

        // Update fields
        existingSalon.setCity(salonDTO.getCity());
        existingSalon.setName(salonDTO.getName());
        existingSalon.setAddress(salonDTO.getAddress());
        existingSalon.setEmail(salonDTO.getEmail());
        existingSalon.setImages(salonDTO.getImages());
        existingSalon.setOpenTime(salonDTO.getOpenTime());
        existingSalon.setCloseTime(salonDTO.getCloseTime());
        existingSalon.setPhoneNumber(salonDTO.getPhoneNumber());

        // No need to reset ownerId – it should stay the same
        return salonRepository.save(existingSalon);
    }


    @Override
    public List<Salon> getAllSalon(){

        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long salonId) throws Exception {
        Salon salon = salonRepository.findById(salonId).orElse(null);
        if (salon == null){
            throw  new Exception("Salon not exit");
        }
        return salon;
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) {
        return salonRepository.findByOwnerId(ownerId);
    }

    @Override
    public List<Salon> searchSalonByCity(String city) {
        return salonRepository.searchSalons(city);
    }
}
