package flab.dealit.domain.user.service.basic;

import flab.dealit.domain.user.dto.data.UserDto;
import flab.dealit.domain.user.dto.request.UserCreateRequest;
import flab.dealit.domain.user.entity.Role;
import flab.dealit.domain.user.entity.User;
import flab.dealit.domain.user.exception.EmailAlreadyExistsException;
import flab.dealit.domain.user.exception.UserNotFoundException;
import flab.dealit.domain.user.mapper.UserMapper;
import flab.dealit.domain.user.repository.UserRepository;
import flab.dealit.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class BasicUserService implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Value("${ADMIN_EMAIL}")
    private String adminEmail;

    //사용자 저장(등록)
    @Override
    public UserDto registerUser(UserCreateRequest request) {
        User newUser = userMapper.toEntity(request);

        if (userRepository.existsByEmail(newUser.getEmail())) {
            throw EmailAlreadyExistsException.withEmail(newUser.getEmail());
        }

        if (newUser.getEmail().equals(adminEmail)) {
            newUser.updateRole(Role.ADMIN);
        }

        if (newUser.getRole() == null) {
            newUser.updateRole(Role.USER);
        }

        String encodedPassword = passwordEncoder.encode(newUser.getPassword());
        newUser.updatePassword(encodedPassword);
        userRepository.save(newUser);

        UserDto userDto = userMapper.toDto(newUser);
        return userDto;
    }

    //사용자 조회
    @Transactional(readOnly = true)
    @Override
    public UserDto findUser(UUID userId) {
        UserDto userDetail = userRepository.findById(userId)
                .map(userMapper::toDto)
                .orElseThrow(() -> UserNotFoundException.withId(userId));

        return userDetail;
    }
}
