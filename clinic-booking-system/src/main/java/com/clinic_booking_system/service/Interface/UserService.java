package com.clinic_booking_system.service.Interface;


import com.clinic_booking_system.dto.response.UserResponse;
import com.clinic_booking_system.entity.User;

import java.util.List;

public interface UserService {
    User  createUser (User user);
    List<UserResponse> getAllUser();
    User getUserByUserId (int userId);
    User  updateUserByUserId (int userId);
    void deleteUser(int userId);
}
