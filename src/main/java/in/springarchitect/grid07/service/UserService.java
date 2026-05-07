package in.springarchitect.grid07.service;

import in.springarchitect.grid07.dto.CreateUserRequest;
import in.springarchitect.grid07.entity.User;
import in.springarchitect.grid07.exception.UserAlreadyPresentException;
import in.springarchitect.grid07.exception.UserNotFoundException;
import in.springarchitect.grid07.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public void createUser(CreateUserRequest createUserRequest) {
        if (!userRepository.existsUserByUsername(createUserRequest.getUsername())) {
            User user = new User();
            BeanUtils.copyProperties(createUserRequest, user);
            userRepository.save(user);
        }
        else throw new UserAlreadyPresentException("The user you are trying to create already exists");
    }

    @Transactional(readOnly = true)
    public User getUser(Long id) {
        return userRepository.getUserById(id).orElseThrow(UserNotFoundException::new);
    }
}
