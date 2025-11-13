package dk.kochroennow.middenheim_manager.service;

import dk.kochroennow.middenheim_manager.dao.UserDAO;
import dk.kochroennow.middenheim_manager.dao.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserDAO userDAO;

    public long count() { return userDAO.count(); }
    public Optional<User> findByUsername(String username) { return userDAO.findByUsername(username); }
    public User save(User user) { return userDAO.save(user); }
}
