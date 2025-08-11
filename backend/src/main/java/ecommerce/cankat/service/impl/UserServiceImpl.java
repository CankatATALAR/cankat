package ecommerce.cankat.service.impl;

import ecommerce.cankat.dto.*;
import ecommerce.cankat.enums.Role;
import ecommerce.cankat.exception.UserNotFoundException;
import ecommerce.cankat.model.User;
import ecommerce.cankat.repository.UserRepository;
import ecommerce.cankat.service.UserCommandService;
import ecommerce.cankat.service.UserQueryService;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserCommandService, UserQueryService{

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;


    public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
    }

    /*public UserResponseDTO createAdmin(AdminCreateRequestDTO adminCreateRequestDTO){
        if (userRepository.existsByEmail(adminCreateRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Email already in use: " + adminCreateRequestDTO.getEmail());
        }

        User user = new User();
        user.setFirstName(adminCreateRequestDTO.getFirstName());
        user.setLastName(adminCreateRequestDTO.getLastName());
        user.setEmail(adminCreateRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(adminCreateRequestDTO.getPassword()));
        user.setActive(true);
        user.setRole(Role.ADMIN);

        User savedUser = userRepository.save(user);

        return modelMapper.map(savedUser, UserResponseDTO.class);
    }*/

    @Override
    public UserResponseDTO createUserByAdmin(AdminUserCreateRequestDTO adminUserCreateRequestDTO){
        User user = modelMapper.map(adminUserCreateRequestDTO, User.class);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        user.setActive(adminUserCreateRequestDTO.getActive());
        user.setRole(Role.USER);

        User savedUser = userRepository.save(user);

        return modelMapper.map(savedUser, UserResponseDTO.class);
    }

    @Override
    public UserResponseDTO updateByUser(String id, UserUpdateRequestDTO userUpdateRequestDTO){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        user.setFirstName(userUpdateRequestDTO.getFirstName());
        user.setLastName(userUpdateRequestDTO.getLastName());
        user.setEmail(userUpdateRequestDTO.getEmail());

        if(userUpdateRequestDTO.getPassword() != null && !userUpdateRequestDTO.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(userUpdateRequestDTO.getPassword()));
        }

        User updatedUser = userRepository.save(user);
        return modelMapper.map(updatedUser, UserResponseDTO.class);
    }

    @Override
    public UserResponseDTO updateUserByAdmin(String id, AdminUpdateUserRequestDTO adminUpdateUserRequestDTO){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        user.setActive(adminUpdateUserRequestDTO.getActive());
        userRepository.save(user);
        return modelMapper.map(user, UserResponseDTO.class);
    }

    @Override
    public void deleteUser(String id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        userRepository.delete(user);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        List<User> users = userRepository.findAll();

        return users.stream().map(user -> modelMapper.map(user, UserResponseDTO.class)).toList();
    }

    @Override
    public UserResponseDTO getUserById(String id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        return modelMapper.map(user, UserResponseDTO.class);
    }

    @Override
    public UserResponseDTO getUserByEmail(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + email));

        return  modelMapper.map(user, UserResponseDTO.class);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public String encodePassword(String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }

    public User getUserByIdEntity(String id){
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

}
