package com.priya.controller;

import com.priya.mapper.SalonMapper;
import com.priya.model.Salon;
import com.priya.payload.dto.SalonDTO;
import com.priya.payload.dto.UserDTO;
import com.priya.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {

    private final SalonService salonService;
    //http://localhost:8080/api/salons
    @PostMapping
    public ResponseEntity<SalonDTO> createSalon(@RequestBody SalonDTO salonDTO) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1l);
        Salon salon = salonService.createSalon(salonDTO, userDTO);
        SalonDTO salonDTO1 = SalonMapper.mapToDTO(salon);
        return ResponseEntity.ok(salonDTO1);

    }
    @PutMapping("/{id}")
    public ResponseEntity<SalonDTO> updateSalon(@PathVariable("id") Long salonId,
                                                @RequestBody SalonDTO salonDTO) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L); // Replace later with actual logged-in user

        Salon salon = salonService.updateSalon(salonDTO, userDTO, salonId);
        return ResponseEntity.ok(SalonMapper.mapToDTO(salon));
    }


    //http://localhost:8080/api/salons
    @GetMapping()
    public ResponseEntity<List<SalonDTO>> getSalons() throws Exception {

        List<Salon> salons = salonService.getAllSalon();

        List<SalonDTO> salonDTOS = salons.stream().map((salon) ->
                {
                    SalonDTO salonDTO = SalonMapper.mapToDTO(salon);
                    return salonDTO;
                }
        ).toList();

        return ResponseEntity.ok(salonDTOS);
    }

    //http://localhost:8080/api/salons
    @GetMapping("/{salonId}")
    public ResponseEntity<SalonDTO> getSalonsById(@PathVariable long salonId) throws Exception {

        Salon salon = salonService.getSalonById(salonId);
        SalonDTO salonDTO = SalonMapper.mapToDTO(salon);
        return ResponseEntity.ok(salonDTO);
    }

    // http://localhost:8080/api/salons/search?city=mumbai
    @GetMapping("/search")
    public ResponseEntity<List<SalonDTO>> searchSalons(@RequestParam("city") String city) throws Exception {

        List<Salon> salons = salonService.searchSalonByCity(city);

        List<SalonDTO> salonDTOS = salons.stream()
                .map(SalonMapper::mapToDTO)
                .toList();

        return ResponseEntity.ok(salonDTOS);
    }


    //http://localhost:8080/api/salons
    @GetMapping("/owner")
    public ResponseEntity<SalonDTO> getSalonsByOwnerId(@PathVariable long salonId) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1l);

        Salon salon = salonService.getSalonByOwnerId(userDTO.getId());
        SalonDTO salonDTO = SalonMapper.mapToDTO(salon);
        return ResponseEntity.ok(salonDTO);
    }
}