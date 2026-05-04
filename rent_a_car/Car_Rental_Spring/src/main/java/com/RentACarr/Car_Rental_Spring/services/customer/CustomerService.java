package com.RentACarr.Car_Rental_Spring.services.customer;

import com.RentACarr.Car_Rental_Spring.dto.BookACarDto;
import com.RentACarr.Car_Rental_Spring.dto.CarDto;
import com.RentACarr.Car_Rental_Spring.dto.CarDtoListDto;
import com.RentACarr.Car_Rental_Spring.dto.SearchCarDto;

import java.util.List;

public interface CustomerService {

    List<CarDto> getAllCars();

    boolean bookACar(Long carId , BookACarDto bookACarDto);

    CarDto getCarById(Long carId);

    List<BookACarDto> getBookingByUserId(Long UserId);

    CarDtoListDto searchCar(SearchCarDto searchCarDto);


}
