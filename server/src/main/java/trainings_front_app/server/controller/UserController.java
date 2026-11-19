package trainings_front_app.server.controller;

import org.springframework.web.bind.annotation.*;
import trainings_front_app.server.entities.User;
import trainings_front_app.server.service.UserService;

import java.util.List;
import java.util.Optional;

//@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping
  public List<User> findAll() {
    return userService.findAll();
  }

  @GetMapping("/{id}")
  public User findOne(@PathVariable Long id) {
    return userService.findById(id).isPresent() ? userService.findById(id).get() : null;
  }

  @PostMapping
  public User create(@RequestBody User user) {
    return userService.create(user);
  }

  @PutMapping("/{id}")
  public User update(@PathVariable Long id, @RequestBody User user) {
    Optional<User> updatedUser = userService.update(id, user);
    return updatedUser.isPresent() ? userService.findById(id).get() : null;
  }

  @DeleteMapping("/{id}")
  public boolean delete(@PathVariable Long id) {
    return userService.deleteById(id);
  }

}
