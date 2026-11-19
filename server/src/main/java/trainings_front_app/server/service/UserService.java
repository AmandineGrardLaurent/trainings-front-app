package trainings_front_app.server.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import trainings_front_app.server.entities.User;
import trainings_front_app.server.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {

  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public List<User> findAll() {
    return userRepository.findAll();
  }

  public Optional<User> findById(Long id) {
    return userRepository.findById(id);
  }

  @Transactional
  public User create(User user) {
    return userRepository.save(user);
  }

  @Transactional
  public Optional<User> update(Long id, User updatedUser) {
    return userRepository.findById(id).map(currentUser -> {
      currentUser.setEmail(updatedUser.getEmail());
      currentUser.setName(updatedUser.getName());
      currentUser.setPassword(updatedUser.getPassword());

      return userRepository.save(currentUser);
    });
  }

  @Transactional
  public boolean deleteById(Long id) {
    if (userRepository.existsById(id)) {
      userRepository.deleteById(id);
      return true;
    } else return false;
  }
}
