package com.RentACarr.Car_Rental_Spring.services.auth;

import com.RentACarr.Car_Rental_Spring.dto.SignupRequest;
import com.RentACarr.Car_Rental_Spring.dto.UserDto;

public interface AuthService {

    UserDto createCustomer(SignupRequest signupRequest);

    boolean hasCustomerWithEmail(String email);

}
