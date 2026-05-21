package lk.ijse.usersservice.service;


import lk.ijse.usersservice.dto.UserDTO;

import java.util.List;

public interface UserService {

    UserDTO createUser(UserDTO dto);

    UserDTO getUser(String userId);

    List<UserDTO> getAllUsers();

    UserDTO updateUser(String userId, UserDTO dto);

    void deleteUser(String userId);
}