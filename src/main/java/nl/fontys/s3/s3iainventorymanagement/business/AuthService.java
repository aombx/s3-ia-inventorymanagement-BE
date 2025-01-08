package nl.fontys.s3.s3iainventorymanagement.business;

import nl.fontys.s3.s3iainventorymanagement.controller.dtos.LoginRequest;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest loginRequest);

}
