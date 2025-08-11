package ecommerce.cankat.service.impl;

import ecommerce.cankat.dto.*;
import ecommerce.cankat.enums.Role;
import ecommerce.cankat.exception.EmailAlreadyExistsException;
import ecommerce.cankat.exception.TokenRefreshException;
import ecommerce.cankat.model.RefreshToken;
import ecommerce.cankat.model.User;
import ecommerce.cankat.security.CustomUserDetails;
import ecommerce.cankat.security.JwtTokenProvider;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthenticationServiceImpl {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenServiceImpl refreshTokenServiceImpl;
    private final UserServiceImpl userServiceImpl;
    private final ModelMapper modelMapper;

    public AuthenticationServiceImpl(AuthenticationManager authenticationManager,
                                     JwtTokenProvider jwtTokenProvider,
                                     RefreshTokenServiceImpl refreshTokenServiceImpl,
                                     UserServiceImpl userServiceImpl, ModelMapper modelMapper) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.refreshTokenServiceImpl = refreshTokenServiceImpl;
        this.userServiceImpl = userServiceImpl;
        this.modelMapper = modelMapper;
    }

    @Transactional
    public UserResponseDTO register(UserRegisterRequestDTO userRegisterRequestDTO){
        if(userServiceImpl.existsByEmail(userRegisterRequestDTO.getEmail())){
            throw new EmailAlreadyExistsException("A user is already registered with this email address");
        }

        User user = new User();
        user.setFirstName(userRegisterRequestDTO.getFirstName());
        user.setLastName(userRegisterRequestDTO.getLastName());
        user.setEmail(userRegisterRequestDTO.getEmail());
        user.setPassword(userServiceImpl.encodePassword(userRegisterRequestDTO.getPassword()));
        user.setRole(Role.USER);
        user.setActive(true);

        User savedUser = userServiceImpl.save(user);

        return modelMapper.map(savedUser, UserResponseDTO.class);
    }

    public JwtAuthenticationResponseDTO login(UserLoginRequestDTO userLoginRequestDTO){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userLoginRequestDTO.getEmail(),
                        userLoginRequestDTO.getPassword()
                )
        );

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();

        String accessToken = jwtTokenProvider.generateToken(user);
        RefreshToken refreshToken = refreshTokenServiceImpl.createRefreshToken(user.getId());

        JwtAuthenticationResponseDTO.UserInfo userInfo = new JwtAuthenticationResponseDTO.UserInfo(
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName()
        );

        return new JwtAuthenticationResponseDTO(
                accessToken,
                refreshToken.getRefreshToken(),
                refreshToken.getExpiryDate(),
                userInfo
        );
    }

    /*@PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public UserUpdateResponseDTO updateByUser(String id, UserUpdateRequestDTO userUpdateRequestDTO){
        User user = userService.getUserByIdEntity(id);

        user.setFirstName(userUpdateRequestDTO.getFirstName());
        user.setLastname(userUpdateRequestDTO.getLastName());
        user.setEmail(userUpdateRequestDTO.getEmail());

        if(userUpdateRequestDTO.getPassword() != null && !userUpdateRequestDTO.getPassword().isBlank()) {
            user.setPassword(userService.encodePassword(userUpdateRequestDTO.getPassword()));
        }

        userService.save(user);

        // Cancel all old refresh tokens
        refreshTokenService.deleteByUserId(id);

        entityManager.flush();

        // Generate new access & refresh tokens
        String accessToken = jwtTokenProvider.generateToken(user);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getId());

        UserUpdateResponseDTO responseDTO = modelMapper.map(user, UserUpdateResponseDTO.class);
        responseDTO.setAccessToken(accessToken);
        responseDTO.setRefreshToken(refreshToken.getToken());
        responseDTO.setRefreshTokenExpiry(refreshToken.getExpiryDate());

        return responseDTO;
    }*/

    @Transactional
    public void logout(String refreshToken){
        refreshTokenServiceImpl.deleteByToken(refreshToken);
    }

    public JwtAuthenticationResponseDTO refreshToken(RefreshTokenRequestDTO refreshTokenRequestDTO){
        String requestRefreshToken = refreshTokenRequestDTO.getRefreshToken();

        return refreshTokenServiceImpl.findByToken(requestRefreshToken)
                .map(refreshTokenServiceImpl::verifyExpiration)
                .map(refreshToken -> {
                    User user = refreshToken.getUser();
                    String accessToken = jwtTokenProvider.generateToken(user);

                    JwtAuthenticationResponseDTO.UserInfo userInfo = new JwtAuthenticationResponseDTO.UserInfo(
                            user.getId(),
                            user.getEmail(),
                            user.getFirstName(),
                            user.getLastName()
                    );

                    return new JwtAuthenticationResponseDTO(
                            accessToken,
                            requestRefreshToken,
                            refreshToken.getExpiryDate(),
                            userInfo
                    );
                })
                .orElseThrow(() -> new TokenRefreshException(requestRefreshToken,
                        "Refresh token is not in database!"
                ));
    }
}
