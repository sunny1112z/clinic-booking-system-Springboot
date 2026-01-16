package com.clinic_booking_system.service.Implementation;

import com.clinic_booking_system.dto.response.UserResponse;
import com.clinic_booking_system.entity.User;
import com.clinic_booking_system.exception.ResourceAlreadyExistsException;
import com.clinic_booking_system.repository.UserRepository;
import com.clinic_booking_system.service.Interface.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()){
            throw new ResourceAlreadyExistsException("Email",user.getEmail());
        }
       return userRepository.save(user);
    }

    @Override
    public List<UserResponse> getAllUser() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }


    @Override
    public User getUserByUserId(int userId) {
        return null;
    }

    @Override
    public User updateUserByUserId(int userId) {
        return null;
    }

    @Override
    public void deleteUser(int userId) {

    }
    private UserResponse mapToDTO(User user) {
        return new UserResponse(
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getDob(),
                user.getRole().getRoleName()
        );
    }

}
