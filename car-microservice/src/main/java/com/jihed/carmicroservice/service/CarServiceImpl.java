package com.jihed.carmicroservice.service;

import com.jihed.carmicroservice.dto.APIResponseDto;
import com.jihed.carmicroservice.dto.CarDto;
import com.jihed.carmicroservice.dto.MarqueDto;
import com.jihed.carmicroservice.entities.Car;
import com.jihed.carmicroservice.repos.CarRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CarServiceImpl implements CarService {


    private CarRepository carRepository;

    private APIClient apiClient;

    @Override
    public APIResponseDto getCarById(Long id) {
        Car car = carRepository.findById(id).get();
        MarqueDto marqueDto = apiClient.getMarByCode(car.getMarCode());

        CarDto carDto = new CarDto(
                car.getId(),
                car.getCarName(),
                car.getCarColor(),
                car.getMarCode(),
                marqueDto.getMarName()
        );
        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setCarDto(carDto);
        apiResponseDto.setMarqueDto(marqueDto);
        return apiResponseDto;
    }
}

