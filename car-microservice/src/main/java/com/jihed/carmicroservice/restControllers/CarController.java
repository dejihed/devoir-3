package com.jihed.carmicroservice.restControllers;

import com.jihed.carmicroservice.dto.APIResponseDto;
import com.jihed.carmicroservice.dto.CarDto;
import com.jihed.carmicroservice.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
@RestController
@RequestMapping("/api/cars")
@AllArgsConstructor
public class CarController {
    private CarService carService;
    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getCarById(@PathVariable("id") Long id )
    {
        return new ResponseEntity<APIResponseDto>(carService.getCarById(id), HttpStatus.OK);
    }
}